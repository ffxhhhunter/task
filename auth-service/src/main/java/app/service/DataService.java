package app.service;

import app.dto.ProcessRequestDto;
import app.dto.ProcessResponseDto;
import app.entity.user.User;
import app.exception.DownstreamServiceException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

@Service
@Transactional
@RequiredArgsConstructor
public class DataService {
    private final AuthService authService;
    private final RestTemplate restTemplate;
    private final ProcessingLogService processingLogService;

    public ProcessResponseDto process(String authHeader, String internalToken, ProcessRequestDto requestDto) {
        User user = authService.getAuthorizedUser(authHeader);
        ProcessResponseDto responseDto = callDataService(internalToken, requestDto);
        processingLogService.create(user.getId(), requestDto, responseDto);
        return responseDto;
    }

    private ProcessResponseDto callDataService(String internalToken, ProcessRequestDto requestDto) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.add("X-Internal-Token", internalToken);

            return restTemplate.postForEntity(
                    "http://data-service:8081/api/v1/data/transform",
                    new HttpEntity<>(requestDto, headers),
                    ProcessResponseDto.class
            ).getBody();
        } catch (HttpStatusCodeException e) {
            throw new DownstreamServiceException(
                    e.getStatusCode(),
                    e.getResponseBodyAsString()
            );
        }
    }
}
