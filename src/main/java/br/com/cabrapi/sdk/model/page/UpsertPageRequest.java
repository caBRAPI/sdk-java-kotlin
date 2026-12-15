package br.com.cabrapi.sdk.model.page;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class UpsertPageRequest {
    private String domain;
    private String html;
    private String template;


    public UpsertPageRequest(String domain, String html) {
        this.domain = domain;
        this.html = html;
    }
}
