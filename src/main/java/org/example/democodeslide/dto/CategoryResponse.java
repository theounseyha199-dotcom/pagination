package org.example.democodeslide.dto;

import lombok.Builder;
import java.util.List;

@Builder
public record CategoryResponse(
        String name,
        String description,
        List<ProductResponse> products
) {

}
