package com.epam.InternshipAssignment.service;

import com.epam.InternshipAssignment.dto.LogEntryDto;
import com.epam.InternshipAssignment.dto.LogsDto;
import com.epam.InternshipAssignment.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogService {
    private final AuditLogRepository auditLogRepository;

    public LogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public LogsDto getLogs() {
        List<LogEntryDto> logList = auditLogRepository.findAllByOrderByCreatedAtAsc().stream()
                .map(l -> new LogEntryDto(
                        l.getType(),
                        l.getWalletId(),
                        l.getStockName()
                ))
                .toList();

        return new LogsDto(logList);
    }
}
