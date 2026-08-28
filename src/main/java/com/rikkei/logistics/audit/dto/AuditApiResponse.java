package com.rikkei.logistics.audit.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * DTO phản hồi kết quả sau chu trình kiểm toán 4 bước của AI Agent.
 */
public record AuditApiResponse(
        @JsonProperty("postOfficeCode")
        String postOfficeCode,

        @JsonProperty("totalDelayedOrders")
        int totalDelayedOrders,

        @JsonProperty("reportFilePath")
        String reportFilePath,

        @JsonProperty("archiveStatus")
        String archiveStatus,

        @JsonProperty("executionTimeMs")
        long executionTimeMs,

        @JsonProperty("aiSummary")
        String aiSummary
) {}
