package app.controller;

import app.dto.ProcessRequestDto;
import app.dto.ProcessResponseDto;
import app.service.DataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/data")
@RequiredArgsConstructor
public class DataServiceController {
    private final DataService dataService;

    @PostMapping("/transform")
    public ResponseEntity<ProcessResponseDto> transform(@RequestHeader("X-Internal-Token") String internalToken,
                                                        @RequestBody ProcessRequestDto processRequestDto) {
        ProcessResponseDto responseDto = dataService.transform(internalToken, processRequestDto);
        return ResponseEntity.ok(responseDto);
    }
}
