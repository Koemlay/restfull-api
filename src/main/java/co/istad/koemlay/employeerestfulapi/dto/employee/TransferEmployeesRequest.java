package co.istad.koemlay.employeerestfulapi.dto.employee;

import jakarta.validation.constraints.NotBlank;

public record TransferEmployeesRequest(
        @NotBlank(message = "Department ID is required")
        String departmentId
) {
}