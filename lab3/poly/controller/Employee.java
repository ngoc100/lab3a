package com.example.java.com.lab3;

public class Employee {

    private String empCode;
    private String fullName;
    private double salary;
    private int deptId;

    public Employee() {
    }

    public Employee(String empCode,
                    String fullName,
                    double salary,
                    int deptId) {

        this.empCode = empCode;
        this.fullName = fullName;
        this.salary = salary;
        this.deptId = deptId;
    }

    public String getEmpCode() {
        return empCode;
    }

    public void setEmpCode(String empCode) {
        this.empCode = empCode;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }
}