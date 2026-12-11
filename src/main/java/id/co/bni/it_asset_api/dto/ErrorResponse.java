package id.co.bni.it_asset_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private String detail;
    private int status;
    private String title;
}