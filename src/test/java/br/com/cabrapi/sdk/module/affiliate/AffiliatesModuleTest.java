package br.com.cabrapi.sdk.module.affiliate;

import br.com.cabrapi.sdk.caBRAPI;
import br.com.cabrapi.sdk.client.CoreClient;
import br.com.cabrapi.sdk.client.HttpClient.HttpResponse;
import br.com.cabrapi.sdk.model.affiliate.*;
import br.com.cabrapi.sdk.util.Json;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

public class AffiliatesModuleTest {

    private static class RecordedRequest {
        String method;
        String path;
        String query;
        String authorization;
        String body;
    }

    private static class StubServer {
        final HttpServer server;
        final String baseURL;
        final AtomicReference<RecordedRequest> lastRequest = new AtomicReference<>();
        int responseStatus = 200;
        String responseBody = "{}";

        StubServer() throws IOException {
            this.server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
            this.server.createContext("/", new HttpHandler() {
                @Override
                public void handle(HttpExchange exchange) throws IOException {
                    RecordedRequest req = new RecordedRequest();
                    req.method = exchange.getRequestMethod();
                    req.path = exchange.getRequestURI().getPath();
                    req.query = exchange.getRequestURI().getRawQuery();
                    req.authorization = exchange.getRequestHeaders().getFirst("Authorization");
                    req.body = readAll(exchange.getRequestBody());
                    lastRequest.set(req);

                    byte[] bytes = responseBody.getBytes(StandardCharsets.UTF_8);
                    exchange.getResponseHeaders().set("Content-Type", "application/json");
                    exchange.sendResponseHeaders(responseStatus, bytes.length);
                    try (OutputStream os = exchange.getResponseBody()) {
                        os.write(bytes);
                    }
                }
            });
            this.server.start();
            this.baseURL = "http://127.0.0.1:" + server.getAddress().getPort() + "/v1";
        }

        void stop() {
            server.stop(0);
        }

        private static String readAll(InputStream is) throws IOException {
            if (is == null) return "";
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = is.read(buf)) != -1) {
                baos.write(buf, 0, n);
            }
            return new String(baos.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    public void testClientExposesAffiliatesModule() {
        caBRAPI client = new caBRAPI("test-api-key");
        assertNotNull("caBRAPI.affiliates() must not be null", client.affiliates());
    }

    public void testListAffiliatesWithFiltersAndStatistics() throws Exception {
        StubServer stub = new StubServer();
        try {
            stub.responseStatus = 200;
            stub.responseBody = "{"
                + "\"code\":\"AFFILIATES_FETCHED\","
                + "\"affiliates\":[{"
                + "\"id\":\"aff-1\","
                + "\"name\":\"Jane Doe\","
                + "\"email\":\"jane@example.com\","
                + "\"code\":\"jane-doe\","
                + "\"image\":\"https://cdn.example.com/jane.png\","
                + "\"status\":\"ativo\","
                + "\"pausedAt\":null,"
                + "\"commissionRules\":["
                + "{\"type\":\"DEFAULT\",\"commission\":10,\"position\":0},"
                + "{\"type\":\"PRODUCT\",\"targetId\":\"prod-1\",\"commission\":15.5,\"position\":1}"
                + "],"
                + "\"metadata\":{\"channel\":\"youtube\"},"
                + "\"storeId\":\"store-1\","
                + "\"createdAt\":\"2026-12-01T10:00:00Z\","
                + "\"updatedAt\":\"2026-12-10T12:00:00Z\","
                + "\"statistics\":{\"revenue\":1250.75,\"sales\":12,\"clicks\":340},"
                + "\"metrics\":{"
                + "\"commissions\":{\"totalCount\":12,\"totalValue\":125.08,\"graph\":[{\"date\":\"2026-12-05\",\"total\":50.5}]},"
                + "\"affiliateRevenue\":{\"totalCount\":12,\"totalValue\":1250.75,\"graph\":[{\"date\":\"2026-12-05\",\"total\":505.0}]}"
                + "}"
                + "}],"
                + "\"pagination\":{\"page\":1,\"limit\":20,\"total\":1,\"totalPages\":1,\"nextCursor\":\"cur-abc\",\"hasMore\":false}"
                + "}";

            caBRAPI api = new caBRAPI(new CoreClient.Options("secret-key").baseURL(stub.baseURL));
            GetAffiliatesRequest req = new GetAffiliatesRequest(1, 20)
                .setId("aff-1")
                .setName("Jane")
                .setEmail("jane@example.com")
                .setCode("jane-doe")
                .setStatus(AffiliateStatus.ativo)
                .setStatistics(true)
                .setFrom("2026-12-01")
                .setTo("2026-12-31");

            HttpResponse res = api.affiliates().get("store-1", req);
            assertEquals(200, res.getStatus());

            RecordedRequest recorded = stub.lastRequest.get();
            assertEquals("GET", recorded.method);
            assertEquals("/v1/stores/store-1/affiliates", recorded.path);
            assertEquals("secret-key", recorded.authorization);
            assertTrue("query should include id", recorded.query.contains("id=aff-1"));
            assertTrue("query should include name", recorded.query.contains("name=Jane"));
            assertTrue("query should include email", recorded.query.contains("email=jane%40example.com"));
            assertTrue("query should include code", recorded.query.contains("code=jane-doe"));
            assertTrue("query should include status=ativo", recorded.query.contains("status=ativo"));
            assertTrue("query should include statistics=true", recorded.query.contains("statistics=true"));
            assertTrue("query should include from", recorded.query.contains("from=2026-12-01"));
            assertTrue("query should include to", recorded.query.contains("to=2026-12-31"));
            assertTrue("query should include page=1", recorded.query.contains("page=1"));
            assertTrue("query should include limit=20", recorded.query.contains("limit=20"));

            GetAffiliatesResponse parsed = res.parse(GetAffiliatesResponse.class);
            assertNotNull("parsed response must not be null", parsed);
            assertEquals("AFFILIATES_FETCHED", parsed.getCode());
            assertNotNull("affiliates list must not be null", parsed.getAffiliates());
            assertEquals(1, parsed.getAffiliates().size());

            Affiliate aff = parsed.getAffiliates().get(0);
            assertEquals("aff-1", aff.getId());
            assertEquals("Jane Doe", aff.getName());
            assertEquals("jane@example.com", aff.getEmail());
            assertEquals("jane-doe", aff.getCode());
            assertEquals("https://cdn.example.com/jane.png", aff.getImage());
            assertEquals(AffiliateStatus.ativo, aff.getStatus());
            assertNull(aff.getPausedAt());
            assertEquals("store-1", aff.getStoreId());
            assertNotNull("metadata must not be null", aff.getMetadata());
            assertEquals("youtube", aff.getMetadata().get("channel"));

            List<AffiliateCommissionRule> rules = aff.getCommissionRules();
            assertNotNull("commissionRules must not be null", rules);
            assertEquals(2, rules.size());
            assertEquals(AffiliateCommissionRuleType.DEFAULT, rules.get(0).getType());
            assertEquals(Double.valueOf(10.0), rules.get(0).getCommission());
            assertEquals(Integer.valueOf(0), rules.get(0).getPosition());
            assertNull(rules.get(0).getTargetId());
            assertEquals(AffiliateCommissionRuleType.PRODUCT, rules.get(1).getType());
            assertEquals("prod-1", rules.get(1).getTargetId());
            assertEquals(Double.valueOf(15.5), rules.get(1).getCommission());
            assertEquals(Integer.valueOf(1), rules.get(1).getPosition());

            assertNotNull("statistics must not be null", aff.getStatistics());
            assertEquals(Double.valueOf(1250.75), aff.getStatistics().getRevenue());
            assertEquals(Integer.valueOf(12), aff.getStatistics().getSales());
            assertEquals(Integer.valueOf(340), aff.getStatistics().getClicks());

            assertNotNull("metrics must not be null", aff.getMetrics());
            assertNotNull("commissions metric must not be null", aff.getMetrics().getCommissions());
            assertEquals(Integer.valueOf(12), aff.getMetrics().getCommissions().getTotalCount());
            assertEquals(Double.valueOf(125.08), aff.getMetrics().getCommissions().getTotalValue());
            assertEquals(1, aff.getMetrics().getCommissions().getGraph().size());
            assertEquals("2026-12-05", aff.getMetrics().getCommissions().getGraph().get(0).getDate());
            assertEquals(Double.valueOf(50.5), aff.getMetrics().getCommissions().getGraph().get(0).getTotal());

            assertNotNull("affiliateRevenue metric must not be null", aff.getMetrics().getAffiliateRevenue());
            assertEquals(Integer.valueOf(12), aff.getMetrics().getAffiliateRevenue().getTotalCount());
            assertEquals(Double.valueOf(1250.75), aff.getMetrics().getAffiliateRevenue().getTotalValue());
            assertEquals(1, aff.getMetrics().getAffiliateRevenue().getGraph().size());

            assertNotNull("pagination must not be null", parsed.getPagination());
            assertEquals(1, parsed.getPagination().getPage());
            assertEquals(20, parsed.getPagination().getLimit());
            assertEquals(1, parsed.getPagination().getTotal());
            assertEquals(1, parsed.getPagination().getTotalPages());
            assertEquals("cur-abc", parsed.getPagination().getNextCursor());
            assertEquals(Boolean.FALSE, parsed.getPagination().getHasMore());
        } finally {
            stub.stop();
        }
    }

    public void testListAffiliatesCursorAndDefaultOverload() throws Exception {
        StubServer stub = new StubServer();
        try {
            stub.responseStatus = 200;
            stub.responseBody = "{"
                + "\"code\":\"AFFILIATES_FETCHED\","
                + "\"affiliates\":[],"
                + "\"pagination\":{\"nextCursor\":\"next-token\",\"hasMore\":true,\"limit\":10}"
                + "}";

            caBRAPI api = new caBRAPI(new CoreClient.Options("secret-key").baseURL(stub.baseURL));

            HttpResponse defaultRes = api.affiliates().get("store-1");
            assertEquals(200, defaultRes.getStatus());
            assertNull(stub.lastRequest.get().query);

            HttpResponse cursorRes = api.affiliates().get(
                "store-1",
                new GetAffiliatesRequest().setCursor("prev-token").setLimit(10)
            );
            assertEquals(200, cursorRes.getStatus());
            assertEquals("limit=10&cursor=prev-token", stub.lastRequest.get().query);

            GetAffiliatesResponse parsed = cursorRes.parse(GetAffiliatesResponse.class);
            assertEquals("next-token", parsed.getPagination().getNextCursor());
            assertEquals(Boolean.TRUE, parsed.getPagination().getHasMore());
            assertEquals(10, parsed.getPagination().getLimit());
        } finally {
            stub.stop();
        }
    }

    public void testCreateAffiliate() throws Exception {
        StubServer stub = new StubServer();
        try {
            stub.responseStatus = 201;
            stub.responseBody = "{"
                + "\"code\":\"AFFILIATE_CREATED\","
                + "\"affiliate\":{"
                + "\"id\":\"aff-new\","
                + "\"name\":\"John Partner\","
                + "\"email\":\"john@example.com\","
                + "\"code\":\"john-partner\","
                + "\"status\":\"ativo\","
                + "\"storeId\":\"store-1\","
                + "\"createdAt\":\"2026-12-16T00:00:00Z\","
                + "\"updatedAt\":\"2026-12-16T00:00:00Z\""
                + "}"
                + "}";

            caBRAPI api = new caBRAPI(new CoreClient.Options("secret-key").baseURL(stub.baseURL));
            CreateAffiliateRequest req = new CreateAffiliateRequest("John Partner", "john@example.com", "john-partner")
                .setImage("https://cdn.example.com/john.png")
                .setMetadata(Collections.<String, Object>singletonMap("tier", "gold"))
                .setCommissionRules(Arrays.asList(
                    new AffiliateCommissionRule(AffiliateCommissionRuleType.DEFAULT, 12.0, 0),
                    new AffiliateCommissionRule(AffiliateCommissionRuleType.COUPON, "VIP10", 20.0, 1)
                ));

            HttpResponse res = api.affiliates().create("store-1", req);
            assertEquals(201, res.getStatus());

            RecordedRequest recorded = stub.lastRequest.get();
            assertEquals("POST", recorded.method);
            assertEquals("/v1/stores/store-1/affiliates", recorded.path);
            assertEquals("secret-key", recorded.authorization);
            assertTrue("body should contain name", recorded.body.contains("\"name\":\"John Partner\""));
            assertTrue("body should contain email", recorded.body.contains("\"email\":\"john@example.com\""));
            assertTrue("body should contain code", recorded.body.contains("\"code\":\"john-partner\""));
            assertTrue("body should contain DEFAULT rule", recorded.body.contains("\"type\":\"DEFAULT\""));
            assertTrue("body should contain COUPON rule", recorded.body.contains("\"type\":\"COUPON\""));
            assertTrue("body should contain targetId", recorded.body.contains("\"targetId\":\"VIP10\""));

            CreateAffiliateResponse parsed = res.parse(CreateAffiliateResponse.class);
            assertEquals("AFFILIATE_CREATED", parsed.getCode());
            assertNotNull("affiliate must not be null", parsed.getAffiliate());
            assertEquals("aff-new", parsed.getAffiliate().getId());
            assertEquals(AffiliateStatus.ativo, parsed.getAffiliate().getStatus());
        } finally {
            stub.stop();
        }
    }

    public void testUpdateAffiliate() throws Exception {
        StubServer stub = new StubServer();
        try {
            stub.responseStatus = 200;
            stub.responseBody = "{"
                + "\"code\":\"AFFILIATE_UPDATED\","
                + "\"affiliate\":{"
                + "\"id\":\"aff-1\","
                + "\"name\":\"John Updated\","
                + "\"email\":\"john@example.com\","
                + "\"code\":\"john-partner\","
                + "\"status\":\"inativo\","
                + "\"pausedAt\":\"2026-12-16T01:00:00Z\","
                + "\"storeId\":\"store-1\","
                + "\"createdAt\":\"2026-12-01T00:00:00Z\","
                + "\"updatedAt\":\"2026-12-16T01:00:00Z\""
                + "}"
                + "}";

            caBRAPI api = new caBRAPI(new CoreClient.Options("secret-key").baseURL(stub.baseURL));
            UpdateAffiliateRequest req = new UpdateAffiliateRequest()
                .setName("John Updated")
                .setStatus(AffiliateStatus.inativo);

            HttpResponse res = api.affiliates().update("store-1", "aff-1", req);
            assertEquals(200, res.getStatus());

            RecordedRequest recorded = stub.lastRequest.get();
            assertEquals("PUT", recorded.method);
            assertEquals("/v1/stores/store-1/affiliates/aff-1", recorded.path);
            assertTrue("body should contain status inativo", recorded.body.contains("\"status\":\"inativo\""));
            assertTrue("body should contain updated name", recorded.body.contains("\"name\":\"John Updated\""));

            UpdateAffiliateResponse parsed = res.parse(UpdateAffiliateResponse.class);
            assertEquals("AFFILIATE_UPDATED", parsed.getCode());
            assertEquals(AffiliateStatus.inativo, parsed.getAffiliate().getStatus());
            assertEquals("2026-12-16T01:00:00Z", parsed.getAffiliate().getPausedAt());
        } finally {
            stub.stop();
        }
    }

    public void testDeleteAffiliate() throws Exception {
        StubServer stub = new StubServer();
        try {
            stub.responseStatus = 200;
            stub.responseBody = "{\"code\":\"AFFILIATE_DELETED\"}";

            caBRAPI api = new caBRAPI(new CoreClient.Options("secret-key").baseURL(stub.baseURL));
            HttpResponse res = api.affiliates().delete("store-1", "aff-1");
            assertEquals(200, res.getStatus());

            RecordedRequest recorded = stub.lastRequest.get();
            assertEquals("DELETE", recorded.method);
            assertEquals("/v1/stores/store-1/affiliates/aff-1", recorded.path);
            assertEquals("secret-key", recorded.authorization);

            DeleteAffiliateResponse parsed = res.parse(DeleteAffiliateResponse.class);
            assertEquals("AFFILIATE_DELETED", parsed.getCode());
        } finally {
            stub.stop();
        }
    }

    public void testTrackAffiliateClickPublic() throws Exception {
        StubServer stub = new StubServer();
        try {
            stub.responseStatus = 200;
            stub.responseBody = "{\"code\":\"CLICK_TRACKED\"}";

            caBRAPI publicClient = new caBRAPI(new CoreClient.Options().baseURL(stub.baseURL));

            HttpResponse res1 = publicClient.affiliates().trackClick("store-1", "my-affiliate");
            assertEquals(200, res1.getStatus());
            RecordedRequest rec1 = stub.lastRequest.get();
            assertEquals("POST", rec1.method);
            assertEquals("/v1/stores/store-1/clicks", rec1.path);
            assertNull(rec1.authorization);
            assertEquals("{\"ref\":\"my-affiliate\"}", rec1.body);
            assertEquals("CLICK_TRACKED", res1.parse(TrackAffiliateClickResponse.class).getCode());

            stub.responseBody = "{\"code\":\"CLICK_IGNORED\"}";
            HttpResponse res2 = publicClient.affiliates().trackClick("store-1", new TrackAffiliateClickRequest("unknown-ref"));
            assertEquals(200, res2.getStatus());
            assertEquals("{\"ref\":\"unknown-ref\"}", stub.lastRequest.get().body);
            assertEquals("CLICK_IGNORED", res2.parse(TrackAffiliateClickResponse.class).getCode());
        } finally {
            stub.stop();
        }
    }

    public void testAffiliateJsonSerializationRoundTrip() {
        Map<String, Object> metadata = new LinkedHashMap<>();
        metadata.put("source", "discord");

        CreateAffiliateRequest req = new CreateAffiliateRequest("Creator", "creator@example.com", "creator-01")
            .setMetadata(metadata)
            .setCommissionRules(Arrays.asList(
                new AffiliateCommissionRule(AffiliateCommissionRuleType.DEFAULT, 10.0, 0),
                new AffiliateCommissionRule(AffiliateCommissionRuleType.CATEGORY, "cat-1", 15.0, 1)
            ));

        String json = Json.toJson(req);
        CreateAffiliateRequest decoded = Json.fromJson(json, CreateAffiliateRequest.class);
        assertEquals("Creator", decoded.getName());
        assertEquals("creator@example.com", decoded.getEmail());
        assertEquals("creator-01", decoded.getCode());
        assertEquals("discord", decoded.getMetadata().get("source"));
        assertEquals(2, decoded.getCommissionRules().size());
        assertEquals(AffiliateCommissionRuleType.CATEGORY, decoded.getCommissionRules().get(1).getType());
        assertEquals("cat-1", decoded.getCommissionRules().get(1).getTargetId());
    }

    private static void assertEquals(Object expected, Object actual) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError("Expected <" + expected + "> but was <" + actual + ">");
        }
    }

    private static void assertNotNull(String message, Object obj) {
        if (obj == null) {
            throw new AssertionError(message);
        }
    }

    private static void assertNull(Object obj) {
        if (obj != null) {
            throw new AssertionError("Expected null but was <" + obj + ">");
        }
    }

    private static void assertTrue(String message, boolean condition) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
