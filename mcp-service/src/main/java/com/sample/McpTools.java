package com.sample;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
@Slf4j
public class McpTools {

    @Autowired
    private RestTemplate restTemplate;

    @Tool(
            name = "searchTransaction",
            description = "Search for a banking transaction using its transaction ID"
    )
    public String searchTransaction(
            @ToolParam(description = "Unique transaction ID")
            String transactionId) {

        // Later, integrate database or Elasticsearch query here.

        return "Transaction found. Transaction ID: " + transactionId;
    }

    @Tool(
            name = "getRefundStatus",
            description = "Get refund status for a banking transaction"
    )
    public String getRefundStatus(
            @ToolParam(description = "Unique transaction ID")
            String transactionId) {

        return "Refund status for " + transactionId
                + " is Refund Initiated";
    }

    @Tool(
            name = "searchEmployees",
            description = "Search employee records.\n" +
                    "\n" +
                    "        IMPORTANT PARAMETER MAPPING:\n" +
                    "        1. employeeId: Only a numeric employee ID such as 3 or 10.\n" +
                    "        2. name: Employee person's name such as Praveen or Rahul.\n" +
                    "        3. department: Department name such as IT, HR or Finance.\n" +
                    "\n" +
                    "        Examples:\n" +
                    "        User: Find employee Praveen\n" +
                    "        Parameters: employeeId=null, name=Praveen, department=null\n" +
                    "\n" +
                    "        User: Find employee with ID 3\n" +
                    "        Parameters: employeeId=3, name=null, department=null\n" +
                    "\n" +
                    "        User: Find employees in IT\n" +
                    "        Parameters: employeeId=null, name=null, department=IT"
    )
    public String getEmpDetails(
            @ToolParam(description = "Numeric employee ID only. Never put employee names here.")
            String employeeId,

            @ToolParam(description = "Employee person's name only. Example: Praveen, Rahul.")
            String name,

            @ToolParam(description = "Employee department only. Example: IT, HR.")
            String department) {
        log.info("get the emp details");
        try {
            String baseUrl = "http://localhost:9090/api/employees/search";

            UriComponentsBuilder builder =
                    UriComponentsBuilder.fromHttpUrl(baseUrl);

            if (employeeId != null && !employeeId.isBlank()) {
                builder.queryParam("id", employeeId);
            }

            if (name != null && !name.isBlank()) {
                builder.queryParam("name", name);
            }

            if (department != null && !department.isBlank()) {
                builder.queryParam("department", department);
            }

            String url = builder.toUriString();

            log.info("Employee search URL: {}", url);

            return restTemplate.getForObject(url, String.class);

        } catch (Exception e) {
            log.error("Employee search failed", e);
            return "Employee search failed: " + e.getMessage();
        }
//        String url =
//                "http://localhost:9090/api/employees/"
//                        + empId;
//        ResponseEntity<String> response =
//                restTemplate.exchange(
//                        url,
//                        HttpMethod.GET,
//                        HttpEntity.EMPTY,
//                        String.class
//                );
//        return response.getBody();
    }

    @Tool(
            name = "getAllEmpDetails",
            description = "Get All employee details"
    )
    public String getAllEmpDetails() {
        log.info("get all the emp details");
        String url =
                "http://localhost:9090/api/employees";
        ResponseEntity<String> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        HttpEntity.EMPTY,
                        String.class
                );
        return response.getBody();
    }
}
