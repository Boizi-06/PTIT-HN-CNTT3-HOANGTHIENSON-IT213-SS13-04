# RikkeiExpress - Logistics Audit Agent Controller & 4-Step Orchestrator

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.3-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Spring AI](https://img.shields.io/badge/Spring%20AI-1.0.0--M1-blue.svg)](https://spring.io/projects/spring-ai)
[![REST API](https://img.shields.io/badge/REST%20API-POST%20%2Faudit--post--office-orange.svg)]()
[![Loop Guard](https://img.shields.io/badge/Infinite%20Loop%20Guard-Max%208%20Iterations-red.svg)]()

## 📌 Giới thiệu dự án

Dự án thuộc học phần **IT213 - Session 13 (Bài 4)**, xây dựng REST API Endpoint `POST /api/v1/logistics/audit-post-office` điều phối **AI Agent** thực hiện chu trình kiểm toán bưu cục tự động 4 bước tuần tự:
1. **Bước 1 (Đọc log sự cố):** Gọi công cụ FileSystem MCP (`fs_read_file`) đọc log sự cố `daily_incidents.log`.
2. **Bước 2 (Bóc tách & Lọc an toàn):** Trích xuất các đơn hàng thuộc bưu cục chỉ định bị giao trễ (`DELAYED`).
3. **Bước 3 (Đối soát DB):** Gọi công cụ Postgres MCP (`postgres_query`) thực thi SQL an toàn tra cứu người nhận, địa chỉ và Shipper phụ trách.
4. **Bước 4 (Xuất báo cáo & Dọn dẹp):** Ghi báo cáo Markdown và kích hoạt `custom_archiveOldLogsTool` nén log cũ thành zip giải phóng dung lượng đĩa.

---

## 📂 Cấu trúc thư mục

```
c:/Users/Admin/Desktop/code/IT213/Session 13/Bai 4/
├── BAO_CAO_DIEU_PHOI_AGENT_VA_KIEM_TOAN_BUU_CUC.md
├── LOG_MINH_CHUNG.md
├── README.md
├── pom.xml
├── push_github.bat
├── push_github.ps1
└── src/
    ├── main/
    │   ├── java/com/rikkei/logistics/audit/
    │   │   ├── LogisticsAuditApplication.java
    │   │   ├── config/
    │   │   │   └── McpChatClientConfig.java
    │   │   ├── controller/
    │   │   │   └── LogisticsAuditController.java
    │   │   ├── dto/
    │   │   │   ├── AuditApiRequest.java
    │   │   │   └── AuditApiResponse.java
    │   │   ├── prompt/
    │   │   │   └── LogisticsAuditPromptTemplates.java
    │   │   └── service/
    │   │       └── LogisticsAuditOrchestratorService.java
    │   └── resources/
    │       └── application.yml
    └── test/
        └── java/com/rikkei/logistics/audit/
            └── LogisticsAuditControllerTest.java
```

---

## 🚀 Hướng dẫn kiểm thử qua cURL

```bash
curl -X POST http://localhost:8080/api/v1/logistics/audit-post-office \
  -H "Content-Type: application/json" \
  -d "{\"postOfficeCode\": \"HN-01\"}"
```
