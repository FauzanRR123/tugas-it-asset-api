package id.co.bni.it_asset_api.exception;

public class AssetNotFoundException extends RuntimeException {
    public AssetNotFoundException(Long id) {
        super("Asset dengan id " + id + " tidak ditemukan");
    }
}