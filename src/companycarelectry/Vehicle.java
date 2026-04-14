
package companycarelectry;

import java.util.Scanner;

public class Vehicle {
    
    //atributo
    public int internalCode;//coidgo interno
    public String licensePlate;//placa 
    public String brand; //marca
    public int maxLoadCapacity;//maxima capacidad de carga
    public int batteryLevel;// nivel de bateria
    public Status operatingCondition;//condiciooperativa con dos estados
    
    // construtor
    public Vehicle() {
    }

    public Vehicle(int internalCode, String licensePlate, String brand, int maxLoadCapacity, int batteryLevel) {
        this.internalCode = internalCode;
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.maxLoadCapacity = maxLoadCapacity;
        this.batteryLevel = batteryLevel;
    }
    public Vehicle(String arg) {
        Scanner read=new Scanner(System.in);
        System.out.println("internalCode");
        this.internalCode = read.nextInt();
        read.nextLine();
        System.out.println("licensePlate");
        this.licensePlate = read.nextLine();
        System.out.println("brand");
        this.brand = read.nextLine();
        System.out.println("maxLoadCapacity");
        this.maxLoadCapacity = read.nextInt();
        read.nextLine();
        System.out.println("batteryLevel");
        this.batteryLevel = read.nextInt();
        read.nextLine();
    }
    public boolean available(){
        if(this.batteryLevel>0&&operatingCondition==Status.InOperation){
            return true;
        }
        return false;
    }
    public void updateBattery(int nevel){
            this.batteryLevel=nevel;
        
    }
    public void stactusChange(Status status){
        
        this.operatingCondition=status;
                
    }
}
