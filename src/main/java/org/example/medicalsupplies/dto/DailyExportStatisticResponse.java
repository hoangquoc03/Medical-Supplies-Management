package org.example.medicalsupplies.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DailyExportStatisticResponse {

    private Long supplyId;

    private String supplyName;

    private Long totalExportQuantity;
}