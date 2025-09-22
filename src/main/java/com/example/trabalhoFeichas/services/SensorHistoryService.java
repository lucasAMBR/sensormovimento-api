package com.example.trabalhoFeichas.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.trabalhoFeichas.dtos.sensorHistory.HistoryResponseDTO;
import com.example.trabalhoFeichas.models.Sensor;
import com.example.trabalhoFeichas.models.SensorHistory;
import com.example.trabalhoFeichas.repository.SensorHistoryRepository;

@Service
public class SensorHistoryService {
    
    @Autowired
    SensorHistoryRepository sensorHistoryRepository;

    @Autowired
    SensorService sensorService;

    public SensorHistory registerNewSensorActivation(Long sensorId){
        Sensor sensor = sensorService.findSensorById(sensorId);

        SensorHistory newSensorActivation = new SensorHistory();

        newSensorActivation.setSensor(sensor);
        newSensorActivation.setTimestamp(LocalDateTime.now());

        return sensorHistoryRepository.save(newSensorActivation);
    }

    public List<HistoryResponseDTO> listAllSensorActivationHistory(Long sensorId, Long userId){

        List<SensorHistory> history = sensorHistoryRepository.findBySensorIdAndSensorUsersIdOrderByTimestampDesc(sensorId, userId);

        return history.stream().map(item -> new HistoryResponseDTO(
            item.getId(), 
            item.getTimestamp(), 
            item.getSensor().getId(), 
            item.getSensor().getName()
        )).collect(Collectors.toList());
    }
}