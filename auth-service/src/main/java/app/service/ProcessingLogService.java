package app.service;

import app.dto.ProcessRequestDto;
import app.dto.ProcessResponseDto;
import app.entity.ProcessingLog;
import app.repository.ProcessingLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class ProcessingLogService {
    private final ProcessingLogRepository processingLogRepository;

    public void create(UUID userId, ProcessRequestDto requestDto, ProcessResponseDto responseDto) {
        ProcessingLog processingLog = ProcessingLog.builder()
                .userId(userId)
                .input(requestDto.getText())
                .output(responseDto.getOutput())
                .build();

        processingLogRepository.saveAndFlush(processingLog);
    }
}
