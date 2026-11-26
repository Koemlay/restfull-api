package co.istad.koemlay.employeerestfulapi.Mapper;

import co.istad.koemlay.employeerestfulapi.domain.Employee;
import co.istad.koemlay.employeerestfulapi.dto.employee.CreateEmployeeRequest;
import co.istad.koemlay.employeerestfulapi.dto.employee.EmployeeResponse;
import co.istad.koemlay.employeerestfulapi.dto.employee.UpdateEmployeeRequest;
import org.mapstruct.*;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EmployeeMapper {

    // Map from Domain to DTO
    EmployeeResponse toResponse(Employee employee);

    // Map from DTO to Domain
    Employee fromCreateEmployeeRequest(CreateEmployeeRequest createEmployeeRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(@MappingTarget Employee employee,
                      UpdateEmployeeRequest request);

}