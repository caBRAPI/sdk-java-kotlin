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
public class UpdateProductRequest {
    private String name;
    private String image;
    private String description;
    private List<String> categoryIds;
    private ProductDelivery delivery;
    private Double price;
    private Integer stock;
    private Boolean disabled;
    private Integer position;
    private Map<String, Object> metadata;
}
