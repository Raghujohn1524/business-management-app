package com.staples.bms.dto;

import java.math.BigDecimal;

public record CategorySalesDto(String category, BigDecimal total) {
}
