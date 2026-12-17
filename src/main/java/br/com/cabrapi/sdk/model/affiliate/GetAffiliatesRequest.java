package br.com.cabrapi.sdk.model.affiliate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetAffiliatesRequest {
    private String id;
    private String name;
    private String email;
    private String code;
    private AffiliateStatus status;
    private Boolean statistics;
    private String from;
    private String to;
    private Integer page;
    private Integer limit;
    private String cursor;

    public GetAffiliatesRequest(Integer page, Integer limit) {
        this.page = page;
        this.limit = limit;
    }
}
