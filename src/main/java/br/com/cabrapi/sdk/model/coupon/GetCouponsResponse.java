package br.com.cabrapi.sdk.model.coupon;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import br.com.cabrapi.sdk.model.common.Pagination;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetCouponsResponse {
    private boolean status;
    private String code;
    private List<Coupon> coupons;
    private Pagination pagination;
}
