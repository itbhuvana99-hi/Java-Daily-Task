class Passenger{
    private String passengerName;
    private int passengerWeight;
    private String passengerClass;
    

    public Passenger(String passengerName){
        this.passengerName=passengerName;
        this.passengerWeight=0;
        this.passengerClass= "";
        
    }

    public Passenger(String passengerName,int passengerWeight){
        this.passengerName=passengerName;
        this.passengerWeight=passengerWeight;
        this.passengerClass= "";
        
    }

    public Passenger(String passengerName,int passengerWeight,String passengerClass){
        this.passengerName=passengerName;
        this.passengerWeight=passengerWeight;
        this.passengerClass=passengerClass;
        
    
    if(passengerWeight==15){
        System.out.println("Free for Economic");
    }
    else if(passengerWeight>=15){
        System.out.println(passengerWeight*200 +"for Economic");
    }
    else if(passengerWeight==25){
        System.out.println("Free for Business");
    }
    else if(passengerWeight>=25){
        System.out.println(passengerWeight*100 +"for Business Class");
    }
    else{
        System.out.println("Invalid Weight");
    }
    }
    

    void displayDetails(){
        System.out.println("PassengerName : " +passengerName);
        System.out.println("PassengerWeight : " +passengerWeight);
        System.out.println("PassengerClass : " +passengerClass);
        
    }
}

    public class FlightBooking{
        public static void main(String[] args){
            Passenger psg1=new Passenger("Arun");
            psg1.displayDetails();
            Passenger psg2=new Passenger("Meera",15);
            psg2.displayDetails();
            Passenger psg3=new Passenger("Ravi",16,"Economic");
            psg3.displayDetails();

        }
    }
 
