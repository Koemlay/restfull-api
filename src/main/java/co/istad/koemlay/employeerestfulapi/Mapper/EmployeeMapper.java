package co.istad.koemlay.employeerestfulapi.Mapper;

import co.istad.koemlay.employeerestfulapi.domain.Employee;
import co.istad.koemlay.employeerestfulapi.dto.CreateEmployeeRequest;
import co.istad.koemlay.employeerestfulapi.dto.EmployeeResponse;
import co.istad.koemlay.employeerestfulapi.dto.UpdateEmployeeRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    // Map from Domain to DTO
    EmployeeResponse toResponse(Employee employee);

    // Map from DTO to domain
    Employee fromCreateEmployeeRequest(CreateEmployeeRequest employeeRequest);


    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    void updateEntity(
            @MappingTarget Employee employee,
            UpdateEmployeeRequest updateEmployeeRequest
    );
}