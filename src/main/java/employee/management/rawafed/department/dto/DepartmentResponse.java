package employee.management.rawafed.department.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class DepartmentResponse {

    private Long id;

    private String name;

    private String code;

    private String description;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}