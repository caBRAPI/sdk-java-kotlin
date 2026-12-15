package br.com.cabrapi.sdk.model.product;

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
public class GetProductsResponse {
    private boolean status;
    private String code;
    private List<Product> products;
    private Pagination pagination;
}
