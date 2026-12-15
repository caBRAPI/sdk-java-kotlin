package br.com.cabrapi.sdk.model.payment;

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
public class CreatePaymentRequest {
    private String name;
    private String email;
    private String cpf;
    private PaymentCreateGateway gateway;
    private String coupon;
    private Map<String, Object> metadata;
    private List<CreatePaymentItem> items;
}
