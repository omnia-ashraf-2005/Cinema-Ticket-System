import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
char[][] seats=new char[5][6];
for(int i=0;i<seats.length;i++){
    for (int j=0;j<seats[i].length;j++){
        seats[i][j]='o';
    }
}
String[]movieName={ "superman","Avatar","Mineraft","Inside out","F1"};

        Scanner input=new Scanner(System.in);
        int choice;
        do{
            System.out.println("cinema ticket booking system");
            System.out.println("1.display seats");
            System.out.println("2.book seats");
            System.out.println("3.cancle booking");
            System.out.println("4. show all movies");
            System.out.println("5.show available and booked seats");
            System.out.println("0.Exit");
            System.out.print("enter your choice: ");
            choice= input.nextInt();
            switch (choice){
                case 1:
                    display(seats);
                    break;
                case 2:
                    System.out.println("book seats");
                    bookSeat(seats,input);
                    break;
                case 3:
                    System.out.println("cancle booking");
                    canceBooking(seats,input);
                    break;
                case 4:
                    System.out.println("show all movies");
                    showMovies(movieName);
                    break;
                case 5:
                    System.out.println("show seats statistics");
                    showStatistics(seats);
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }while (choice!=0);


        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
    }
   public static void display(char[][]seats){
        for(int i=0;i<seats.length;i++){
            for (int j=0;j<seats[i].length;j++){
                System.out.print(seats[i][j]+" ") ;
            }
            System.out.println();
        }
    }
   public static void bookSeat(char[][]seats,Scanner input){
        System.out.println("enter seat number");
        int seatnumber=input.nextInt();
        int row=seatnumber/10;
        int colum=seatnumber%10;
        if(row>5||row<1 ||colum<1 ||colum>6) {
            System.out.println("Invalid seat");
        }
        else if(seats[row-1][colum-1]=='x'){
            System.out.println("seat already booked");
        }
        else{
            seats[row-1][colum-1]='x';
            System.out.println("Booking successful!");
        }

    }
    public static void canceBooking(char[][]seats,Scanner input) {
        System.out.println("enter seat number");
        int seatnumber = input.nextInt();
        int row = seatnumber / 10;
        int colum = seatnumber % 10;
        if (row > 5 || row < 1 || colum < 1 || colum > 6) {
            System.out.println("Invalid seat");
        } else if (seats[row - 1][colum - 1] == 'o') {
            System.out.println("seat is not book");
        } else {
            seats[row - 1][colum - 1] = 'o';
            System.out.println("Booking canclled");
        }
    }
    public static void showMovies(String[] movieName){
        for(int i=0;i<movieName.length;i++){
            System.out.println((i+1)+"."+ movieName[i]);
        }

    }
    public static void showStatistics(char [][]seats){
        int available=0;
        int booked=0;
        for(int i=0;i< seats.length;i++){
            for(int j=0;j< seats[i].length;j++){
                if(seats[i][j]=='o'){
                    available++;
                } else if (seats[i][j]=='x') {
                    booked++;
                }
            }
        }
        System.out.println("Available seats: "+ available);
        System.out.println("Booked seats: "+ booked);
    }

}