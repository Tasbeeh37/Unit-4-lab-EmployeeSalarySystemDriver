/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employeesalarysystemdriver;

/**
 *
 * @author ABC
 */
public class ParttimeMonthlyRecord {
    private int year;
    private int month;
    private  double hourswork;

    public ParttimeMonthlyRecord(int year, int month, double hourswork) {
        this.year = year;
        this.month = month;
        this.hourswork = hourswork;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public double getHourswork() {
        return hourswork;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public void setHourswork(double hourswork) {
        this.hourswork = hourswork;
    }
    
    
}
