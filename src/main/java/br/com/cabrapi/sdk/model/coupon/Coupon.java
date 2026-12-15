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
public class Coupon {
    private String id;
    private String code;
    private int position;
    private int discount;
    private int useLimit;
    private String expiredAt;
    private String storeId;
    private List<CouponRelationRef> products;
    private List<CouponRelationRef> categories;
    private String createdAt;
    private String updatedAt;
}
