package org.example.medicalsupplies.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.medicalsupplies.dto.*;
import org.example.medicalsupplies.entity.Supply;
import org.example.medicalsupplies.response.ApiResponse;
import org.example.medicalsupplies.service.SupplyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/supplies")
@RequiredArgsConstructor
public class SupplyController {

    private final SupplyService supplyService;

    @PostMapping
    public ResponseEntity<ApiResponse<Supply>> createSupply(
            @Valid @RequestBody CreateSupplyRequest request
    ) {

        Supply supply = supplyService.createSupply(request);

        ApiResponse<Supply> response =
                ApiResponse.<Supply>builder()
                        .status(201)
                        .message("Tạo vật tư thành công")
                        .data(supply)
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<Supply>>> getAllSupplies() {

        List<Supply> supplies =
                supplyService.getAllSupplies();

        ApiResponse<List<Supply>> response =
                ApiResponse.<List<Supply>>builder()
                        .status(200)
                        .message("Lấy danh sách vật tư thành công")
                        .data(supplies)
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.ok(response);
    }
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Supply>>> searchSupplies(
            @RequestParam("name") String name
    ) {

        List<Supply> supplies =
                supplyService.searchSupplies(name);

        ApiResponse<List<Supply>> response =
                ApiResponse.<List<Supply>>builder()
                        .status(200)
                        .message("Tìm kiếm thành công")
                        .data(supplies)
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.ok(response);
    }
    @PatchMapping("/{id}/export")
    public ResponseEntity<ApiResponse<Supply>> exportSupply(
            @PathVariable Long id,
            @Valid @RequestBody ExportSupplyRequest request
    ) {

        Supply supply =
                supplyService.exportSupply(
                        id,
                        request.getAmount()
                );

        ApiResponse<Supply> response =
                ApiResponse.<Supply>builder()
                        .status(200)
                        .message("Xuất kho thành công")
                        .data(supply)
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.ok(response);
    }
    @PatchMapping("/{id}/import")
    public ResponseEntity<ApiResponse<Supply>> importSupply(
            @PathVariable Long id,
            @Valid @RequestBody ImportSupplyRequest request
    ) {

        Supply supply =
                supplyService.importSupply(
                        id,
                        request.getAmount()
                );

        ApiResponse<Supply> response =
                ApiResponse.<Supply>builder()
                        .status(200)
                        .message("Nhập kho thành công")
                        .data(supply)
                        .timestamp(LocalDateTime.now())
                        .build();

        return ResponseEntity.ok(response);
    }
    @GetMapping("/statistics/daily-export")
    public ResponseEntity<ApiResponse<List<DailyExportStatisticResponse>>>
    dailyExportStatistics() {

        List<DailyExportStatisticResponse> result =
                supplyService.getDailyExportStatistics();

        return ResponseEntity.ok(
                ApiResponse.<List<DailyExportStatisticResponse>>builder()
                        .status(200)
                        .message("Thống kê xuất kho trong ngày thành công")
                        .data(result)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
    @GetMapping("/statistics/top-export")
    public ResponseEntity<ApiResponse<TopExportResponse>>
    topExportStatistics() {

        TopExportResponse result =
                supplyService.getTopExportSupply();

        return ResponseEntity.ok(
                ApiResponse.<TopExportResponse>builder()
                        .status(200)
                        .message("Thống kê vật tư xuất kho nhiều nhất thành công")
                        .data(result)
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }
}