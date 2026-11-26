package co.istad.koemlay.employeerestfulapi.service;

import co.istad.koemlay.employeerestfulapi.dto.department.CreateDepartmentRequest;
import co.istad.koemlay.employeerestfulapi.dto.department.DepartmentResponse;
import co.istad.koemlay.employeerestfulapi.dto.department.DepartmentStatisticsResponse;

import java.util.List;

public interface DepartmentService {

    List<DepartmentResponse> getAllDepartment();

    DepartmentResponse createDepartment(
            CreateDepartmentRequest request
    );

    void updateStatusById(String id, Boolean isActive);

    DepartmentStatisticsResponse getDepartmentStatistics(String departmentId);
}