
import java.util.Random;
import java.util.Scanner;

public class OTPAuthentication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int otp = 100000 + random.nextInt(900000);

        System.out.println("===== OTP AUTHENTICATION SYSTEM =====");
        System.out.println("Your OTP is: " + otp);

        System.out.print("Enter your OTP: ");
        int userOTP = sc.nextInt();

        if (userOTP == otp) {
            System.out.println("Login Successful!");
            System.out.println("OTP Verified Successfully.");
        } else {
            System.out.println("Invalid OTP!");
            System.out.println("Authentication Failed.");
        }

        sc.close();
    }
}
