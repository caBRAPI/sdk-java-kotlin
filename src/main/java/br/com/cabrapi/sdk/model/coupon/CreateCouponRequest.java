package br.com.cabrapi.sdk.model.coupon;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class CreateCouponRequest {
    private String code;
    private int discount;
    private Integer useLimit;
    private String expiredAt;
    private List<String> productIds;
    private List<String> categoryIds;


    public CreateCouponRequest(String code, int discount) {
        this.code = code;
        this.discount = discount;
    }
}
