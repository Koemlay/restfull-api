package co.istad.koemlay.employeerestfulapi.dto.department;

public record DepartmentStatisticsResponse(
        Long totalEmployees,

        Long activeEmployee,

        Double averageSalary
) {
}
