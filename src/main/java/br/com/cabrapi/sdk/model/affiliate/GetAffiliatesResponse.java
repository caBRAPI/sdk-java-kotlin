package br.com.cabrapi.sdk.model.affiliate;

import br.com.cabrapi.sdk.model.common.Pagination;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetAffiliatesResponse {
    private String code;
    private List<Affiliate> affiliates;
    private Pagination pagination;
}
