import java.util.Scanner;

public class Cinema {
    int [] seat = new int[10];
    String [] name = new String[10];
    void book ( int seat , String name)
    {
        if(seat>9 || 0>seat )
        {
            System.out.println("Invalid Seat Number");
            return;
        }
        if(this.seat[seat]==1)
        {
        System.out.println("That seat is already booked, pls try another seat");
                
        }            
        if(this.name[seat] == null )
        {    
            this.name[seat]= name;
            this.seat[seat]= 1;
            System.out.println("Seat booked, pls remember booking name for cancellations verification purpose");
                
        }

    }
    void cancel (int seat)
    {
        if(this.name[seat]!= null )
        {
            System.out.println("Enter seat booking name: ");
            Scanner sc = new Scanner(System.in);
            String verificationName = sc.next();
            if (this.seat[seat]==1 && verificationName.equals(name[seat]))
            {
                System.out.println("Seat canceled");
                this.seat[seat]=0;
                this.name[seat]="null";

            }
            else if (this.name[seat] == null) 
            {
                System.out.println("That seat is not booked yet");
            }
            else
                System.out.println("Invalid name");
            sc.close();
            
        }
        else
            System.out.println("'This seat is not booked yet ");
    }
    // void show()
    // {
        
    //     System.out.println("Enter name: ");
    //     Scanner sc = new Scanner(System.in);
    //     String verificatioString = sc.next();
    //     System.out.println("Enter seat number: ");
    //     Scanner sc2 = new Scanner(System.in);
    //     int i = sc2.nextInt();
        
    //     if(this.name[i].equals(sc))
    //     {   
    //         for( int j=0;j<10;j++)
    //         {
    //             System.out.println("Name: "+this.name[i]);
    //             System.out.println("Seat number: "+ this.seat[i]);
    //         }
    //     }
        
    

    //}
    void show()
    {
        for (int i=0;i<10;i++)
        {
            if(this.seat[i] == 0)
            {
                System.out.print(" "+i);
            }
            else if (this.seat[i] == 1)
                System.out.print(" ");
        }
    }
    public static void main(String[] args) 
    {   
        Cinema operationsCinema = new Cinema();
        System.out.println("What would you like to do");
        boolean loop= true;
        while(loop != false)
        {   int passSeat;
            String passName;
            Scanner sc = new Scanner(System.in);
            System.out.println("BOOK : CANCEL : SHOW : EXIT");
            String operation = sc.next();
            if(operation.equals("EXIT"))
                loop=false;
            switch (operation) {
                case"BOOK" :
                    operationsCinema.show();
                    System.out.println("Enter seat number: ");
                    passSeat = sc.nextInt();
                    System.out.println("Enter name: ");
                    passName = sc.next();
                    break;
                case"CANCEL" :
                    System.out.println("Enter seat number: ");
                    passSeat=sc.nextInt();
                    operationsCinema.cancel(passSeat);
                    break;
                case"SHOW":
                    operationsCinema.show();
                    break;
            
                default:
                    break;
            }
        }
    }
    
}
