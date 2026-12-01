package com.staples.bms.dto;

import java.math.BigDecimal;

public record MonthlySalesDto(Integer year, Integer month, BigDecimal total) {
}
