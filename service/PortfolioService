package service;

import model.Asset;
import model.Portfolio;
import repository.AssetRepository;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PortfolioService {
    private final AssetRepository assetRepository;
    private final Map<String, Portfolio> userPortfolios; // In-memory cache of user portfolios

    public PortfolioService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
        this.userPortfolios = new HashMap<>();
    }


    public boolean addAsset(String userId, String name, String type,
                            double quantity, LocalDate purchaseDate, double purchasePrice) {
        // Validate inputs
        if (userId == null || userId.isEmpty() ||
                name == null || name.isEmpty() ||
                type == null || quantity <= 0 || purchasePrice <= 0) {
            return false;
        }

        // Create and save the asset
        Asset asset = new Asset(userId, name, type, quantity, purchaseDate, purchasePrice);
        boolean saved = assetRepository.save(asset);

        if (saved) {
            // Add to portfolio (create if doesn't exist)
            getOrCreatePortfolio(userId).addAsset(asset);
            return true;
        }
        return false;
    }


    public boolean updateAsset(String assetId, String name, String type,
                               double quantity, LocalDate purchaseDate, double purchasePrice) {
        Asset asset = assetRepository.findById(assetId);
        if (asset == null) return false;

        // Apply updates (only change fields that were provided)
        if (name != null) asset.setName(name);
        if (type != null) asset.setType(type);
        if (quantity > 0) asset.setQuantity(quantity);
        if (purchaseDate != null) asset.setPurchaseDate(purchaseDate);
        if (purchasePrice > 0) asset.setPurchasePrice(purchasePrice);

        boolean updated = assetRepository.update(asset);

        if (updated) {
            // Update in portfolio
            Portfolio portfolio = userPortfolios.get(asset.getUserId());
            if (portfolio != null) {
                portfolio.updateAsset(asset);
            }
            return true;
        }
        return false;
    }


    public boolean removeAsset(String assetId) {
        Asset asset = assetRepository.findById(assetId);
        if (asset == null) return false;

        boolean deleted = assetRepository.delete(assetId);

        if (deleted) {
            // Remove from portfolio
            Portfolio portfolio = userPortfolios.get(asset.getUserId());
            if (portfolio != null) {
                portfolio.removeAsset(assetId);
            }
            return true;
        }
        return false;
    }


    public Portfolio getPortfolio(String userId) {
        return getOrCreatePortfolio(userId);
    }


    public List<Asset> getUserAssets(String userId) {
        return getOrCreatePortfolio(userId).getAssets();
    }


    public double getPortfolioValue(String userId) {
        return getOrCreatePortfolio(userId).getTotalValue();
    }


    public String getAssetDistribution(String userId) {
        return getOrCreatePortfolio(userId).getAssetDistribution();
    }

    public double calculateZakat(String userId) {
        return getOrCreatePortfolio(userId).calculateZakat();
    }

    // Helper method to get or create portfolio
    private Portfolio getOrCreatePortfolio(String userId) {
        Portfolio portfolio = userPortfolios.get(userId);

        if (portfolio == null) {
            // Create new portfolio and load assets
            portfolio = new Portfolio(userId);
            List<Asset> assets = assetRepository.findByUserId(userId);
            assets.forEach(portfolio::addAsset);
            userPortfolios.put(userId, portfolio);
        }

        return portfolio;
    }
}
