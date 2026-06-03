package org.example.medicalsupplies.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TopExportResponse {

    private String topSupplyName;

    private Long totalExportQuantity;
}