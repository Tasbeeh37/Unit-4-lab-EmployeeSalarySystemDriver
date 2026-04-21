/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeesalarysystemdriver;

/**
 *
 * @author ABC
 */
public class FullTimeStaff extends Employee {

    private double annualSalary;

    public FullTimeStaff(double annualSalary, int ID, String name, String address, String phone) {
        super(ID, name, address, phone);
        this.annualSalary = annualSalary;
    }

    public FullTimeStaff(double annualSalary) {
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        this.annualSalary = annualSalary;
    }
    

    @Override
    public void calcMonthlySalary() {
        System.out.println("Monthly Salary: " + annualSalary / 12);
    }

}
