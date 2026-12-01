package com.staples.bms.repository;

import com.staples.bms.dto.CategorySalesDto;
import com.staples.bms.dto.MonthlySalesDto;
import com.staples.bms.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    // total sales amount in a date range (null if no rows)
    @Query("select sum(s.amount) from Sale s where s.saleDate between :from and :to")
    BigDecimal totalAmount(@Param("from") LocalDate from, @Param("to") LocalDate to);

    // number of orders in a date range
    @Query("select count(s) from Sale s where s.saleDate between :from and :to")
    long countOrders(@Param("from") LocalDate from, @Param("to") LocalDate to);

    // dashboard bar chart: sales per month
    @Query("select new com.staples.bms.dto.MonthlySalesDto(year(s.saleDate), month(s.saleDate), sum(s.amount)) "
            + "from Sale s where s.saleDate between :from and :to "
            + "group by year(s.saleDate), month(s.saleDate) "
            + "order by year(s.saleDate), month(s.saleDate)")
    List<MonthlySalesDto> salesByMonth(@Param("from") LocalDate from, @Param("to") LocalDate to);

    // dashboard donut chart: sales per product category
    @Query("select new com.staples.bms.dto.CategorySalesDto(p.category, sum(s.amount)) "
            + "from Sale s join s.product p where s.saleDate between :from and :to "
            + "group by p.category order by sum(s.amount) desc")
    List<CategorySalesDto> salesByCategory(@Param("from") LocalDate from, @Param("to") LocalDate to);
}
