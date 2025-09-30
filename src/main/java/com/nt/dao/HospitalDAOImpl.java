package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.model.Hospital;

@Repository("hospitalDAO")
public class HospitalDAOImpl implements IHospitalDAO {

    private static final String GET_HOSPITAL_BY_NAME_CITY_ISSUE =
        "SELECT NAME, CITY, ISSUE, PRICE FROM HOSPITAL_DETAILS1 WHERE NAME=? AND CITY=? AND ISSUE=?";

    private static final String INSERT_HOSPITAL_QUERY =
        "INSERT INTO HOSPITAL_DETAILS1(NAME, CITY, ISSUE, PRICE) VALUES (?,?,?,?)";

    @Autowired
    private DataSource ds;

    @Override
    public List<Hospital> getHospitalByNameCityIssue(String name, String city, String issue) throws Exception {
        List<Hospital> list = new ArrayList<>();
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_HOSPITAL_BY_NAME_CITY_ISSUE)) {

            ps.setString(1, name);
            ps.setString(2, city);
            ps.setString(3, issue);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Hospital hospital = new Hospital(
                        rs.getString("NAME"),
                        rs.getString("CITY"),
                        rs.getString("ISSUE"),
                        rs.getDouble("PRICE")
                    );
                    list.add(hospital);
                }
            }
        }
        return list;
    }

    @Override
    public int insert(Hospital hospital) throws Exception {
        try (Connection con = ds.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_HOSPITAL_QUERY)) {

            ps.setString(1, hospital.getName());
            ps.setString(2, hospital.getCity());
            ps.setString(3, hospital.getIssue());
            ps.setDouble(4, hospital.getPrice());

            return ps.executeUpdate();
        }
    }
}
