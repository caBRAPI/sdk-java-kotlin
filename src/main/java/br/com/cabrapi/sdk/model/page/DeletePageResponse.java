package br.com.cabrapi.sdk.model.page;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class DeletePageResponse {
    private boolean status;
    private String code;
}
