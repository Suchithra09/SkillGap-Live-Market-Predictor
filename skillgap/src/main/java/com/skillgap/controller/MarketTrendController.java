package com.skillgap.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.skillgap.service.MarketTrendService;

@Controller
public class MarketTrendController {

    @Autowired
    private MarketTrendService marketTrendService;

    @GetMapping("/market-demand")
    public String marketDemand(Model model) {

        model.addAttribute(
                "trends",
                marketTrendService.getAllTrends());

        return "market-demand";
    }
}