package com.finantic.finantic;

import com.finantic.finantic.entry.TransactionEntry;
import com.finantic.finantic.entry.TransactionRepository;
import com.finantic.finantic.goal.SavingsGoal;
import com.finantic.finantic.goal.SavingsGoalRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final TransactionRepository transactionRepository;
    private final SavingsGoalRepository goalRepository;


    // =========================================================
    // HOME
    // =========================================================

    @GetMapping({"/", "/home", "/login"})
    public String home(
            @RequestParam(defaultValue = "false") boolean sparkle,
            Model model
    ) {

        List<TransactionEntry> entries =
                transactionRepository.findAll();

        Collections.reverse(entries);

        // -------------------------
        // TOTALS
        // -------------------------

        int income = entries.stream()
                .filter(e -> "INCOME".equals(e.getKind()))
                .mapToInt(e -> e.getAmount() == null ? 0 : e.getAmount())
                .sum();

        int expenses = entries.stream()
                .filter(e -> "EXPENSE".equals(e.getKind()))
                .mapToInt(e -> e.getAmount() == null ? 0 : e.getAmount())
                .sum();

        int balance = income - expenses;


        // -------------------------
        // MOOD COUNTS
        // -------------------------

        Map<String, Integer> moods = new LinkedHashMap<>();

        moods.put("JOY", 0);
        moods.put("PEACE", 0);
        moods.put("NEUTRAL", 0);
        moods.put("REGRET", 0);

        for (TransactionEntry entry : entries) {

            if (entry.getMood() != null) {

                moods.computeIfPresent(
                        entry.getMood(),
                        (key, value) -> value + 1
                );
            }
        }


        // -------------------------
        // GOALS
        // -------------------------

        List<SavingsGoal> goals =
                goalRepository.findAll();

        goals.sort(
                Comparator.comparing(
                        SavingsGoal::getId,
                        Comparator.nullsLast(Comparator.naturalOrder())
                )
        );


        // -------------------------
        // MODEL
        // -------------------------

        model.addAttribute("entries", entries);

        model.addAttribute("income", income);
        model.addAttribute("expenses", expenses);
        model.addAttribute("balance", balance);

        model.addAttribute("moods", moods);

        model.addAttribute("goals", goals);

        model.addAttribute("sparkle", sparkle);

        return "home";
    }


    // =========================================================
    // ADD TRANSACTION
    // =========================================================

    @PostMapping("/add")
    public String add(
            @ModelAttribute TransactionEntry entry
    ) {

        transactionRepository.save(entry);

        return "redirect:/?sparkle=true";
    }


    // =========================================================
    // ADD SAVINGS GOAL
    // =========================================================

    @PostMapping("/goals/add")
    public String addGoal(
            @RequestParam String name,
            @RequestParam Integer targetAmount,
            @RequestParam(defaultValue = "0") Integer savedAmount
    ) {

        if (goalRepository.count() >= 3) {
            return "redirect:/";
        }

        SavingsGoal goal =
                new SavingsGoal(name, targetAmount);

        goal.setSavedAmount(savedAmount);

        goalRepository.save(goal);

        return "redirect:/";
    }


    // =========================================================
    // UPDATE SAVINGS GOAL
    // =========================================================

    @PostMapping("/goals/{id}/update")
    public String updateGoal(
            @PathVariable Long id,
            @RequestParam Integer savedAmount
    ) {

        Optional<SavingsGoal> optional =
                goalRepository.findById(id);

        optional.ifPresent(goal -> {

            goal.setSavedAmount(
                    Math.max(0, savedAmount)
            );

            goalRepository.save(goal);
        });

        return "redirect:/";
    }


    // =========================================================
    // DELETE GOAL
    // =========================================================

    @PostMapping("/goals/{id}/delete")
    public String deleteGoal(
            @PathVariable Long id
    ) {

        goalRepository.deleteById(id);

        return "redirect:/";
    }
}