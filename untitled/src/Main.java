import java.util.Scanner;
import java.util.UUID;

/**
 * Payment object chars-> accountant name,Amount sent,Bank name,Payment type(UPI,Bank transaction)
 * Code should maintainable and extendtable
 */
/// /TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        String accountNumber;
        String accountName;
        String bankName;
        double amount;
        String upiId;
        PaymentType paymentType;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter account number");
        accountNumber = sc.nextLine();
        System.out.println("Enter account name");
        accountName = sc.nextLine();
        System.out.println("Enter account bank name");
        bankName = sc.nextLine();
        System.out.println("Enter account amount");
        amount = sc.nextDouble();
        System.out.println("Enter upi id");
        upiId = sc.nextLine();
        System.out.println("Enter payment type");
        paymentType = PaymentType.valueOf(sc.next());

        PaymentService ps = new PaymentService(accountNumber, accountName, bankName, amount, upiId, paymentType);
        Payment payment = ps.makePayment();
        System.out.println("Your payment is " + payment);
    }


}
