package employee.management.rawafed.department.service;


import employee.management.rawafed.department.dto.DepartmentRequest;
import employee.management.rawafed.department.dto.DepartmentResponse;

public interface DepartmentService {

    DepartmentResponse createDepartment(DepartmentRequest request);
}
