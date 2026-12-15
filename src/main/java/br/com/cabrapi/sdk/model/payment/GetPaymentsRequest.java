package br.com.cabrapi.sdk.model.payment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetPaymentsRequest {
    private Integer page;
    private Integer limit;


    public GetPaymentsRequest(Integer page, Integer limit) {
        this.page = page;
        this.limit = limit;
    }
}
