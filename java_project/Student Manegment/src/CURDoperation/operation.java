package CURDoperation;

import Service.Service;

import java.sql.SQLException;
import java.util.Scanner;

public class operation {
    Service service = new Service();
    Scanner scan = new Scanner(System.in);
    public void add() throws SQLException {
        System.out.print("Enter Your Roll No :");
        String rollNo = scan.nextLine();
        System.out.println();
        System.out.print("Enter Your Name :");
        String name = scan.nextLine();
        System.out.println();
        System.out.print("Enter Your Department :");
        String department = scan.nextLine();
        System.out.println();
        System.out.print("Enter Your District :");
        String district = scan.nextLine();
        System.out.println();
        service.addStudent(rollNo,name,department,district);
    }
    public void update() throws SQLException {
        System.out.print("Enter Your Roll No Which Student You Want To Change");
        String changeRollNo = scan.nextLine();
        System.out.println();
        System.out.print("Enter Your Roll No : ");
        String rollNo = scan.nextLine();
        System.out.println();
        System.out.print("Enter Your Name : ");
        String name = scan.nextLine();
        System.out.println();
        System.out.print("Enter Your Department : ");
        String department = scan.nextLine();
        System.out.println();
        System.out.print("Enter Your District : ");
        String district = scan.nextLine();
        System.out.println();
        service.update(changeRollNo,rollNo,name,department,district);
    }
    public void delete() throws SQLException {
        System.out.print("Enter Your Roll No :");
        String rollNo = scan.nextLine();
        System.out.println();
        service.delete(rollNo);
    }
    public void getStudent() throws SQLException {
        System.out.print("Enter your rollNo :");
        String rollNo = scan.nextLine();
        System.out.println();
        service.getStudrnt(rollNo);
    }
    public void getAllStudent() throws SQLException {
       service.getAllStudent();
    }
}
