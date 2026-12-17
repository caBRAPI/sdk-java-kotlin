package br.com.cabrapi.sdk.model.affiliate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class AffiliateMetricSeries {
    private Integer totalCount;
    private Double totalValue;
    private List<AffiliateMetricGraphPoint> graph;
}
