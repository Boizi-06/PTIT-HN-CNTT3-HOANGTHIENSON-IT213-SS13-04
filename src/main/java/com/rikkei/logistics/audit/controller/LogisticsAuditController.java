package com.rikkei.logistics.audit.controller;

import com.rikkei.logistics.audit.dto.AuditApiRequest;
import com.rikkei.logistics.audit.dto.AuditApiResponse;
import com.rikkei.logistics.audit.service.LogisticsAuditOrchestratorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller điều phối chu trình AI Agent phân tích & đối soát bưu cục (Logistics Audit).
 * Cung cấp API cho Trưởng bưu cục / Giám đốc vận hành kích hoạt kiểm toán tự động.
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/logistics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LogisticsAuditController {

    private final LogisticsAuditOrchestratorService auditOrchestratorService;

    /**
     * REST Endpoint tiếp nhận yêu cầu kiểm toán tự động cho một mã bưu cục cụ thể.
     *
     * @param request DTO chứa postOfficeCode (ví dụ: {"postOfficeCode": "HN-01"})
     * @return ResponseEntity chứa AuditApiResponse với chi tiết báo cáo và tóm tắt AI
     */
    @PostMapping(
            value = "/audit-post-office",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<AuditApiResponse> auditPostOffice(@Valid @RequestBody AuditApiRequest request) {
        log.info("[REST API] Tiếp nhận yêu cầu kiểm toán tự động cho bưu cục: [{}]", request.postOfficeCode());

        try {
            AuditApiResponse response = auditOrchestratorService.executeAudit(request);

            if ("FAILED".equalsIgnoreCase(response.archiveStatus())) {
                log.warn("[REST API] Quy trình kiểm toán bưu cục [{}] kết thúc với cảnh báo: {}",
                        request.postOfficeCode(), response.aiSummary());
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }

            log.info("[REST API] ✅ Xử lý kiểm toán bưu cục [{}] thành công trong {} ms",
                    request.postOfficeCode(), response.executionTimeMs());
            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            log.error("[REST API] ❌ Lỗi không xác định khi kiểm toán bưu cục [{}]: {}",
                    request.postOfficeCode(), ex.getMessage(), ex);
            AuditApiResponse errorResponse = new AuditApiResponse(
                    request.postOfficeCode(),
                    0,
                    null,
                    "ERROR",
                    0,
                    "Lỗi hệ thống: " + ex.getMessage()
            );
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
