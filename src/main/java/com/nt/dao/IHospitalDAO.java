package com.nt.dao;

import java.util.List;

import com.nt.model.Hospital;

public interface IHospitalDAO {
	public List<Hospital>getHospitalByNameCityIssue(String name, String city, String issue)throws Exception;
          public int insert(Hospital hospital)throws Exception;
}
