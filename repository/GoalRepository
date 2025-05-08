package repository;

import model.FinancialGoal;
import java.util.ArrayList;
import java.util.List;

public class GoalRepository {
    private List<FinancialGoal> goals = new ArrayList<>();
    private int nextId = 1;

    public boolean save(FinancialGoal goal) {
        try {
            goal.setId("G" + nextId++);
            goals.add(goal);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean update(FinancialGoal goal) {
        for (int i = 0; i < goals.size(); i++) {
            if (goals.get(i).getId().equals(goal.getId())) {
                goals.set(i, goal);
                return true;
            }
        }
        return false;
    }

    public FinancialGoal findById(String goalId) {
        for (FinancialGoal goal : goals) {
            if (goal.getId().equals(goalId)) {
                return goal;
            }
        }
        return null;
    }

    public List<FinancialGoal> findByUserId(String userId) {
        List<FinancialGoal> userGoals = new ArrayList<>();
        for (FinancialGoal goal : goals) {
            if (goal.getUserId().equals(userId)) {
                userGoals.add(goal);
            }
        }
        return userGoals;
    }
}
