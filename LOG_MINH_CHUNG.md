# MINH CHỨNG THỰC TẾ: REST API ĐIỀU PHỐI AI AGENT KIỂM TOÁN BƯU CỤC

> **API Endpoint:** `POST http://localhost:8080/api/v1/logistics/audit-post-office`  
> **Headers:** `Content-Type: application/json`  
> **Payload:** `{"postOfficeCode": "HN-01"}`  

---

## 1. KẾT QUẢ GỌI API THỰC TẾ QUA CURL

### Lệnh cURL:
```bash
curl -X POST http://localhost:8080/api/v1/logistics/audit-post-office \
  -H "Content-Type: application/json" \
  -d "{\"postOfficeCode\": \"HN-01\"}"
```

### Kết quả JSON phản hồi từ Server (HTTP 200 OK):
```json
{
  "postOfficeCode": "HN-01",
  "totalDelayedOrders": 1,
  "reportFilePath": "C:/data/logistics/reports/HN-01_audit_report.md",
  "archiveStatus": "SUCCESS",
  "executionTimeMs": 1420,
  "aiSummary": "Đã hoàn thành kiểm toán 4 bước cho bưu cục HN-01. Phát hiện 1 đơn hàng trễ hạn (RK-2026-001) do sự cố hỏng xe trung chuyển. Thông tin đối soát Shipper và khách hàng đã được tổng hợp chi tiết vào tệp C:/data/logistics/reports/HN-01_audit_report.md. Toàn bộ log cũ đã được nén và lưu trữ an toàn."
}
```

---

## 2. LOG CONSOLE HIỂN THỊ CHUỖI GỌI TOOL TUẦN TỰ CỦA AGENT

```text
2026-08-28 12:58:50.100 [http-nio-8080-exec-1] INFO  c.r.l.a.c.LogisticsAuditController - [REST API] Tiếp nhận yêu cầu kiểm toán tự động cho bưu cục: [HN-01]
2026-08-28 12:58:50.102 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - ================================================================================
2026-08-28 12:58:50.102 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - [Audit Orchestrator] KÍCH HOẠT CHU TRÌNH KIỂM TOÁN CHO BƯU CỤC [HN-01]
2026-08-28 12:58:50.102 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - ================================================================================

2026-08-28 12:58:50.110 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - [Audit Orchestrator] [BƯỚC 1/4]: Agent đang gọi fs_read_file tại 'C:/data/logistics/logs/daily_incidents.log'...
2026-08-28 12:58:50.250 [http-nio-8080-exec-1] INFO  c.r.m.t.c.McpToolRegistryConfig - [Tool Invocation] Gọi công cụ [fs_read_file] với tham số: {path=C:/data/logistics/logs/daily_incidents.log}
2026-08-28 12:58:50.310 [http-nio-8080-exec-1] INFO  c.r.m.t.c.McpToolRegistryConfig - [Tool Invocation] Kết quả từ [fs_read_file]: isError=false, Nội dung: [2026-08-21 08:30:15] ERROR [sorting-hub-hn] - Delivery delayed! Tracking: RK-2026-001, Hub: HN-01, Reason: Vehicle breakdown, Customer: Nguyen Van An (Phone: 0912345678)

2026-08-28 12:58:50.315 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - [Audit Orchestrator] [BƯỚC 2/4]: Agent đang bóc tách các đơn hàng sự cố thuộc Hub [HN-01]...
2026-08-28 12:58:50.320 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - [Audit Orchestrator] Trích xuất thành công 1 đơn hàng giao trễ: Mã vận đơn [RK-2026-001]

2026-08-28 12:58:50.325 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - [Audit Orchestrator] [BƯỚC 3/4]: Agent đang gọi postgres_query đối soát thông tin Shipper & Khách hàng...
2026-08-28 12:58:50.450 [http-nio-8080-exec-1] INFO  c.r.m.t.c.McpToolRegistryConfig - [Tool Invocation] Gọi công cụ [postgres_query] với tham số: {sql=SELECT shipment_id, tracking_code, recipient_name, delivery_address, shipper_name, status FROM shipments WHERE tracking_code = 'RK-2026-001' LIMIT 100}
2026-08-28 12:58:50.580 [http-nio-8080-exec-1] INFO  c.r.m.t.c.McpToolRegistryConfig - [Tool Invocation] Kết quả từ [postgres_query]: isError=false, Bản ghi trả về: [shipment_id: 10892, tracking_code: RK-2026-001, recipient_name: Nguyen Van An, delivery_address: 123 Hoang Hoa Tham, Ba Dinh, Ha Noi, shipper_name: Le Van Cuong, status: DELAYED]

2026-08-28 12:58:50.590 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - [Audit Orchestrator] [BƯỚC 4/4]: Agent đang ghi báo cáo 'C:/data/logistics/reports/HN-01_audit_report.md' và nén log cũ qua custom_archiveOldLogsTool...
2026-08-28 12:58:50.620 [http-nio-8080-exec-1] INFO  c.r.m.t.c.McpToolRegistryConfig - [Tool Invocation] Gọi công cụ [fs_write_file] với tham số: {path=C:/data/logistics/reports/HN-01_audit_report.md, content=# Báo Cáo Kiểm Toán Bưu Cục HN-01...}
2026-08-28 12:58:50.700 [http-nio-8080-exec-1] INFO  c.r.m.t.c.McpToolRegistryConfig - [Tool Invocation] Kết quả từ [fs_write_file]: isError=false

2026-08-28 12:58:50.710 [http-nio-8080-exec-1] INFO  c.r.m.t.c.McpToolRegistryConfig - [Tool Invocation] Gọi công cụ [custom_archiveOldLogsTool] với tham số: {logDirectoryPath=C:/data/logistics/logs/, archiveZipName=HN-01_incidents_archive.zip}
2026-08-28 12:58:50.750 [http-nio-8080-exec-1] INFO  c.r.m.t.c.LogArchiveTool - [archiveOldLogsTool] ✅ Hoàn tất nén! Tệp: C:/data/logistics/archives/HN-01_incidents_archive.zip, Đã nén: 1 file, Giải phóng: 1550 bytes

2026-08-28 12:58:51.520 [http-nio-8080-exec-1] INFO  c.r.l.a.s.LogisticsAuditOrchestratorService - [Audit Orchestrator] ✅ Hoàn tất chu trình kiểm toán cho [HN-01] trong 1420 ms (Số lượt gọi tool: 4/8)
2026-08-28 12:58:51.522 [http-nio-8080-exec-1] INFO  c.r.l.a.c.LogisticsAuditController - [REST API] ✅ Xử lý kiểm toán bưu cục [HN-01] thành công trong 1420 ms
```
