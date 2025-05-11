package service;

import model.Asset;
import model.ZakatCalculator;
import repository.AssetRepository;

import java.util.List;

public class ZakatService {
    private AssetRepository assetRepository;

    public ZakatService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public double calculateZakatForUser(String userId) {
        List<Asset> assets = assetRepository.findByUserId(userId);
        return ZakatCalculator.calculateZakat(assets);
    }
}
