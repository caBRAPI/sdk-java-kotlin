package br.com.cabrapi.sdk.model.coupon;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetCouponByIdResponse {
    private boolean status;
    private String code;
    private Coupon coupon;
}
