
package model;

import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private String userId;
    private List<Asset> assets;
    private double totalValue;
    private double zakatableValue;

    public Portfolio(String userId) {
        this.userId = userId;
        this.assets = new ArrayList<>();
        this.totalValue = 0;
        this.zakatableValue = 0;
    }

    // Add new asset to portfolio
    public void addAsset(Asset asset) {
        assets.add(asset);
        updatePortfolioValues();
    }

    // Remove asset from portfolio
    public boolean removeAsset(String assetId) {
        boolean removed = assets.removeIf(asset -> asset.getId().equals(assetId));
        if (removed) {
            updatePortfolioValues();
        }
        return removed;
    }

    // Update existing asset
    public boolean updateAsset(Asset updatedAsset) {
        for (int i = 0; i < assets.size(); i++) {
            if (assets.get(i).getId().equals(updatedAsset.getId())) {
                assets.set(i, updatedAsset);
                updatePortfolioValues();
                return true;
            }
        }
        return false;
    }

    // Recalculate portfolio values
    private void updatePortfolioValues() {
        totalValue = 0;
        zakatableValue = 0;

        for (Asset asset : assets) {
            double assetValue = asset.getPurchasePrice() * asset.getQuantity();
            totalValue += assetValue;

            if (isZakatable(asset.getType())) {
                zakatableValue += assetValue;
            }
        }
    }

    // Check if asset type is zakatable
    private boolean isZakatable(String assetType) {
        return assetType.equalsIgnoreCase("Gold") ||
                assetType.equalsIgnoreCase("Cash") ||
                assetType.equalsIgnoreCase("Savings");
    }

    // Getters
    public String getUserId() {
        return userId;
    }

    public List<Asset> getAssets() {
        return new ArrayList<>(assets); // Return copy to maintain encapsulation
    }

    public double getTotalValue() {
        return totalValue;
    }

    public double getZakatableValue() {
        return zakatableValue;
    }

    // Calculate zakat based on zakatable assets
    public double calculateZakat() {
        return zakatableValue * 0.025; // 2.5%
    }

    // Get asset distribution by type
    public String getAssetDistribution() {
        StringBuilder distribution = new StringBuilder();
        for (Asset asset : assets) {
            double percentage = (asset.getPurchasePrice() * asset.getQuantity()) / totalValue * 100;
            distribution.append(String.format("%s: %.2f%%\n", asset.getType(), percentage));
        }
        return distribution.toString();
    }
}
