package employee.management.rawafed.employee.dto;


import employee.management.rawafed.employee.entity.EmployeeStatus;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class EmployeeRequest {

    @NotBlank
    @Size(max = 100)
    private String firstName;

    @NotBlank
    @Size(max = 100)
    private String lastName;

    @NotBlank
    @Email
    private String email;

    @Size(max = 20)
    private String phoneNumber;

    @NotNull
    private LocalDate hireDate;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal salary;

    @NotNull
    private EmployeeStatus status;

    @NotNull
    private Long departmentId;
}