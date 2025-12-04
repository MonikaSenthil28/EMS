import com.jspider.ems.servies.EmployeeServiceImpl;

import java.util.Scanner;

public class emp {
    static void main(String[] args) {
        System.out.println("please select the option:");
        System.out.println(" press:1.add employee\n press:2.view employee\n" +
                " press:3.update employee\n press:4.delete employee\npress:0. exit\n   ");
        Scanner s=new Scanner(System.in);
        int option=s.nextInt();
        EmployeeServiceImpl empServ=new EmployeeServiceImpl();
        switch (option){
            case 1:
               empServ.addEmployee();
                break;
            case 2:
                System.out.println("view employe");
                break;
            case 3:
                System.out.println("update employe");
                break;
            case 4:
                System.out.println("delete employe");
                break;
            default:
                System.out.println("exit");
        }
    }
}
