package employee.management.rawafed.security.dto;


import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class AuthResponse {

    private String token;

    private String username;

    private String role;
}
