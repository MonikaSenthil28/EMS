package com.jspider.ems.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class EmployeeDAO {
    private final String url = "jdbc:mysql://localhost:3306/newdb";
    private final String user = "root";
    private final String password = "Moni@1609";

    public void save(EmployeeDTO empDto) {
        String insterSql = "insert into newdb.emp values(0,?,?,?,?,?,?,null);";
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement psm1 = con.prepareStatement(insterSql);
            //set data
            psm1.setString(1,empDto.getName());
            psm1.setString(2,empDto.getJob());
            psm1.setInt(3,empDto.getMgr());
            psm1.setString(4,empDto.getHireDate());
            psm1.setInt(5,empDto.getSal());
            psm1.setInt(6,empDto.getComm());

            psm1.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}