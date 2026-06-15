package com.airalo.api.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class OrderRequest {

    private final int quantity;
    private final String packageId;

    private final String type;
    private final String description;
    private final String brandSettingsName;
    private final String toEmail;
    private final String sharingOption;
}