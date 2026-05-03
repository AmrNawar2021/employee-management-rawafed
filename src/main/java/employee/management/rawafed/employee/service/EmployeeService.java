package employee.management.rawafed.employee.service;

import employee.management.rawafed.employee.dto.EmployeeRequest;
import employee.management.rawafed.employee.dto.EmployeeResponse;
import employee.management.rawafed.employee.entity.EmployeeStatus;
import org.springframework.data.domain.Page;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);

    EmployeeResponse getEmployeeById(Long id);

    Page<EmployeeResponse> getAllEmployees(
            int page,
            int size,
            String sortBy,
            String direction
    );

    Page<EmployeeResponse> getEmployeesByStatus(
            EmployeeStatus status,
            int page,
            int size
    );

    Page<EmployeeResponse> getEmployeesByDepartment(
            Long departmentId,
            int page,
            int size
    );

    EmployeeResponse updateEmployee(Long id, EmployeeRequest request);

    void deleteEmployee(Long id);
}
