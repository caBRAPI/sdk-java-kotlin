package br.com.cabrapi.sdk.model.category;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class UpdateCategoryRequest {
    private String name;
    private String description;
    private String image;
    private Map<String, Object> metadata;
    private Integer position;
}
