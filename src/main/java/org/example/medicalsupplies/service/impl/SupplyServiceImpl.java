package org.example.medicalsupplies.service.impl;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.medicalsupplies.dto.CreateSupplyRequest;
import org.example.medicalsupplies.dto.DailyExportStatisticResponse;
import org.example.medicalsupplies.dto.TopExportResponse;
import org.example.medicalsupplies.dto.UpdateSupplyRequest;
import org.example.medicalsupplies.entity.Supply;
import org.example.medicalsupplies.entity.Transaction;
import org.example.medicalsupplies.enums.TransactionType;
import org.example.medicalsupplies.exception.BadRequestException;
import org.example.medicalsupplies.exception.NotFoundException;
import org.example.medicalsupplies.repository.SupplyRepository;
import org.example.medicalsupplies.repository.TransactionRepository;
import org.example.medicalsupplies.service.SupplyService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SupplyServiceImpl implements SupplyService {

    private final SupplyRepository supplyRepository;
    private final TransactionRepository transactionRepository;
    @Override
    public Supply createSupply(CreateSupplyRequest request) {

        // quantity luôn = 0
        Supply supply = Supply.builder()
                .name(request.getName())
                .specification(request.getSpecification())
                .provider(request.getProvider())
                .unit(request.getUnit())
                .quantity(0)
                .isDeleted(false)
                .build();

        Supply savedSupply = supplyRepository.save(supply);

        // logging INFO
        log.info(
                "Đã tạo mới vật tư: {} với ID: {}",
                savedSupply.getName(),
                savedSupply.getId()
        );

        return savedSupply;
    }
    @Override
    public Supply updateSupply(
            Long id,
            UpdateSupplyRequest request) {

        Supply supply = supplyRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Không tìm thấy vật tư với ID: " + id
                        ));

        supply.setName(request.getName());
        supply.setSpecification(request.getSpecification());
        supply.setProvider(request.getProvider());

        Supply updatedSupply =
                supplyRepository.save(supply);

        log.info(
                "Đã cập nhật vật tư ID {}",
                updatedSupply.getId()
        );

        return updatedSupply;
    }

    @Override
    public void deleteSupply(Long id) {

        Supply supply = supplyRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Không tìm thấy vật tư với ID: " + id
                        ));

        supply.setIsDeleted(true);

        supplyRepository.save(supply);

        log.info(
                "Đã xóa mềm vật tư ID {}",
                id
        );
    }
    @Override
    public List<Supply> getAllSupplies() {

        List<Supply> supplies =
                supplyRepository.findByIsDeletedFalse();

        log.debug(
                "Số lượng vật tư truy vấn được: {}",
                supplies.size()
        );

        return supplies;
    }
    @Override
    public List<Supply> searchSupplies(String name) {

        List<Supply> supplies =
                supplyRepository.searchByName(name);

        if (supplies.isEmpty()) {

            log.info(
                    "Không tìm thấy vật tư nào khớp với từ khóa: {}",
                    name
            );
        }

        return supplies;
    }
    @Override
    public Supply exportSupply(
            Long id,
            Integer amount
    ) {

        Supply supply = supplyRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Không tìm thấy vật tư với ID: " + id
                        ));

        if (supply.getQuantity() < amount) {

            log.error(
                    "Thất bại khi xuất kho ID {}: Yêu cầu {}, hiện có {}",
                    id,
                    amount,
                    supply.getQuantity()
            );

            throw new BadRequestException(
                    "Số lượng tồn kho không đủ để xuất"
            );
        }

        supply.setQuantity(
                supply.getQuantity() - amount
        );

        Supply updatedSupply =
                supplyRepository.save(supply);

        log.info(
                "Xuất kho thành công ID {}, số lượng -{}",
                id,
                amount
        );

        return updatedSupply;
    }
    @Override
    public Supply importSupply(
            Long id,
            Integer amount
    ) {

        Supply supply = supplyRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() ->
                        new NotFoundException(
                                "Không tìm thấy vật tư với ID: " + id
                        ));

        Integer oldQuantity = supply.getQuantity();

        supply.setQuantity(
                oldQuantity + amount
        );

        Supply updatedSupply =
                supplyRepository.save(supply);

        Transaction transaction =
                Transaction.builder()
                        .supply(updatedSupply)
                        .amount(amount)
                        .type(TransactionType.IMPORT)
                        .transactionTime(LocalDateTime.now())
                        .build();
        transactionRepository.save(transaction);

        /*
         * LOG PHỤC VỤ ĐỐI SOÁT KHO
         */
        log.info(
                "Nhập kho ID {}, số lượng +{}, tồn cũ {}",
                id,
                amount,
                oldQuantity
        );

        return updatedSupply;
    }
    @Override
    public List<DailyExportStatisticResponse>
    getDailyExportStatistics() {

        log.info("Bắt đầu thống kê xuất kho trong ngày");

        long start = System.currentTimeMillis();

        LocalDate today = LocalDate.now();

        List<DailyExportStatisticResponse> result =
                transactionRepository
                        .getDailyExportStatistics(
                                today.atStartOfDay(),
                                today.atTime(23,59,59)
                        );

        long end = System.currentTimeMillis();

        log.info(
                "Hoàn thành thống kê xuất kho trong ngày. Thời gian thực hiện: {} ms",
                (end - start)
        );

        return result;
    }
    @Override
    public TopExportResponse getTopExportSupply() {

        List<Object[]> result =
                transactionRepository.findTopExportSupply();

        if (result.isEmpty()) {

            throw new NotFoundException(
                    "Chưa có dữ liệu giao dịch để thống kê"
            );
        }

        Object[] top = result.get(0);

        return new TopExportResponse(
                (String) top[0],
                ((Number) top[1]).longValue()
        );
    }
}
