package org.example.democodeslide.dto;

import lombok.Builder;

@Builder
public record ProductResponse(
        Integer id,
        String name,
        Double price
) {

}

