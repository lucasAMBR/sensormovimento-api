package com.example.trabalhoFeichas.dtos.sensor;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterSensorDTO {
    private String sensorName;
    private String description;
}
