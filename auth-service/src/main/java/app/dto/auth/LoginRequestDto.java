package app.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class LoginRequestDto {
    @JsonProperty("username")
    private String username;

    @JsonProperty("password")
    private String password;
}
