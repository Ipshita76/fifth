
package com.nt.service;

import java.util.List;
import com.nt.model.Hospital;

public interface IHospitalMgmtService {
    List<Hospital> fetchHospitalByNameCityIssue(String name, String city, String issue) throws Exception;
    String registerHospital(Hospital hospital) throws Exception;
}
