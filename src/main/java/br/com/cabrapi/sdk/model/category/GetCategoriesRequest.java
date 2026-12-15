package br.com.cabrapi.sdk.model.category;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetCategoriesRequest {
    private Integer page;
    private Integer limit;


    public GetCategoriesRequest(Integer page, Integer limit) {
        this.page = page;
        this.limit = limit;
    }
}
