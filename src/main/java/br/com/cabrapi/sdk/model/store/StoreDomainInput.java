package br.com.cabrapi.sdk.model.store;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class StoreDomainInput {
    private StoreDomainType type;
    private String value;


    public StoreDomainInput(StoreDomainType type, String value) {
        this.type = type;
        this.value = value;
    }
}
