package com.rikkei.logistics.audit.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * DTO yêu cầu kiểm toán bưu cục gửi tới REST API endpoint.
 */
public record AuditApiRequest(
        @JsonProperty("postOfficeCode")
        @NotBlank(message = "Mã bưu cục (postOfficeCode) không được để trống!")
        @Pattern(regexp = "^[A-Z]{2}-\\d{2}$", message = "Mã bưu cục phải đúng định dạng chuẩn (ví dụ: HN-01, SG-02, DN-03)")
        String postOfficeCode
) {}
