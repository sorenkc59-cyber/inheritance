package week9;


/**
 * Write a description of class Permanent_Employee here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class Permanent_Employee extends Employees
{

    private double allowances;

   
    public Permanent_Employee(int employeeId, String name, double basicSalary, double allowances) {
        super(employeeId, name, basicSalary); 
        this.allowances = allowances;
    }

    
    @Override
    public void displayEmployee() {
        super.displayEmployee(); 
        System.out.println("Allowances: " + this.allowances);
        System.out.println("Total Salary: " + (getbasicSalary() + allowances + calculateBonus()));
    }
}
    
