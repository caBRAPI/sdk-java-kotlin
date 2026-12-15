package br.com.cabrapi.sdk.model.coupon;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetCouponsRequest {
    private Integer page;
    private Integer limit;


    public GetCouponsRequest(Integer page, Integer limit) {
        this.page = page;
        this.limit = limit;
    }
}
