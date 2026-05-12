package com.ptit.exercise_03.config;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class HospitalInfoConfig {
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @PostConstruct
    public void printHospitalInfo(){
        System.out.println("Tên bệnh viện: " + hospitalName);
        System.out.println("Hotline: " + hospitalHotline);
    }
}
