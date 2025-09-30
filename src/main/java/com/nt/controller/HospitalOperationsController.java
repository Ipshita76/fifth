package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Hospital;
import com.nt.service.IHospitalMgmtService;

@Controller("hospitalController")
public class HospitalOperationsController {

    @Autowired
    private IHospitalMgmtService hospitalService;

    public List<Hospital> showHospitalPrice(String name, String city, String issue) throws Exception {
        return hospitalService.fetchHospitalByNameCityIssue(name, city, issue);
    }

    public String doRegisterHospital(Hospital hospital) throws Exception {
        return hospitalService.registerHospital(hospital);
    }
}
