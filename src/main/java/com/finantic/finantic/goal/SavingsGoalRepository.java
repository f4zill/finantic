package com.finantic.finantic.goal;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SavingsGoalRepository
        extends JpaRepository<SavingsGoal, Long> {
}