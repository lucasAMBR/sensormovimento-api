package com.example.trabalhoFeichas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.trabalhoFeichas.models.Sensor;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Long>{
    
}
