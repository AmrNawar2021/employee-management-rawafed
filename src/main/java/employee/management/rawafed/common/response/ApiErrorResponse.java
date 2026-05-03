package employee.management.rawafed.common.response;


import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ApiErrorResponse {

    private int status;

    private String error;

    private String message;

    private LocalDateTime timestamp;

    private Map<String, String> validationErrors;
}
