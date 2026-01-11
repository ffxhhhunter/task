package app.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class ProcessResponseDto {
    @JsonProperty("output")
    private String output;
}