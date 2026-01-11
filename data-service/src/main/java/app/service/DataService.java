package app.service;

import app.dto.ProcessRequestDto;
import app.dto.ProcessResponseDto;
import app.exception.WrongInternalTokenException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DataService {
    @Value("internal-token")
    private String internalToken;

    public ProcessResponseDto transform(String internalToken, ProcessRequestDto requestDto) {
        if (!this.internalToken.equals(internalToken)) {
            throw new WrongInternalTokenException();
        }

        String input = requestDto.getText();
        String output = new StringBuilder(input).reverse().toString().toUpperCase();

        return new ProcessResponseDto(output);
    }
}
