package com.finantic.finantic.api;

import com.finantic.finantic.entry.TransactionEntry;
import com.finantic.finantic.entry.TransactionRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DashboardApiController {

    private final TransactionRepository transactionRepository;

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        List<TransactionEntry> entries =
                transactionRepository.findAll();

        int income = entries.stream()
                .filter(e -> "INCOME".equals(e.getKind()))
                .mapToInt(e ->
                        e.getAmount() == null
                                ? 0
                                : e.getAmount()
                )
                .sum();

        int expenses = entries.stream()
                .filter(e -> "EXPENSE".equals(e.getKind()))
                .mapToInt(e ->
                        e.getAmount() == null
                                ? 0
                                : e.getAmount()
                )
                .sum();

        int balance = income - expenses;

        Map<String, Object> response = new HashMap<>();

        response.put("income", income);
        response.put("expenses", expenses);
        response.put("balance", balance);

        return response;
    }
}