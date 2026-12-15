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
public class CreateStoreRequest {
    private StoreTemplate template;
    private String name;
    private String description;
    private String image;
    private Map<String, Object> metadata;
    private StoreDomainInput domain;
    private Integer position;


    public CreateStoreRequest(StoreTemplate template) {
        this.template = template;
    }
}
