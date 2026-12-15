package br.com.cabrapi.sdk.model.category;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class CategoryDetails extends Category {
    private List<Object> products;
    private List<Object> coupons;
}
