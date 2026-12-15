package br.com.cabrapi.sdk.model.payment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class DeletePaymentResponse {
    private boolean status;
    private String code;
    private String message;
}
