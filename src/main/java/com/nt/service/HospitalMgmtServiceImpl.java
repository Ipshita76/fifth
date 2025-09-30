package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dao.IHospitalDAO;
import com.nt.model.Hospital;

@Service("hospitalService")
public class HospitalMgmtServiceImpl implements IHospitalMgmtService {

    @Autowired
    private IHospitalDAO hospitalDAO;

    @Override
    public List<Hospital> fetchHospitalByNameCityIssue(String name, String city, String issue) throws Exception {
        return hospitalDAO.getHospitalByNameCityIssue(name.toUpperCase(), city.toUpperCase(), issue.toUpperCase());
    }

    @Override
    public String registerHospital(Hospital hospital) throws Exception {
        int count = hospitalDAO.insert(hospital);
        return count == 0 ? "Hospital registration failed" : "Hospital registration success";
    }
}
