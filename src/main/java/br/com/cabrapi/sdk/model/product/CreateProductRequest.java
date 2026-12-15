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
public class CreateProductRequest {
    private String name;
    private String image;
    private String description;
    private List<String> categoryIds;
    private ProductDelivery delivery;
    private double price;
    private Integer stock;
    private Boolean disabled;
    private Map<String, Object> metadata;


    public CreateProductRequest(String name, ProductDelivery delivery, double price) {
        this.name = name;
        this.delivery = delivery;
        this.price = price;
    }
}
