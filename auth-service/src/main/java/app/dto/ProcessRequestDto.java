package app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProcessRequestDto {
    @JsonProperty("text")
    private String text;
}
