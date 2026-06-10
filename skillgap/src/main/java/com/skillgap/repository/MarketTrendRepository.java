package com.skillgap.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.skillgap.entity.MarketTrend;

public interface MarketTrendRepository
        extends JpaRepository<MarketTrend, Long> {

}