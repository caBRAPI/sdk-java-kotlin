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
public class UpdateCouponRequest {
    private String code;
    private Integer discount;
    private Integer position;
    private Integer useLimit;
    private String expiredAt;
    private List<String> productIds;
    private List<String> categoryIds;
}
