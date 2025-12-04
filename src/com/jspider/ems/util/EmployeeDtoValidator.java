package com.jspider.ems.util;

import com.jspider.ems.data.EmployeeDTO;

import java.time.LocalDate;

public class EmployeeDtoValidator {
    public static void validate(EmployeeDTO empDto)
    {
        String name = empDto.getName();
        validateName(name);

        String job = empDto.getJob();
        validateJob(job);
        Integer mgr= empDto.getMgr();
        validateMgr(mgr);
        String hireDate=empDto.getHireDate();
        validatehireDate(hireDate);
        Integer sal=empDto.getSal();
        validateSal(sal);
        Integer comm=empDto.getComm();
        validateComm(comm);

    }

    private static void validateComm(Integer comm) {
        if(comm<0|| comm == null){
            System.out.println("VALIDATION for comm FAILED");
            throw new IllegalArgumentException("Comm should not be negative or zero");
        }
    }

    private static void validateSal(Integer sal) {
        if(sal<0|| sal== null){
            System.out.println("VALIDATION for Sal FAILED");
            throw new IllegalArgumentException("SAL should not be negative or zero");
        }
    }

    private static void validatehireDate(String hireDate) {
        String today="21-11-25";
        if (hireDate == null || hireDate.trim().isEmpty()||hireDate.compareTo(today)>0){
            System.err.println("VALIDATION FOR HireDate FAILED");
            throw new IllegalArgumentException("Hiredate should not be a null or blank and also hiredate should not be future date");
        }
    }

    private static void validateMgr(Integer mgr) {
        if(mgr<=0 || mgr==null){
            System.err.println("VALIDATION FOR mgr FAILED");
            throw new IllegalArgumentException("mgr should not be a negative or zero");
        }
    }

    public static void validateJob(String job) {
        if(job.length() < 3 || job.length() > 45|| job == null || job.trim().isEmpty())
        {
            System.err.println("VALIDATION FOR job FAILED");
            throw new IllegalArgumentException("Job should be min-3 or max-45 chars and not null and also empty");
        }

    }

    public static void validateName(String name)
    {
        if(name.length() < 3 || name.length() > 45|| name == null || name.trim().isEmpty())
        {
            System.err.println("VALIDATION FOR NAME FAILED");
            throw new IllegalArgumentException("Name should be min-3 or max-45 chars and not null and also empty");
        }
    }
}
