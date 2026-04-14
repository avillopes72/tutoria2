package companycarelectry;

import java.util.Scanner;

public class CompanyCarElectry {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner read = new Scanner(System.in);
        byte ind=0;
        int n = 20;//numero de posicionde lits en general
        do {            
            System.out.println("-------System de CompanyCarElectry---- ");
            System.out.println("""
                           Register input:->1
                           Create Objet Evidence:->2
                           Show information:->3
                           Assign Vehicle:->4
                           Update Date:->5
                           Search:->6
                           Choose the option correct: """);
            int option = read.nextInt();
            switch (option) {
                case 1:
                    read.nextLine();
                    System.out.println("----Option---");
                    System.out.println("""        
                                   Driver:->1
                                   Vehicle:->2
                                   Route:->3
                                   """);
                    int option2 = read.nextInt();
                    switch (option2) {
                        case 1:
                            read.nextLine();
                            //conductor
                            Driver[] objDriver;
                            objDriver = new Driver[n];
                            objDriver[0] = new Driver("condutor1");
                            System.out.println("write 1 for back or charc for exit");
                            ind = read.nextByte();
                            if (ind == 1) {
                                ind = 1;
                            } else {
                                ind = 2;
                                System.out.println("not validate");
                            }
                            read.nextLine();
                            break;
                        case 2:
                            //vehiculoo
                            Vehicle[] objVehicle;
                            objVehicle = new Vehicle[n];
                            objVehicle[0] = new Vehicle("vehiculoregs");
                            System.out.println("write 1 for back or 2 for exit");
                            ind = read.nextByte();
                            if (ind == 1) {
                                ind = 1;
                            } else {
                                ind = 2;
                                System.out.println("not validate");
                            }
                            read.nextLine();
                        case 3:

                            break;
                        default:
                            throw new AssertionError();
                    }
                    break;
                case 2:

                    break;
                case 3:

                    break;
                case 4:

                    break;
                case 5:

                    break;
                case 6:

                    break;
                default:
                    throw new AssertionError();
            }
        } while (ind == 1);
    }

}
