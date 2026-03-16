import java.util.UUID;

public class PaymentService {

    Payment payment;
    public PaymentService(String accountNumber, String accountName, String bankName, double amount, String upiId, PaymentType paymentType) {
        this.payment= new Payment();
        payment.setId(UUID.randomUUID());
        payment.setAccountNumber(accountNumber);
        payment.setAccountName(accountName);
        payment.setBankName(bankName);
        payment.setAmount(amount);
        payment.setUpiId(upiId);
        payment.setPaymentType(paymentType);



    }

    public Payment makePayment() {

        PaymentGateway paymentGateway;
        switch(payment.getPaymentType())
        {
            case BankTransfer:
                paymentGateway = new BankTransferService();
                paymentGateway.sendAmount(payment);
                break;

            case UPI:
                paymentGateway = new UPIService();
                paymentGateway.sendAmount(payment);
                break;

            default:
                return null;

        }
        return payment;

    }


}
