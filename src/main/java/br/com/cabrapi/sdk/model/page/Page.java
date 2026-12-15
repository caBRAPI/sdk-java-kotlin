package br.com.cabrapi.sdk.model.page;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Page {
    private String domain;
    private String html;
    private String template;
    private String version;
    private String createdAt;
    private String updatedAt;
    private PageStore store;



    @Getter
    @Setter
    @NoArgsConstructor
    @Accessors(chain = true)
    public static class PageStore {
        private String ownerId;
        private String id;
    }
}
