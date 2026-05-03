package employee.management.rawafed.department.service;

import employee.management.rawafed.department.dto.DepartmentRequest;
import employee.management.rawafed.department.dto.DepartmentResponse;
import employee.management.rawafed.department.entity.Department;
import employee.management.rawafed.department.mapper.DepartmentMapper;
import employee.management.rawafed.department.repository.DepartmentRepository;
import employee.management.rawafed.exception.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest request) {

        if (departmentRepository.existsByName(request.getName())) {
            throw new ConflictException("Department name already exists");
        }

        if (departmentRepository.existsByCode(request.getCode())) {
            throw new ConflictException("Department code already exists");
        }

        Department department = new Department();

        department.setName(request.getName());
        department.setCode(request.getCode());
        department.setDescription(request.getDescription());

        Department savedDepartment = departmentRepository.save(department);

        return DepartmentMapper.toResponse(savedDepartment);
    }
}
