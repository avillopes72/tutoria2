package companycarelectry;

import java.util.Scanner;

public class Driver {

    //atrributoss
    public String names; // nombre
    public String lastname;    //apellidos
    public int identificationNumber;// cedula   
    public int licenseNumber; //numero de licencia
    public int yearsExperince;//años experiancia
    public String availability;// estado

    // contructor
    public Driver(String names, String lastname, int identificationNumber, int licenseNumber, int yearsExperince, String state) {
        this.names = names;
        this.lastname = lastname;
        this.identificationNumber = identificationNumber;
        this.licenseNumber = licenseNumber;
        this.yearsExperince = yearsExperince;
        this.availability = state;
    }

    public Driver(String arg) {
        Scanner read = new Scanner(System.in);
        System.out.println("Name:");
        this.names = read.nextLine();
        System.out.println("Last Name:");
        this.lastname = read.nextLine();
        System.out.println("IdentificationNumber:");
        this.identificationNumber = read.nextInt();
        read.nextLine();
        System.out.println("LicenseNumber:");
        this.licenseNumber = read.nextInt();
        System.out.println("YearsExperince:");
        this.yearsExperince = read.nextInt();
        read.nextLine();
        String status;
        do {
            System.out.println("Sstate: OFF-or-InOperation");
            status = read.nextLine();
            if (status.equalsIgnoreCase("InOperation")) {
                this.availability = "InOperation";
            } else if (status.equalsIgnoreCase("OFF")) {
                this.availability= "OFF";
            } else {
                status = "error invALIDATE";
                System.out.println(status);
            }
        } while (status.equalsIgnoreCase("error invALIDATE"));
    }

    //mostrtar daotas de conduc
    public String viewDriver() {
        return "Name: " + this.names + "\n" + "Last name: "
                + this.lastname + "\n" + "Id Number: "
                + this.identificationNumber + "\n" + "License Number: "
                + this.licenseNumber + "\n" + "Years Experince: "
                + this.yearsExperince + "\n" + " Status: "
                + this.availability;
    }

}
