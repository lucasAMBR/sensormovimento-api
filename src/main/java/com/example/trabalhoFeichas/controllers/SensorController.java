package com.example.trabalhoFeichas.controllers;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.trabalhoFeichas.dtos.response.ApiResponse;
import com.example.trabalhoFeichas.dtos.sensor.RegisterSensorDTO;
import com.example.trabalhoFeichas.dtos.sensorHistory.HistoryResponseDTO;
import com.example.trabalhoFeichas.models.Sensor;
import com.example.trabalhoFeichas.models.SensorHistory;
import com.example.trabalhoFeichas.services.SensorHistoryService;
import com.example.trabalhoFeichas.services.SensorService;

@RestController
@RequestMapping("/api/sensor")
public class SensorController {
   
    @Autowired
    SensorService sensorService;

    @Autowired
    SensorHistoryService sensorHistoryService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Sensor>> registerNewSensor(@RequestBody RegisterSensorDTO sensorData){
        return ResponseEntity.ok().body(ApiResponse.success(
            "Sensor Registrado com sucesso", 
            sensorService.registerNewSensor(sensorData)
        ));
    }

    @PostMapping("/associate/{sensorId}")
    public ResponseEntity<ApiResponse<Void>> associateSensorToUser(@AuthenticationPrincipal String userId, @PathVariable Long sensorId){
        Long loggedInUserId = Long.parseLong(userId);

        sensorService.associateSensorToUser(sensorId, loggedInUserId);

        return ResponseEntity.ok().body(ApiResponse.success(
            "Sensor Associado com sucesso", 
            null
        ));
    }

    @GetMapping("/list")
    public ResponseEntity<ApiResponse<Set<Sensor>>> listAllSensors(@AuthenticationPrincipal String userId){
        Long loggedInUserId = Long.parseLong(userId);

        return ResponseEntity.ok().body(ApiResponse.success(
            "Lista de Sensores encontrada", 
            sensorService.listAllSensorByUserId(loggedInUserId)
        ));
    }

    @PostMapping("/activation/register/{sensorId}")
    public ResponseEntity<ApiResponse<SensorHistory>> registerSensorActivation(@PathVariable Long sensorId){
        return ResponseEntity.ok().body(ApiResponse.success("Atividade registrada no sensor", sensorHistoryService.registerNewSensorActivation(sensorId)));
    }

    @GetMapping("/activation/history/{sensorId}")
    public ResponseEntity<ApiResponse<List<HistoryResponseDTO>>> listSensorHistory(@AuthenticationPrincipal String userId, @PathVariable Long sensorId){
        Long loggedInUserId = Long.parseLong(userId);

        return ResponseEntity.ok().body(ApiResponse.success("Historico de ativações buscado com sucesso", sensorHistoryService.listAllSensorActivationHistory(sensorId, loggedInUserId)));
    }
}
