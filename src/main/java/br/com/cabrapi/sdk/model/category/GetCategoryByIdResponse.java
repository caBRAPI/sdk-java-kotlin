package br.com.cabrapi.sdk.model.category;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetCategoryByIdResponse {
    private boolean status;
    private String code;
    private CategoryDetails category;
}
