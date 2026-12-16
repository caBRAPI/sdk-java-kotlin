package br.com.cabrapi.sdk.module.webhook;

import br.com.cabrapi.sdk.client.CoreClient;
import br.com.cabrapi.sdk.client.HttpClient.HttpResponse;
import br.com.cabrapi.sdk.model.webhook.*;
import br.com.cabrapi.sdk.util.Json;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

public class WebhooksModule {

    private final CoreClient core;

    public WebhooksModule(CoreClient core) {
        this.core = core;
    }

    public HttpResponse get(String storeId) throws Exception {
        return core.getHttp().get("/stores/" + storeId + "/webhooks");
    }

    public HttpResponse create(String storeId, CreateWebhookRequest input) throws Exception {
        return core.getHttp().post("/stores/" + storeId + "/webhooks", input);
    }

    public HttpResponse delete(String storeId, DeleteWebhookRequest input) throws Exception {
        return core.getHttp().delete("/stores/" + storeId + "/webhooks", input);
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> decrypt(String secret, String payload) throws Exception {
        if (secret == null || secret.isEmpty()) {
            throw new IllegalArgumentException("SECRET_KEY_REQUIRED");
        }
        if (payload == null) {
            throw new IllegalArgumentException("INVALID_PAYLOAD_FORMAT");
        }

        String[] parts = payload.split(":", -1);
        if (parts.length != 3 || parts[0].isEmpty() || parts[1].isEmpty() || parts[2].isEmpty()) {
            throw new IllegalArgumentException("INVALID_PAYLOAD_FORMAT");
        }

        byte[] iv = Base64.getDecoder().decode(parts[0]);
        byte[] encryptedBytes = Base64.getDecoder().decode(parts[1]);
        byte[] tagBytes = Base64.getDecoder().decode(parts[2]);

        if (iv.length != 12 || tagBytes.length != 16) {
            throw new IllegalArgumentException("INVALID_PAYLOAD_FORMAT");
        }

        byte[] combined = new byte[encryptedBytes.length + tagBytes.length];
        System.arraycopy(encryptedBytes, 0, combined, 0, encryptedBytes.length);
        System.arraycopy(tagBytes, 0, combined, encryptedBytes.length, tagBytes.length);

        MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
        byte[] keyHash = sha256.digest(secret.getBytes(StandardCharsets.UTF_8));

        SecretKeySpec keySpec = new SecretKeySpec(keyHash, "AES");
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, keySpec, gcmSpec);

        byte[] decryptedBytes = cipher.doFinal(combined);
        String decrypted = new String(decryptedBytes, StandardCharsets.UTF_8);

        return Json.fromJson(decrypted, LinkedHashMap.class);
    }
}
