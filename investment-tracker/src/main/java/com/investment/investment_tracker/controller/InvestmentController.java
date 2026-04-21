package com.investment.investment_tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.investment.investment_tracker.model.Investment;
import com.investment.investment_tracker.repository.InvestmentRepository;

@Controller
public class InvestmentController {

    @Autowired
    private InvestmentRepository investmentRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Investment> investments = investmentRepository.findAll();

        double totalInvested = investments.stream()
                .mapToDouble(i -> i.getBuyPrice() * i.getQuantity()).sum();
        double totalValue = investments.stream()
                .mapToDouble(i -> i.getCurrentPrice() * i.getQuantity()).sum();
        double totalPL = totalValue - totalInvested;

        model.addAttribute("investments", investments);
        model.addAttribute("totalInvested", (long) totalInvested);
        model.addAttribute("totalValue", (long) totalValue);
        model.addAttribute("totalPL", (long) totalPL);

        return "dashboard";
    }

    @PostMapping("/add-investment")
    public String addInvestment(@RequestParam String stockName,
                                @RequestParam int quantity,
                                @RequestParam double buyPrice,
                                @RequestParam double currentPrice) {
        Investment inv = new Investment();
        inv.setStockName(stockName);
        inv.setQuantity(quantity);
        inv.setBuyPrice(buyPrice);
        inv.setCurrentPrice(currentPrice);
        investmentRepository.save(inv);
        return "redirect:/dashboard";
    }

    @PostMapping("/delete-investment/{id}")
    public String deleteInvestment(@PathVariable Long id) {
        investmentRepository.deleteById(id);
        return "redirect:/dashboard";
    }
}