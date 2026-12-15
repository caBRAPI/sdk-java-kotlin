package br.com.cabrapi.sdk.client;

import lombok.Getter;
import lombok.NoArgsConstructor;

public class CoreClient {

    @Getter
    @NoArgsConstructor
    public static class Options {
        private String apiKey;
        private String baseURL;

        public Options(String apiKey) {
            this.apiKey = apiKey;
        }

        public Options apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        public Options baseURL(String baseURL) {
            this.baseURL = baseURL;
            return this;
        }
    }

    @Getter
    private final HttpClient http;

    public CoreClient(Options options) {
        this.http = new HttpClient(
            options.getBaseURL(),
            options.getApiKey(),
            HttpClient.DEFAULT_TIMEOUT
        );
    }
}
