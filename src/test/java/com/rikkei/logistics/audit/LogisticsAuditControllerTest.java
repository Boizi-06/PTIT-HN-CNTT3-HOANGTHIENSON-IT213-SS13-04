package com.rikkei.logistics.audit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rikkei.logistics.audit.controller.LogisticsAuditController;
import com.rikkei.logistics.audit.dto.AuditApiRequest;
import com.rikkei.logistics.audit.dto.AuditApiResponse;
import com.rikkei.logistics.audit.service.LogisticsAuditOrchestratorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LogisticsAuditController.class)
@DisplayName("Unit Tests: REST Controller Điều Phối AI Agent Kiểm Toán Bưu Cục (Session 13 - Bài 4)")
class LogisticsAuditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private LogisticsAuditOrchestratorService orchestratorService;

    @Test
    @DisplayName("Kiểm tra gọi POST /api/v1/logistics/audit-post-office với mã HN-01 thành công")
    void testAuditPostOffice_Success() throws Exception {
        AuditApiRequest request = new AuditApiRequest("HN-01");
        AuditApiResponse mockResponse = new AuditApiResponse(
                "HN-01",
                1,
                "C:/data/logistics/reports/HN-01_audit_report.md",
                "SUCCESS",
                350,
                "Đã hoàn thành kiểm toán 4 bước cho bưu cục HN-01."
        );

        Mockito.when(orchestratorService.executeAudit(any(AuditApiRequest.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(post("/api/v1/logistics/audit-post-office")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.postOfficeCode").value("HN-01"))
                .andExpect(jsonPath("$.totalDelayedOrders").value(1))
                .andExpect(jsonPath("$.reportFilePath").value("C:/data/logistics/reports/HN-01_audit_report.md"))
                .andExpect(jsonPath("$.archiveStatus").value("SUCCESS"));
    }

    @Test
    @DisplayName("Kiểm tra khi truyền mã bưu cục sai định dạng -> Trả về 400 Bad Request")
    void testAuditPostOffice_InvalidCode_ReturnsBadRequest() throws Exception {
        String invalidJson = "{\"postOfficeCode\": \"INVALID_CODE_123\"}";

        mockMvc.perform(post("/api/v1/logistics/audit-post-office")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Kiểm tra khi truyền body rỗng -> Trả về 400 Bad Request")
    void testAuditPostOffice_EmptyBody_ReturnsBadRequest() throws Exception {
        mockMvc.perform(post("/api/v1/logistics/audit-post-office")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }
}
