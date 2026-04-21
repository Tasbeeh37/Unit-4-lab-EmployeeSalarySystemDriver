/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package employeesalarysystemdriver;

import java.util.Scanner;

/**
 *
 * @author ABC
 */
public class EmployeeSalarySystemDriver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner input = new Scanner(System.in);
        //creat an object to can access for if to start calling the function
        EmployeeSalarySystem SalarySystem  = new EmployeeSalarySystem();
        boolean Exit = false;
        
       do{ 
        System.out.println("Please choose an option from the following menu:\n" +
"                    1. Add Employee to the system\n" +
"                    2. Record monthly hours for part time tutor\n" +
"                    3. Print monthly salary report\n" +
"                    4. Print part time tutor monthly salary history\n" +
"                    5. Exit");
        
        int menuchoice = input.nextInt();
        //start to ask if variable 
        if (menuchoice == 1){
            SalarySystem.addEmployee();
        }else if (menuchoice == 2){
            SalarySystem.recordMonthlyHoursPartTime();
        }else if(menuchoice == 3){
            SalarySystem.printMonthlySalaryReport();
        }else if(menuchoice == 4){
            SalarySystem.printPartTimeTutorSalaryHistory();
        }else if (menuchoice == 5){
            Exit = true;
    }
    }while(Exit == false);
       }
}

