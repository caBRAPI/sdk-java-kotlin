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
public class Payment {
    private String id;
    private String uuid;
    private PaymentStatus status;
    private String name;
    private String email;
    private String cpf;
    private Double price;
    private PaymentGateway gateway;
    private PaymentShipmentStatus shipment;
    private String storeId;
    private Map<String, Object> metadata;
}
