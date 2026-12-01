package com.staples.bms.service;

import com.staples.bms.dto.CategorySalesDto;
import com.staples.bms.dto.MonthlySalesDto;
import com.staples.bms.dto.SummaryDto;
import com.staples.bms.repository.PurchaseRepository;
import com.staples.bms.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReportService {

    private static final LocalDate MIN_DATE = LocalDate.of(2000, 1, 1);
    private static final LocalDate MAX_DATE = LocalDate.of(2100, 12, 31);

    private final SaleRepository saleRepository;
    private final PurchaseRepository purchaseRepository;

    public ReportService(SaleRepository saleRepository, PurchaseRepository purchaseRepository) {
        this.saleRepository = saleRepository;
        this.purchaseRepository = purchaseRepository;
    }

    public SummaryDto summary(LocalDate from, LocalDate to) {
        LocalDate f = from != null ? from : MIN_DATE;
        LocalDate t = to != null ? to : MAX_DATE;

        BigDecimal sales = orZero(saleRepository.totalAmount(f, t));
        BigDecimal purchase = orZero(purchaseRepository.totalCost(f, t));
        long orders = saleRepository.countOrders(f, t);

        return new SummaryDto(sales, purchase, sales.subtract(purchase), orders);
    }

    public List<MonthlySalesDto> salesByMonth(LocalDate from, LocalDate to) {
        return saleRepository.salesByMonth(from != null ? from : MIN_DATE, to != null ? to : MAX_DATE);
    }

    public List<CategorySalesDto> salesByCategory(LocalDate from, LocalDate to) {
        return saleRepository.salesByCategory(from != null ? from : MIN_DATE, to != null ? to : MAX_DATE);
    }

    private BigDecimal orZero(BigDecimal value) {
        return value != null ? value : BigDecimal.ZERO;
    }
}
