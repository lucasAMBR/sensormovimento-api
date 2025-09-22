package com.example.trabalhoFeichas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.trabalhoFeichas.models.SensorHistory;

@Repository
public interface SensorHistoryRepository extends JpaRepository<SensorHistory, Long>{

    List<SensorHistory> findBySensorIdAndSensorUsersIdOrderByTimestampDesc(Long sensorId, Long userId);

}
