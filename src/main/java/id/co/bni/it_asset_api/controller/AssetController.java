package id.co.bni.it_asset_api.controller;

import id.co.bni.it_asset_api.dto.AssetRequest;
import id.co.bni.it_asset_api.dto.AssetSummaryResponse;
import id.co.bni.it_asset_api.model.Asset;
import id.co.bni.it_asset_api.service.AssetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @GetMapping
    public ResponseEntity<List<Asset>> getAll() {
        return ResponseEntity.ok(assetService.getAll());
    }

    @GetMapping("/summary")
    public ResponseEntity<AssetSummaryResponse> getSummary() {
        return ResponseEntity.ok(assetService.getSummary());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asset> getById(@PathVariable Long id) {
        return ResponseEntity.ok(assetService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Asset> create(@RequestBody AssetRequest request) {
        Asset created = assetService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Asset> update(@PathVariable Long id, @RequestBody AssetRequest request) {
        return ResponseEntity.ok(assetService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assetService.delete(id);
        return ResponseEntity.noContent().build();
    }
}