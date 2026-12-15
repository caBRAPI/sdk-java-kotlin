package br.com.cabrapi.sdk.model.payment;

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
public class FilterPaymentsResponse {
    private boolean status;
    private String code;
    private List<Payment> payments;
    private Pagination pagination;
}
