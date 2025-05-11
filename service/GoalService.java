package service;

import model.FinancialGoal;
import repository.GoalRepository;

import java.time.LocalDate;
import java.util.List;

public class GoalService {
    private GoalRepository goalRepository;

    public GoalService(GoalRepository goalRepository) {
        this.goalRepository = goalRepository;
    }

    public boolean addGoal(String userId, String name, String type,
                           double targetAmount, LocalDate deadline) {
        // Validate inputs
        if (name == null || name.isEmpty() ||
                type == null || targetAmount <= 0 ||
                deadline == null || deadline.isBefore(LocalDate.now())) {
            return false;
        }

        FinancialGoal goal = new FinancialGoal(userId, name, type, targetAmount, deadline);
        return goalRepository.save(goal);
    }

    public List<FinancialGoal> getUserGoals(String userId) {
        return goalRepository.findByUserId(userId);
    }

    public boolean updateGoalProgress(String goalId, double progress) {
        FinancialGoal goal = goalRepository.findById(goalId);
        if (goal == null) return false;

        goal.setCurrentProgress(progress);
        return goalRepository.update(goal);
    }
}
