public class BankTransferService implements PaymentGateway{

    public Payment sendAmount(Payment payment) {
        System.out.println("User using PaymentType: " + payment.getPaymentType());
        return payment;
    }
}
