package employee.management.rawafed.department.repository;


import employee.management.rawafed.department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

    boolean existsByName(String name);

    boolean existsByCode(String code);

    Optional<Department> findByCode(String code);
}
