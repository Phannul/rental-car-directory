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

        System.out.println("Do you want an electronic toll tag? (yes/no");
        Input = inquirySCanner.nextLine();

        System.out.println("Do you want a GPS included? (yes/no)");
        Input = inquirySCanner.nextLine();

        System.out.println("would like to drive stress free with our road side assistance? (yes/no)");
        Input = inquirySCanner.nextLine();

        System.out.println("If you don't mind me asking, how old are you?");
        Input = inquirySCanner.nextLine();
        double age = Double.parseDouble(Input);
    }
    static void priceCalculator
}
