package model;

import java.time.LocalDate;

public class FinancialGoal {
    private String id;
    private String userId;
    private String name;
    private String type; // Retirement, Wealth Accumulation
    private double targetAmount;
    private LocalDate deadline;
    private double currentProgress;

    public FinancialGoal(String userId, String name, String type,
                         double targetAmount, LocalDate deadline) {
        this.userId = userId;
        this.name = name;
        this.type = type;
        this.targetAmount = targetAmount;
        this.deadline = deadline;
        this.currentProgress = 0;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public double getTargetAmount() { return targetAmount; }
    public void setTargetAmount(double targetAmount) { this.targetAmount = targetAmount; }
    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public double getCurrentProgress() { return currentProgress; }
    public void setCurrentProgress(double currentProgress) { this.currentProgress = currentProgress; }
}
