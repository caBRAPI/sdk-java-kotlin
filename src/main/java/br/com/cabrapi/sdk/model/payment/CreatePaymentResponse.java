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
public class CreatePaymentResponse {
    private boolean status;
    private Data data;



    @Getter
    @Setter
    @NoArgsConstructor
    @Accessors(chain = true)
    public static class Data {
        private Service service;
        private PaymentData payment;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @Accessors(chain = true)
    public static class Service {
        private String type;
        private String method;
        private String payment;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @Accessors(chain = true)
    public static class PaymentData {
        private String uuid;
        private String url;
        private QrCode qrCode;


        @Getter
        @Setter
        @NoArgsConstructor
        @Accessors(chain = true)
        public static class QrCode {
            private String image;
            private String base64;
        }
    }
}
