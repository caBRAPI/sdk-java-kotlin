package br.com.cabrapi.sdk.model.product;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Product {
    private String id;
    private String name;
    private boolean disabled;
    private int position;
    private String description;
    private double price;
    private String image;
    private ProductDelivery delivery;
    private int stock;
    private int sold;
    private String storeId;
    private Map<String, Object> metadata;
    private String createdAt;
    private String updatedAt;
    private List<ProductCategoryRef> categories;
}
