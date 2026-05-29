package com.hospital.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin("*")
public class PatientController {

    @GetMapping
    public List<Map<String,String>> getPatients(){

        List<Map<String,String>> patients =
                new ArrayList<>();

        Map<String,String> p1 =
                new HashMap<>();

        p1.put("name","Rahul");
        p1.put("age","22");
        p1.put("disease","Fever");

        patients.add(p1);

        return patients;

    }

}