package org.example.medicalsupplies.service;

import org.example.medicalsupplies.dto.CreateSupplyRequest;
import org.example.medicalsupplies.dto.DailyExportStatisticResponse;
import org.example.medicalsupplies.dto.TopExportResponse;
import org.example.medicalsupplies.dto.UpdateSupplyRequest;
import org.example.medicalsupplies.entity.Supply;

import java.util.List;

public interface SupplyService {

    Supply createSupply(CreateSupplyRequest request);
    Supply updateSupply(
            Long id,
            UpdateSupplyRequest request
    );
    void deleteSupply(Long id);
    List<Supply> getAllSupplies();
    List<Supply> searchSupplies(String name);
    Supply exportSupply(
            Long id,
            Integer amount
    );
    Supply importSupply(
            Long id,
            Integer amount
    );
    List<DailyExportStatisticResponse>
    getDailyExportStatistics();
    TopExportResponse getTopExportSupply();
}