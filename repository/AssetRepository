package repository;

import model.Asset;
import java.util.ArrayList;
import java.util.List;

public class AssetRepository {
    private List<Asset> assets = new ArrayList<>();
    private int nextId = 1;

    public boolean save(Asset asset) {
        try {
            asset.setId("A" + nextId++);
            assets.add(asset);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean update(Asset asset) {
        for (int i = 0; i < assets.size(); i++) {
            if (assets.get(i).getId().equals(asset.getId())) {
                assets.set(i, asset);
                return true;
            }
        }
        return false;
    }

    public boolean delete(String assetId) {
        return assets.removeIf(asset -> asset.getId().equals(assetId));
    }

    public Asset findById(String assetId) {
        for (Asset asset : assets) {
            if (asset.getId().equals(assetId)) {
                return asset;
            }
        }
        return null;
    }

    public List<Asset> findByUserId(String userId) {
        List<Asset> userAssets = new ArrayList<>();
        for (Asset asset : assets) {
            if (asset.getUserId().equals(userId)) {
                userAssets.add(asset);
            }
        }
        return userAssets;
    }
}
