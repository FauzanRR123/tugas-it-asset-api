package id.co.bni.it_asset_api.service;

import id.co.bni.it_asset_api.dto.AssetRequest;
import id.co.bni.it_asset_api.dto.AssetSummaryResponse;
import id.co.bni.it_asset_api.exception.AssetNotFoundException;
import id.co.bni.it_asset_api.exception.BadRequestException;
import id.co.bni.it_asset_api.model.Asset;
import id.co.bni.it_asset_api.repository.AssetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    public List<Asset> getAll() {
        return assetRepository.findAll();
    }

    public Asset getById(Long id) {
        return assetRepository.findById(id)
                .orElseThrow(() -> new AssetNotFoundException(id));
    }

    public AssetSummaryResponse getSummary() {
        return assetRepository.getSummary();
    }

    public Asset create(AssetRequest request) {
        validateRequest(request);
        return assetRepository.save(request.getName().trim(), request.getStatus().trim());
    }

    public Asset update(Long id, AssetRequest request) {
        validateRequest(request);
        int updated = assetRepository.update(id, request.getName().trim(), request.getStatus().trim());
        if (updated == 0) {
            throw new AssetNotFoundException(id);
        }
        return new Asset(id, request.getName().trim(), request.getStatus().trim());
    }

    public void delete(Long id) {
        int deleted = assetRepository.deleteById(id);
        if (deleted == 0) {
            throw new AssetNotFoundException(id);
        }
    }

    private void validateRequest(AssetRequest request) {
        if (request == null || request.getName() == null || request.getName().trim().isEmpty()) {
            throw new BadRequestException("name: name wajib diisi");
        }
        if (request.getName().trim().length() > 100) {
            throw new BadRequestException("name: maksimal 100 karakter");
        }
        String status = request.getStatus();
        if (status == null || (!status.equals("UP") && !status.equals("DOWN"))) {
            throw new BadRequestException("status: status harus UP atau DOWN");
        }
    }
}