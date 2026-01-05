package week9;


/**
 * Write a description of class Employees here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Employees
{
    int employeeId;
    String name;
    double basicSalary;
    
    public Employees(int employeeID, String name, double basicSalary){
        this.employeeId=employeeId;
        this.name=name;
        this.basicSalary=basicSalary;
    }
       public double calculateBonus(){
            return this.basicSalary*0.10;
            
        }
        public void displayEmployee(){
            System.out.println("ID:"+ this.employeeId);
            System.out.println("Name:"+ this.name);
            System.out.println("basicSalary:"+ this.basicSalary);
            System.out.println("bonus:"+ this.calculateBonus());
            
        }
        
            public int getemployeeId(){
                return employeeId;
                
            }
            public String getname(){
                return name;
                
            }
            public double getbasicSalary(){
                return basicSalary;
            }
        }
            
            
            
            
        
    
        
    
    
