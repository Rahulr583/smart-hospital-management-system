package com.hospital.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin("*")
public class DoctorController {

    @GetMapping
    public List<Map<String,String>> getDoctors(){

        List<Map<String,String>> doctors =
                new ArrayList<>();

        Map<String,String> doc1 =
                new HashMap<>();

        doc1.put("name","Dr Sharma");
        doc1.put("specialization","Cardiologist");

        doctors.add(doc1);

        return doctors;

    }

}