package id.co.bni.it_asset_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AssetSummaryResponse {
    private long up;
    private long down;
    private long total;
}