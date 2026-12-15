package br.com.cabrapi.sdk.model.category;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import br.com.cabrapi.sdk.model.common.Pagination;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetCategoriesResponse {
    private boolean status;
    private String code;
    private List<Category> categories;
    private Pagination pagination;
}
