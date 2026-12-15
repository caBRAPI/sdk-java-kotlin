package br.com.cabrapi.sdk.model.payment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class CreatePaymentItem {
    private String productId;
    private int quantity;


    public CreatePaymentItem(String productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
}
