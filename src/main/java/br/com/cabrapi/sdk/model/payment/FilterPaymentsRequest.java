package br.com.cabrapi.sdk.model.payment;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class FilterPaymentsRequest {
    private String id;
    private String uuid;
    private PaymentStatus status;
    private String name;
    private String email;
    private String cpf;
    private Double price;
    private Double minPrice;
    private Double maxPrice;
    private Boolean coupon;
    private PaymentGateway gateway;
    private PaymentShipmentStatus shipment;
    private String createdAtFrom;
    private String createdAtTo;
    private String updatedAtFrom;
    private String updatedAtTo;
    private String productId;
    private String metadataKey;
    private String metadataValue;
    private PaymentSortBy sortBy;
    private PaymentSortOrder sortOrder;
    private Integer page;
    private Integer limit;
}
