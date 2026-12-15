package br.com.cabrapi.sdk.model.store;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class StoreDetails extends Store {
    private String ownerId;
    private String deletedAt;
    private List<Object> categories;
    private List<Object> products;
    private List<Object> coupons;
    private List<Object> payment;
}
