/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeesalarysystemdriver;

/**
 *
 * @author ABC
 */
public class Administrative extends FullTimeStaff {
    private boolean additionDuty;

    private final double AddRate = 0.02;
    
    public Administrative(boolean additionDuty, double annualSalary, int ID, String name, String address, String phone) {
        super(annualSalary, ID, name, address, phone);
        this.additionDuty = additionDuty;
    }

   
    
    
    @Override
   public void calcMonthlySalary(){
       double monthlysalary = getAnnualSalary()/12;
       double addition =0.0;
       double monthlytotal = 0.0;
       
       if (additionDuty == true){
           addition = monthlysalary * 0.02;  
       }
monthlytotal = monthlysalary +addition;
       
        System.out.println("Monthly Salary "+ monthlytotal);
    
    
       }
       
       
    
    
    
}
