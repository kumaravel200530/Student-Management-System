package DB;

import SQLconnection.SQLconnection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DB {
    public ResultSet login(String name, String password) throws SQLException {
        SQLconnection con = new SQLconnection();
        String query = "select * from admin_table where name=? AND password=?";
        PreparedStatement st = con.getConnection().prepareStatement(query);
        st.setString(1, name);
        st.setString(2, password);
        ResultSet rs = st.executeQuery();
        return rs;
    }

    public int addStudent(String rollNo, String name, String department, String district) throws SQLException {
        SQLconnection con = new SQLconnection();
        String query = "insert into student_table values(?,?,?,?)";
        PreparedStatement st = con.getConnection().prepareStatement(query);
        st.setString(1, rollNo);
        st.setString(2, name);
        st.setString(3, department);
        st.setString(4, district);
        return st.executeUpdate();

    }

    public int update(String changeRollNo, String rollNo, String name, String department, String district) throws SQLException {
        SQLconnection con = new SQLconnection();
        String query="delete from student_table where rollNo=?";
        PreparedStatement st = con.getConnection().prepareStatement(query);
        st.setString(1,rollNo);
        return st.executeUpdate();
    }

    public int delete(String rollNo) throws SQLException {
        SQLconnection con = new SQLconnection();
        String query ="delete from student_table where rollNo=?";
        PreparedStatement st =con.getConnection().prepareStatement(query);
        st.setString(1,rollNo);
        return st.executeUpdate();
    }

    public ResultSet getStudent(String rollNo) throws SQLException {
        SQLconnection con=new SQLconnection();
        String query = "select * from student_table where rollNo=?";
        PreparedStatement st =con.getConnection().prepareStatement(query);
        ResultSet rs=st.executeQuery();
        return rs;
    }

    public ResultSet getAllStudent() throws SQLException {
        SQLconnection con = new SQLconnection();
        String query = "select * from student_table";
        PreparedStatement st=con.getConnection().prepareStatement(query);
        ResultSet rs=st.executeQuery();
        return rs;
    }
}