package Service;

import DB.DB;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Service {
    DB db = new DB();
    public boolean login(String name,String password) throws SQLException {
        ResultSet rs = db.login(name,password);
        if(rs.next() && rs.getString(1).equals(name) && rs.getString(2).equals(password)) return true;
        else return false;
    }
    public void addStudent(String rollNo,String name,String department, String district) throws SQLException {
        if(1==db.addStudent(rollNo,name,department,district))
        {
            System.out.println("Student Add Successfully");
        }
        else {
            System.out.println("Student Not Add Wrong Details");
        }
    }

    public void update(String changeRollNo, String rollNo,String name, String department, String district) throws SQLException {
        if(1==db.update(changeRollNo,rollNo,name,department,district))
        {
            System.out.println("Student update Successfully");
        }
        else {
            System.out.println("Student Not update Wrong Detail");
        }
    }

    public void delete(String rollNo) throws SQLException {
        if(0<db.delete(rollNo))
        {
            System.out.println("Student delete Successfully");
        }
        else {
            System.out.println("Student Not delete Wrong Detail");
        }
    }

    public void getStudrnt(String rollNo) throws SQLException {
        ResultSet rs = db.getStudent(rollNo);
        while(rs.next())
        {
            System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4));
        }
    }

    public void getAllStudent() throws SQLException {
        ResultSet rs = db.getAllStudent();
        while(rs.next())
        {
            System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4));
        }
    }
}
