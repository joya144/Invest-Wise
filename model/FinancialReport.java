
package model;

import java.time.LocalDate;
import java.util.List;

public class FinancialReport {
    private String userId;
    private LocalDate generationDate;
    private double totalAssetsValue;
    private double zakatObligation;
    private List<Asset> assets;
    private List<FinancialGoal> goals;

    public FinancialReport(String userId, LocalDate generationDate,
                           double totalAssetsValue, double zakatObligation,
                           List<Asset> assets, List<FinancialGoal> goals) {
        this.userId = userId;
        this.generationDate = generationDate;
        this.totalAssetsValue = totalAssetsValue;
        this.zakatObligation = zakatObligation;
        this.assets = assets;
        this.goals = goals;
    }

    // Getters
    public String getUserId() { return userId; }
    public LocalDate getGenerationDate() { return generationDate; }
    public double getTotalAssetsValue() { return totalAssetsValue; }
    public double getZakatObligation() { return zakatObligation; }
    public List<Asset> getAssets() { return assets; }
    public List<FinancialGoal> getGoals() { return goals; }

    // Method to generate report content as String
    public String generateReportContent() {
        StringBuilder sb = new StringBuilder();
        sb.append("Financial Report - InvestWise\n");
        sb.append("Generated on: ").append(generationDate).append("\n\n");

        sb.append("=== Assets Summary ===\n");
        sb.append("Total Assets Value: ").append(String.format("%.2f", totalAssetsValue)).append(" EGP\n");
        sb.append("Zakat Obligation: ").append(String.format("%.2f", zakatObligation)).append(" EGP\n\n");

        sb.append("=== Assets Details ===\n");
        for (Asset asset : assets) {
            sb.append("- ").append(asset.getName()).append(" (").append(asset.getType()).append(")\n");
            sb.append("  Quantity: ").append(asset.getQuantity()).append("\n");
            sb.append("  Purchase Price: ").append(asset.getPurchasePrice()).append(" EGP\n");
            sb.append("  Purchase Date: ").append(asset.getPurchaseDate()).append("\n\n");
        }

        sb.append("=== Financial Goals ===\n");
        for (FinancialGoal goal : goals) {
            double progressPercent = (goal.getCurrentProgress() / goal.getTargetAmount()) * 100;
            sb.append("- ").append(goal.getName()).append(" (").append(goal.getType()).append(")\n");
            sb.append("  Target: ").append(goal.getTargetAmount()).append(" EGP\n");
            sb.append("  Progress: ").append(String.format("%.1f", progressPercent)).append("%\n");
            sb.append("  Deadline: ").append(goal.getDeadline()).append("\n\n");
        }

        return sb.toString();
    }
}
