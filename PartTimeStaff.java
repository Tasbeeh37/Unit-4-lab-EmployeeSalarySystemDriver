/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeesalarysystemdriver;

import java.util.ArrayList;
import java.util.Calendar;

/**
 *
 * @author ABC
 */
public class PartTimeStaff extends Employee{
   private double hourlyRate;
   private double monthlySalary;

   private ArrayList <ParttimeMonthlyRecord> monthlyrecord;

    public PartTimeStaff(double hourlyRate, int ID, String name, String address, String phone) {
        super(ID, name, address, phone);
        this.hourlyRate = hourlyRate;
        monthlyrecord = new ArrayList<>();
    }

   
   
    @Override
   public void calcMonthlySalary(){
       
       Calendar cal = Calendar.getInstance();
       int year = cal.get(cal.YEAR);
      int month = cal.get(cal.MONTH)+1; 

     int i=0;
      do{ if(monthlyrecord.get(1).getYear()==year && monthlyrecord.get(i).getMonth()==month ){
      monthlySalary= hourlyRate *  monthlyrecord.get(1).getHourswork();}
    }while(i<monthlyrecord.size());
      
      System.out.println("Monthly Salary " + monthlySalary);
      }
}
   