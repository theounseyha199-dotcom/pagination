package org.example.democodeslide.dto;

public record ProductRequest(
        String name,
        Double price,
        Integer categoryId
) {

}

