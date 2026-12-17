package br.com.cabrapi.sdk.model.affiliate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class UpdateAffiliateRequest {
    private String name;
    private String email;
    private String code;
    private String image;
    private AffiliateStatus status;
    private Map<String, Object> metadata;
    private List<AffiliateCommissionRule> commissionRules;
}
