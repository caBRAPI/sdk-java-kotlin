package br.com.cabrapi.sdk.model.store;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Store {
    private String id;
    private String name;
    private int position;
    private String description;
    private String image;
    private String domain;
    private StoreTemplate template;
    private Map<String, Object> metadata;
    private String createdAt;
    private String updatedAt;
}
