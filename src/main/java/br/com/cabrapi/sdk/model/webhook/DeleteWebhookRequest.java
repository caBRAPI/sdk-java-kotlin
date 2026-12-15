package br.com.cabrapi.sdk.model.webhook;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class DeleteWebhookRequest {
    private String url;


    public DeleteWebhookRequest(String url) {
        this.url = url;
    }
}
