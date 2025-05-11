
package model;

import java.util.List;

public class ZakatCalculator {
    private static final double ZAKAT_PERCENTAGE = 0.025; // 2.5%

    public static double calculateZakat(List<Asset> assets) {
        double totalValue = 0;

        for (Asset asset : assets) {
            // Only calculate zakat on assets that are zakatable
            if (isZakatable(asset.getType())) {
                totalValue += asset.getPurchasePrice() * asset.getQuantity();
            }
        }

        return totalValue * ZAKAT_PERCENTAGE;
    }

    private static boolean isZakatable(String assetType) {
        // Zakat is applicable on gold, cash equivalents, and some other assets
        // Stocks and real estate may have different rules
        return assetType.equals("Gold") || assetType.equals("Cash") || assetType.equals("Stocks");
    }
}
