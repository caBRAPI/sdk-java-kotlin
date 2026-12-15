package br.com.cabrapi.sdk.model.product;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetProductsRequest {
    private Integer page;
    private Integer limit;


    public GetProductsRequest(Integer page, Integer limit) {
        this.page = page;
        this.limit = limit;
    }
}
