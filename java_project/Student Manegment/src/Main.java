import CURDoperation.operation;
import Service.Service;

import java.sql.SQLException;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
   public static void main(String args[]) throws SQLException {
       Scanner scan = new Scanner(System.in);
       Service service = new Service();
       while(true)
       {
           System.out.print("Enter Your Name : ");
           String name = scan.nextLine();
           System.out.println();
           System.out.print("Enter Your Password : ");
           String password = scan.nextLine();
           if(service.login(name,password))
           {
               System.out.println("Wellcome "+name);
               int choose=-1;
               while(choose!=0)
               {
                   System.out.println("Enter 1 For Add Student");
                   System.out.println("Enter 2 For Update Student");
                   System.out.println("Enter 3 For Delete Student");
                   System.out.println("Enter 4 For get Student");
                   System.out.println("Enter 5 For get All Student");
                   System.out.println("Enter 0 For Logout");
                   System.out.println();
                   System.out.print("Enter Your choose : ");
                   choose = scan.nextInt();
                   System.out.println();
                   switch(choose)
                   {
                       case 1:{
                           operation op = new operation();
                           op.add();
                           break;
                       }
                       case 2:{
                           operation op = new operation();
                           op.update();
                           break;
                       }
                       case 3:{
                           operation op = new operation();
                           op.delete();
                           break;
                       }
                       case 4:{
                           operation op = new operation();
                           op.getStudent();
                           break;
                       }
                       case 5:{
                           operation op = new operation();
                           op.getAllStudent();
                       }
                       case 0:{
                           System.out.println("Excit Successfully");
                           scan.nextLine();
                           break;
                       }
                       default :{
                           System.out.println("Your Choose is Wrong So Enter correctly");
                       }
                   }


               }
           }
           else {
               System.out.println("Enter The Correct Name And Password");
           }
       }
   }
}