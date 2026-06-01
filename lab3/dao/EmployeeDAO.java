package com.example.java.com.lab3;
package com.poly.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.poly.model.Employee;
import com.poly.utils.DBConnect;

public class EmployeeDAO {

    public List<Employee> findAll() {

        List<Employee> list =
                new ArrayList<>();

        String sql =
                "SELECT * FROM employees";

        try (
            Connection con =
                    DBConnect.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql)
        ){

            while(rs.next()) {

                Employee e =
                        new Employee();

                e.setEmpCode(
                        rs.getString("emp_code"));

                e.setFullName(
                        rs.getString("full_name"));

                e.setSalary(
                        rs.getDouble("salary"));

                e.setDeptId(
                        rs.getInt("dept_id"));

                list.add(e);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Employee findById(
            String code) {

        String sql =
                "SELECT * FROM employees "
                + "WHERE emp_code=?";

        try (
            Connection con =
                    DBConnect.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){

            ps.setString(1, code);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                return new Employee(
                        rs.getString("emp_code"),
                        rs.getString("full_name"),
                        rs.getDouble("salary"),
                        rs.getInt("dept_id")
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    public void insert(
            Employee e) {

        String sql =
                "INSERT INTO employees "
                + "VALUES(?,?,?,?)";

        try (
            Connection con =
                    DBConnect.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){

            ps.setString(
                    1,
                    e.getEmpCode());

            ps.setString(
                    2,
                    e.getFullName());

            ps.setDouble(
                    3,
                    e.getSalary());

            ps.setInt(
                    4,
                    e.getDeptId());

            ps.executeUpdate();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void update(
            Employee e) {

        String sql =
            "UPDATE employees "
          + "SET full_name=?,"
          + "salary=?,"
          + "dept_id=? "
          + "WHERE emp_code=?";

        try(
            Connection con =
                    DBConnect.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){

            ps.setString(
                    1,
                    e.getFullName());

            ps.setDouble(
                    2,
                    e.getSalary());

            ps.setInt(
                    3,
                    e.getDeptId());

            ps.setString(
                    4,
                    e.getEmpCode());

            ps.executeUpdate();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }

    public void delete(
            String code) {

        String sql =
                "DELETE FROM employees "
                + "WHERE emp_code=?";

        try(
            Connection con =
                    DBConnect.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql)
        ){

            ps.setString(1, code);

            ps.executeUpdate();

        } catch(Exception ex) {
            ex.printStackTrace();
        }
    }
}