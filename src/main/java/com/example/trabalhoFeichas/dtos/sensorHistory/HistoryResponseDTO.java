package com.example.trabalhoFeichas.dtos.sensorHistory;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class HistoryResponseDTO {
    private Long historyId;
    private LocalDateTime timestamp;
    private Long sensorId;
    private String sensorName ;
}
