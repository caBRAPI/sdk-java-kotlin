package br.com.cabrapi.sdk.model.payment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class UpdatePaymentResponse {
    private boolean status;
    private String code;
    private UpdatedPayment payment;



    @Getter
    @Setter
    @NoArgsConstructor
    @Accessors(chain = true)
    public static class UpdatedPayment {
        private String id;
        private PaymentStatus status;
        private PaymentShipmentStatus shipment;
        private Map<String, Object> metadata;
    }
}
