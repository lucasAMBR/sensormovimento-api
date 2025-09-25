package com.example.trabalhoFeichas.services;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.trabalhoFeichas.dtos.sensor.RegisterSensorDTO;
import com.example.trabalhoFeichas.exceptions.custom.ResourceNotFoundException;
import com.example.trabalhoFeichas.models.Sensor;
import com.example.trabalhoFeichas.models.User;
import com.example.trabalhoFeichas.repository.SensorRepository;

@Service
public class SensorService {

    @Autowired
    SensorRepository sensorRepository;

    @Autowired
    AuthService authService;
    
    public Sensor registerNewSensor(RegisterSensorDTO sensorData){
        Sensor newSensor = new Sensor();
        newSensor.setName(sensorData.getSensorName());
        newSensor.setDescription(sensorData.getDescription());

        return sensorRepository.save(newSensor);
    }

    public void associateSensorToUser(Long sensorId, Long userId){
        User loggedInUser = authService.findUserById(userId); 
        Sensor sensor = findSensorById(sensorId);  

        loggedInUser.getSensors().add(sensor);
        sensor.getUsers().add(loggedInUser);

        authService.saveOnDatabase(loggedInUser);
    }

    public Set<Sensor> listAllSensorByUserId(Long userId){
        User loggedInUser = authService.findUserById(userId);

        return loggedInUser.getSensors();
    }

    // UTILITARIOS
    public List<Sensor> listAllSensors(){
        return sensorRepository.findAll();
    }

    public Sensor findSensorById(Long id){
        return sensorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sensor não encontrado!"));
    }
}
