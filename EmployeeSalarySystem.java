/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeesalarysystemdriver;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ABC
 */
public class EmployeeSalarySystem {
    private ArrayList<Employee> Employees;

int ID=1000;
String name, address,phone;
double annualSalary;
char masterChar;
boolean master =false, phd =false, additionDuty =false;
char phdChar;
double hourlyRate;
public  EmployeeSalarySystem(){
    Employees = new ArrayList<>();
}
   //content of choice 
    public void addEmployee(){
    Scanner input = new Scanner(System.in);
    
    Employee employee= null;//because we need to creted based in diff catagaroies
    
int menuChoice;

do{
    System.out.println("Please center a number 1 t0 3" 
+"\n For SalariedTutors as full Time"
+ "\n 2.for Administrator as full time"
+"\n3. for part time\n");
        
     menuChoice = input.nextInt();
       
     ID++;
       System.out.println("Pleace enter employee name");
       name = input.nextLine();
       
        System.out.println("Pleace enter employee address");
       address = input.nextLine();
       
        System.out.println("Pleace enter employee phone");
       phone = input.nextLine();
       
     if (menuChoice == 1){
          System.out.println("You selected SalaryTutor as full time");
          System.out.println("pleace enter annualSalary");
          annualSalary = input.nextDouble();
          
          
        System.out.println("pleace enter Y/N master holder");
        masterChar = input.next().charAt(0);
        if (masterChar == 'y' )(master = true);
        else if (masterChar == 'N')(master = false)
                
       
          System.out.println("pleace enter Y/N master holder");
        phdChar = input.next().charAt(0);
        if (phdChar == 'y' )(phd = true);
        else if (phdChar == 'N')(phd = false); 
        
        employee =new SalariedTutors( master,  phd,  annualSalary,  ID,  name,  address,  phone); 
     else if(menuChoice == 2){
      Scanner input = new Scanner(System.in);
    
    Employee employee= null;//because we need to creted based in diff catagaroies
    
int menuChoice;

do{
    System.out.println("Please center a number 1 t0 3" 
+"\n For SalariedTutors as full Time"
+ "\n 2.for Administrator as full time"
+"\n3. for part time\n");
        
     menuChoice = input.nextInt();
       
     ID++;
       System.out.println("Pleace enter employee name");
       name = input.nextLine();
       
        System.out.println("Pleace enter employee address");
       address = input.nextLine();
       
        System.out.println("Pleace enter employee phone");
       phone = input.nextLine();
       
     if (menuChoice == 1){
          System.out.println("You selected Administrative as full time");
          System.out.println("pleace enter annualSalary");
          additionDuty = input.nextDouble();
          
          
        System.out.println("pleace enter Y/N additionDuty holder");
        additionDuty = input.next().charAt(0);
        if (additionDuty == 'y' )(additionDuty = true);
        else if (additionDuty == 'N')(additionDuty = false)
               
        employee =new Administrative(additionDuty, annualSalary,  ID,  name,  address,  phone); 
        
        System.out.println("Administrative added to system");
     
     
        else if (menuChoice == 3){
           System.out.println("You selected part time ");
          System.out.println("pleace enter hourlyRate");
          hourlyRate = input.nextDouble();
          
        employee =new PartTimeStaff(hourlyRate,  ID,  name,  address,  phone); 
    System.out.println("part time added to system");
             }
}while(menuChoice !=1 && menuChoice !=2 &&  menuChoice !=3);
  
    }
    public void recordMonthlyHoursPartTime(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Part Time Tutor ID: ");
        int id = input.nextInt();
    }
    
    public void printMonthlySalaryReport(){
        System.out.println("\n=== Monthly Salary Report ===");
        System.out.printf("%-4s %-20s %-25s %-12s %s%n", 
                         "ID", "Name", "Address", "Phone", "Monthly Salary");
        
        for (Employee emp : Employees) {
            System.out.printf("%-4d %-20s %-25s %-12s $%.2f%n",
                             emp.getId(), emp.getName(), emp.getAddress(),
                             emp.getPhone(), emp.calculateMonthlySalary());
        }
    }
    
    public void printPartTimeTutorSalaryHistory(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Part Time Tutor ID: ");
        int id = input.nextInt();
        
        Employee employee = findEmployeeById(id);
        if (employee instanceof PartTimeStaff) {
            PartTimeStaff partTime = (PartTimeStaff) employee;
            System.out.println("\nSalary History for " + partTime.getName() + " (ID: " + id + ")");
            partTime.printSalaryHistory();
        } else {
            System.out.println("Part Time Tutor not found with ID: " + id);
        }
    }
}
