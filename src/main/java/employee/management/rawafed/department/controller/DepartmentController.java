package employee.management.rawafed.department.controller;

import employee.management.rawafed.department.dto.DepartmentRequest;
import employee.management.rawafed.department.dto.DepartmentResponse;
import employee.management.rawafed.department.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PreAuthorize("hasAnyRole('ADMIN', 'HR')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentResponse createDepartment(
            @Valid @RequestBody DepartmentRequest request
    ) {

        return departmentService.createDepartment(request);
    }
}
