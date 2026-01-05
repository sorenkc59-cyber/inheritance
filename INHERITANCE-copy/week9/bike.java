package week9;
/**
 * Write a description of class car here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
class bike extends Vehicle

    
    

{
     boolean hasGear;

   
    public bike(int vehicleId, String brand, double basePrice, boolean hasGear)
    {
        super(vehicleId, brand, basePrice);
        this.hasGear = hasGear;
    }


    public void displayBikeInfo()
    {
        super.displayVehicleInfo();
        System.out.println("Has Gear: " + hasGear);
        System.out.println("Tax: " + super.calculateTax());
    }
}


    
    
               
    
