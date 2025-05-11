package service;

import model.Asset;
import model.FinancialGoal;
import model.FinancialReport;
import repository.AssetRepository;
import repository.GoalRepository;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class ReportService {
    private AssetRepository assetRepository;
    private GoalRepository goalRepository;
    private ZakatService zakatService;

    public ReportService(AssetRepository assetRepository,
                         GoalRepository goalRepository,
                         ZakatService zakatService) {
        this.assetRepository = assetRepository;
        this.goalRepository = goalRepository;
        this.zakatService = zakatService;
    }

    public FinancialReport generateFinancialReport(String userId) {
        List<Asset> assets = assetRepository.findByUserId(userId);
        List<FinancialGoal> goals = goalRepository.findByUserId(userId);

        double totalValue = assets.stream()
                .mapToDouble(a -> a.getPurchasePrice() * a.getQuantity())
                .sum();

        double zakat = zakatService.calculateZakatForUser(userId);

        return new FinancialReport(
                userId, LocalDate.now(), totalValue, zakat, assets, goals);
    }

    public boolean exportReportToFile(FinancialReport report, String filePath) {
        try (FileWriter writer = new FileWriter(filePath + ".txt")) {
            writer.write(report.generateReportContent());
            return true;
        } catch (IOException e) {
            System.out.println("Error exporting report: " + e.getMessage());
            return false;
        }
    }
}
