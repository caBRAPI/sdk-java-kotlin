package br.com.cabrapi.sdk.model.affiliate;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class TrackAffiliateClickRequest {
    private String ref;

    public TrackAffiliateClickRequest(String ref) {
        this.ref = ref;
    }
}
