package br.com.cabrapi.sdk.model.webhook;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class CreateWebhookRequest {
    private String url;


    public CreateWebhookRequest(String url) {
        this.url = url;
    }
}
