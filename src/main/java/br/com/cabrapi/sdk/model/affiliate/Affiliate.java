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
public class Affiliate {
    private String id;
    private String name;
    private String email;
    private String code;
    private String image;
    private AffiliateStatus status;
    private String pausedAt;
    private List<AffiliateCommissionRule> commissionRules;
    private Map<String, Object> metadata;
    private String storeId;
    private String createdAt;
    private String updatedAt;
    private AffiliateStatistics statistics;
    private AffiliateMetrics metrics;
}
