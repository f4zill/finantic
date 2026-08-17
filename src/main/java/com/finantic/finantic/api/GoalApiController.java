package com.finantic.finantic.api;

import com.finantic.finantic.goal.SavingsGoal;
import com.finantic.finantic.goal.SavingsGoalRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
@RequiredArgsConstructor
public class GoalApiController {

    private final SavingsGoalRepository repository;


    @GetMapping
    public List<SavingsGoal> getAll() {

        return repository.findAll();
    }


    @GetMapping("/{id}")
    public SavingsGoal getOne(
            @PathVariable Long id
    ) {

        return repository.findById(id)
                .orElseThrow();
    }


    @PostMapping
    public SavingsGoal create(
            @RequestBody SavingsGoal goal
    ) {

        return repository.save(goal);
    }


    @PutMapping("/{id}")
    public SavingsGoal update(
            @PathVariable Long id,
            @RequestBody SavingsGoal updated
    ) {

        SavingsGoal goal =
                repository.findById(id)
                        .orElseThrow();

        goal.setName(updated.getName());
        goal.setTargetAmount(updated.getTargetAmount());
        goal.setSavedAmount(updated.getSavedAmount());

        return repository.save(goal);
    }


    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {

        repository.deleteById(id);
    }
}