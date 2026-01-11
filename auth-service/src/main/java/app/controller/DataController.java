package app.controller;

import app.dto.ProcessRequestDto;
import app.dto.ProcessResponseDto;
import app.service.DataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class DataController {
    private final DataService dataService;

    @PostMapping("/process")
    public ResponseEntity<ProcessResponseDto> process(@RequestHeader("Authorization") String authHeader,
                                                      @RequestHeader("X-Internal-Token") String internalToken,
                                                      @RequestBody ProcessRequestDto requestDto) {
        ProcessResponseDto responseDto = dataService.process(authHeader, internalToken, requestDto);

        return ResponseEntity
                .ok(responseDto);
    }
}
