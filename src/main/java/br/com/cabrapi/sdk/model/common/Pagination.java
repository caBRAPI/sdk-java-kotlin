package br.com.cabrapi.sdk.model.common;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Pagination {
    private int page;
    private int limit;
    private int total;
    private int totalPages;
    private String nextCursor;
    private Boolean hasMore;
}
