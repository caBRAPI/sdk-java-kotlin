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
public class Category {
    private String id;
    private String name;
    private String description;
    private String image;
    private Map<String, Object> metadata;
    private int position;
    private String storeId;
    private String createdAt;
    private String updatedAt;
}
