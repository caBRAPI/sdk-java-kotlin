package br.com.cabrapi.sdk.model.affiliate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class AffiliateCommissionRule {
    private AffiliateCommissionRuleType type;
    private String targetId;
    private Double commission;
    private Integer position;

    public AffiliateCommissionRule(AffiliateCommissionRuleType type, Double commission, Integer position) {
        this.type = type;
        this.commission = commission;
        this.position = position;
    }

    public AffiliateCommissionRule(AffiliateCommissionRuleType type, String targetId, Double commission, Integer position) {
        this.type = type;
        this.targetId = targetId;
        this.commission = commission;
        this.position = position;
    }
}
