package br.com.cabrapi.sdk.model.webhook;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class GetWebhooksResponse {
    private List<String> webhooks;
    private int max;
}
