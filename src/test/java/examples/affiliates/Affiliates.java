package examples.affiliates;

import br.com.cabrapi.sdk.caBRAPI;
import br.com.cabrapi.sdk.client.CoreClient;
import br.com.cabrapi.sdk.client.HttpClient.HttpResponse;
import br.com.cabrapi.sdk.model.affiliate.*;

import java.util.Arrays;
import java.util.Collections;

public class Affiliates {

    static caBRAPI server() {
        return new caBRAPI(new CoreClient.Options()
            .apiKey(System.getenv("CABRAPI_KEY")));
    }

    static caBRAPI client() {
        return new caBRAPI(new CoreClient.Options());
    }

    public static void main(String[] args) throws Exception {

        String storeId = "3b751276-101d-48ba-8fb1-bb8e4bbf4277";

        // ──────────────────────────────────────────────
        // CLIENT-SIDE (publico)
        // ──────────────────────────────────────────────

        caBRAPI pub = client();

        // POST /stores/:storeId/clicks (public)
        HttpResponse click = pub.affiliates().trackClick(storeId, "my-affiliate");
        System.out.println("POST /stores/:id/clicks (public): " + click.getBody());

        // ──────────────────────────────────────────────
        // SERVER-SIDE (requer API key)
        // ──────────────────────────────────────────────

        caBRAPI api = server();

        // GET /stores/:storeId/affiliates
        HttpResponse list = api.affiliates().get(
            storeId,
            new GetAffiliatesRequest(1, 20)
                .setStatus(AffiliateStatus.ativo)
                .setStatistics(true)
        );
        System.out.println("GET /stores/:id/affiliates: " + list.getBody());

        // POST /stores/:storeId/affiliates
        CreateAffiliateRequest createReq = new CreateAffiliateRequest(
            "Jane Doe",
            "jane@example.com",
            "jane-doe"
        )
            .setCommissionRules(Arrays.asList(
                new AffiliateCommissionRule(AffiliateCommissionRuleType.DEFAULT, 10.0, 0)
            ))
            .setMetadata(Collections.<String, Object>singletonMap("channel", "youtube"));
        HttpResponse created = api.affiliates().create(storeId, createReq);
        System.out.println("POST /stores/:id/affiliates: " + created.getBody());

        // PUT /stores/:storeId/affiliates/:affiliateId
        UpdateAffiliateRequest updateReq = new UpdateAffiliateRequest()
            .setName("Jane Updated")
            .setStatus(AffiliateStatus.inativo);
        HttpResponse updated = api.affiliates().update(storeId, "71b1abcf-54dd-4003-958b-4bd67c936036", updateReq);
        System.out.println("PUT /stores/:id/affiliates/:aid: " + updated.getBody());

        // DELETE /stores/:storeId/affiliates/:affiliateId
        HttpResponse deleted = api.affiliates().delete(storeId, "71b1abcf-54dd-4003-958b-4bd67c936036");
        System.out.println("DELETE /stores/:id/affiliates/:aid: " + deleted.getBody());
    }
}
