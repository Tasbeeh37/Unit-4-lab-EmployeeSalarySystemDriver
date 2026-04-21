/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeesalarysystemdriver;

/**
 *
 * @author ABC
 */
public class SalariedTutors extends FullTimeStaff{
   private boolean masterHour;
   private boolean phdHolder;
private double addition;
    public SalariedTutors(boolean masterHour, boolean phdHolder, double annualSalary, int ID, String name, String address, String phone) {
        super(annualSalary, ID, name, address, phone);
        this.masterHour = masterHour;
        this.phdHolder = phdHolder;
    }

    public SalariedTutors(boolean masterHour, boolean phdHolder, double annualSalary) {
        super(annualSalary);
        this.masterHour = masterHour;
        this.phdHolder = phdHolder;
    }

    public boolean isMasterHour() {
        return masterHour;
    }

    public boolean isPhdHolder() {
        return phdHolder;
    }

    public void setMasterHour(boolean masterHour) {
        this.masterHour = masterHour;
    }

    public void setPhdHolder(boolean phdHolder) {
        this.phdHolder = phdHolder;
    }
    
    
    @Override
   public void calcMonthlySalary(){
       double monthlysalary = getAnnualSalary()/12;
       double addition =0.0;
       double monthlytotal = 0.0;
       
       if (phdHolder == true){
           addition = monthlysalary * 0.1;
       }else if (phdHolder == false && masterHour == true){
            addition = monthlysalary * 0.05;

       }
       
       monthlytotal = monthlytotal +addition;
       
        System.out.println("Monthly Salary "+ monthlytotal);
    } 
    
    
}
