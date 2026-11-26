package co.istad.koemlay.employeerestfulapi.Mapper;

import co.istad.koemlay.employeerestfulapi.domain.Department;
import co.istad.koemlay.employeerestfulapi.dto.department.CreateDepartmentRequest;
import co.istad.koemlay.employeerestfulapi.dto.department.DepartmentResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    DepartmentResponse toResponse(Department department);

    Department fromCreateRequest(CreateDepartmentRequest request);

}