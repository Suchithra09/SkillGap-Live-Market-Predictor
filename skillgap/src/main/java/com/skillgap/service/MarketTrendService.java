package com.skillgap.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skillgap.entity.MarketTrend;
import com.skillgap.repository.MarketTrendRepository;

@Service
public class MarketTrendService {

    @Autowired
    private MarketTrendRepository repository;

    public List<MarketTrend> getAllTrends() {

        return repository.findAll();

    }
}