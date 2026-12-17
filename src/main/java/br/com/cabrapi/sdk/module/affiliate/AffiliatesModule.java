package br.com.cabrapi.sdk.module.affiliate;

import br.com.cabrapi.sdk.client.CoreClient;
import br.com.cabrapi.sdk.client.HttpClient.HttpResponse;
import br.com.cabrapi.sdk.model.affiliate.*;

import java.util.LinkedHashMap;
import java.util.Map;

public class AffiliatesModule {

    private final CoreClient core;

    public AffiliatesModule(CoreClient core) {
        this.core = core;
    }

    public HttpResponse get(String storeId, GetAffiliatesRequest input) throws Exception {
        Map<String, Object> params = new LinkedHashMap<>();
        if (input != null) {
            putIf(params, "id", input.getId());
            putIf(params, "name", input.getName());
            putIf(params, "email", input.getEmail());
            putIf(params, "code", input.getCode());
            putIf(params, "status", input.getStatus());
            putIf(params, "statistics", input.getStatistics());
            putIf(params, "from", input.getFrom());
            putIf(params, "to", input.getTo());
            putIf(params, "page", input.getPage());
            putIf(params, "limit", input.getLimit());
            putIf(params, "cursor", input.getCursor());
        }
        return core.getHttp().get("/stores/" + storeId + "/affiliates", params.isEmpty() ? null : params);
    }

    public HttpResponse get(String storeId) throws Exception {
        return get(storeId, null);
    }

    public HttpResponse create(String storeId, CreateAffiliateRequest input) throws Exception {
        return core.getHttp().post("/stores/" + storeId + "/affiliates", input);
    }

    public HttpResponse update(String storeId, String affiliateId, UpdateAffiliateRequest input) throws Exception {
        return core.getHttp().put("/stores/" + storeId + "/affiliates/" + affiliateId, input);
    }

    public HttpResponse delete(String storeId, String affiliateId) throws Exception {
        return core.getHttp().delete("/stores/" + storeId + "/affiliates/" + affiliateId);
    }

    public HttpResponse trackClick(String storeId, TrackAffiliateClickRequest input) throws Exception {
        return core.getHttp().post("/stores/" + storeId + "/clicks", input);
    }

    public HttpResponse trackClick(String storeId, String ref) throws Exception {
        return trackClick(storeId, new TrackAffiliateClickRequest(ref));
    }

    private void putIf(Map<String, Object> map, String key, Object value) {
        if (value != null) {
            map.put(key, value);
        }
    }
}
