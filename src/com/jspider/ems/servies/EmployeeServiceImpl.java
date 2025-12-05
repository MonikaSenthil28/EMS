package com.jspider.ems.servies;

import com.jspider.ems.data.EmployeeDAO;
import com.jspider.ems.data.EmployeeDTO;
import com.jspider.ems.util.EmployeeDtoValidator;

import java.util.Scanner;

public class EmployeeServiceImpl implements EmployeeService {
    private final Scanner s1=new Scanner(System.in);
    @Override
    public void addEmployee() {
        System.out.println("add employee features");
        System.out.println("Enter employee name:");
        String name=s1.next();
        System.out.println("Enter employee job:");
        String job=s1.next();
        System.out.println("Enter employee mgr:");
        Integer mgr=s1.nextInt();
        System.out.println("Enter employee hireDate:");
        String hireDate=s1.next();
        System.out.println("Enter employee sal:");
        Integer sal=s1.nextInt();
        System.out.println("Enter employee comm:");
        Integer comm=s1.nextInt();

        EmployeeDTO empDto = new EmployeeDTO();
        empDto.setName(name);
        empDto.setJob(job);
        empDto.setMgr(mgr);
        empDto.setHireDate(hireDate);
        empDto.setSal(sal);
        empDto.setComm(comm);

//        EmployeeDtoValidator.validate(empDto);

        EmployeeDAO empDao =new EmployeeDAO();
        System.out.println("Trying to save employee Data");
        empDao.save(empDto);
        System.out.println("Employee data saved!.....");
    }
}
