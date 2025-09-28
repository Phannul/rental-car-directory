import java.util.Scanner;

public class RentalCarCalculator {
    public static void main(String[] args) {

    }
    static void inquiryQuestions(Scanner inquirySCanner){
        Scanner inquiryScanner = new Scanner(System.in);
        System.out.println("Hello! Welcome to Hood Rentals, How can I help you today? ");
        String Input = inquirySCanner.nextLine();

        System.out.println("Perfect! What's a good pick up date for you?");
        Input = inquirySCanner.nextLine();
        double date = Double.parseDouble(Input);

        System.out.println("For how many days would you like to rent it?");
        Input = inquirySCanner.nextLine();
        double daysRented = Double.parseDouble(Input);

        System.out.println("Do you want an electronic toll tag? (yes/no");
        String tollTagInput = inquirySCanner.nextLine();

        System.out.println("Do you want a GPS included? (yes/no)");
        String gpsInput = inquirySCanner.nextLine();

        System.out.println("would like to drive stress free with our road side assistance? (yes/no)");
        String roadSideAssistanceInput = inquirySCanner.nextLine();

        System.out.println("If you don't mind me asking, how old are you?");
        Input = inquirySCanner.nextLine();
        double age = Double.parseDouble(Input);
        priceCalculator();
    }
    static void priceCalculator (double daysRented, String tollTagInput, String gpsInput, String roadSideAssistanceInput, double age) {
        double basicCarRental = 29.99;
        double tollTagFee = 3.95;
        double gpsFee = 2.95;
        double roadSideAssistanceFee = 3.95;
        double withTollTag = basicCarRental + 3.95;
        double withGps = basicCarRental + 2.95;
        if (tollTagInput.equals("yes") && gpsInput.equals("yes") && roadSideAssistanceInput.equals("yes") && age <=){
            System.out.println(basicCarRental + 3.95);

        }
    }
}
