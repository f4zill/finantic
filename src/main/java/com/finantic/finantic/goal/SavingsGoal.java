package com.finantic.finantic.goal;

import jakarta.persistence.*;

@Entity
@Table(name = "savings_goals")
public class SavingsGoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer targetAmount;

    private Integer savedAmount = 0;

    public SavingsGoal() {
    }

    public SavingsGoal(String name, Integer targetAmount) {
        this.name = name;
        this.targetAmount = targetAmount;
        this.savedAmount = 0;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getTargetAmount() {
        return targetAmount;
    }

    public void setTargetAmount(Integer targetAmount) {
        this.targetAmount = targetAmount;
    }

    public Integer getSavedAmount() {
        return savedAmount;
    }

    public void setSavedAmount(Integer savedAmount) {
        this.savedAmount = savedAmount;
    }

    @Transient
    public int getProgress() {
        if (targetAmount == null || targetAmount <= 0) {
            return 0;
        }

        return Math.min(
                100,
                (int) (((double) savedAmount / targetAmount) * 100)
        );
    }
}