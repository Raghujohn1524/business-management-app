package com.staples.bms.dto;

import java.math.BigDecimal;

public record SummaryDto(BigDecimal totalSales, BigDecimal totalPurchase, BigDecimal profit, long orders) {
}
