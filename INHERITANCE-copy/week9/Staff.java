package week9;


/**
 * Write a description of class Staff here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Staff extends Person {

    int workingHours;
    double ratePerHour;

    public Staff(int id, String name,
                 int workingHours, double ratePerHour) {
        super(id, name, 0); // Staff salary is hourly-based
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }

    public double calculateSalary() {
        return workingHours * ratePerHour;
    }
}
