package com.example.java.com.lab3;


import java.util.List;
import java.util.Scanner;

import com.example.java.com.lab3.dao.EmployeeDAO;
import com.example.java.com.lab3.poly.model.Employee;

public class Main {

    /**
     * @param args
     */
    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        EmployeeDAO dao =
                new EmployeeDAO();

        while(true){

            System.out.println("1.List");
            System.out.println("2.Insert");
            System.out.println("3.Update");
            System.out.println("4.Delete");
            System.out.println("0.Exit");

            int choice =
                    Integer.parseInt(
                            sc.nextLine());

            switch(choice){

                case 1:

                    final List<Employee> list =
                            dao.findAll();

                    for(Employee e : list){

                        System.out.println(
                                e.getEmpCode()
                                + " | "
                                + e.getFullName()
                                + " | "
                                + e.getSalary());
                    }

                    break;

                case 2:

                    System.out.print("Code: ");
                    String code =
                            sc.nextLine();

                    System.out.print("Name: ");
                    String name =
                            sc.nextLine();

                    System.out.print("Salary: ");
                    double salary =
                            Double.parseDouble(
                                    sc.nextLine());

                    System.out.print("Dept: ");
                    int dept =
                            Integer.parseInt(
                                    sc.nextLine());

                    dao.insert(
                            new Employee(
                                    code,
                                    name,
                                    salary,
                                    dept));

                    break;

                case 3:

                    System.out.print(
                            "Code update: ");

                    String codeUpdate =
                            sc.nextLine();

                    Employee emp =
                            dao.findById(
                                    codeUpdate);

                    if(emp != null){

                        System.out.print(
                                "New name: ");

                        emp.setFullName(
                                sc.nextLine());

                        dao.update(emp);
                    }

                    break;

                case 4:

                    System.out.print(
                            "Code delete: ");

                    dao.delete(
                            sc.nextLine());

                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}