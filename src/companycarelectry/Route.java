
package companycarelectry;

public class Route {
    //atributod
    public int date;// fecha
    public String deliveryArea;////zona de entrgga
    public boolean distanceTravel;//distancia Recodrri
    public int numberPackeges;//paqetes transportados   
    public int estimadedTim; //tiempo de viaje
    
        // constru

    
    
    public Route(int date, String deliveryArea, boolean distanceTravel, int numberPackeges, int estimadedTim) {
        this.date = date;
        this.deliveryArea = deliveryArea;
        this.distanceTravel = distanceTravel;
        this.numberPackeges = numberPackeges;
        this.estimadedTim = estimadedTim;
    }
    public void showResult(){
        System.out.println("Date: "+this.date+"\n" +
        "Delivery: "+this.deliveryArea+"\n"+
        "Distance: "+this.distanceTravel+"\n"+
        "Number Pack: "+this.numberPackeges +"\n"+
        "Time: "+this.estimadedTim );
    }
}
