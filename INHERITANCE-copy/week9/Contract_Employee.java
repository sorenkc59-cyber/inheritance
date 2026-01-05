package week9;


/**
 * Write a description of class Contract_Employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

class Contract_Employee extends Employees {
    private int workingDays;
    private double dailyRate;

    public Contract_Employee(int employeeId, String name, double dailyRate, int workingDays) {
        super(employeeId, name, (dailyRate * workingDays));
        this.dailyRate = dailyRate;
        this.workingDays = workingDays;
    }

   
    @Override
    public void displayEmployee() {
        super.displayEmployee(); 
        System.out.println("Daily Rate: $" + this.dailyRate);
        System.out.println("Working Days: " + this.workingDays);
        System.out.println("Total Pay (including bonus): $" + (getbasicSalary() + calculateBonus()));
    }
}
    

