public class CreditCard extends PaymentMethod implements Payable {

    private String cardNumber;   // 16 chữ số
    private String cvv;
    private double creditLimit;

    public CreditCard(String accountName, String paymentId,
                      String cardNumber, String cvv, double creditLimit) {
        super(accountName, paymentId);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
        this.creditLimit = creditLimit;
    }

    @Override
    public void validate() {
        if (!cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Số thẻ phải gồm 16 chữ số");
        }
        if (creditLimit <= 0) {
            throw new IllegalArgumentException("Hạn mức không hợp lệ");
        }
        System.out.println("✔ Thẻ tín dụng hợp lệ");
    }

    @Override
    public void pay(double amount) {
        validate();
        if (amount > creditLimit) {
            System.out.println("❌ Vượt quá hạn mức tín dụng");
        } else {
            creditLimit -= amount;
            System.out.println("💳 Thanh toán " + amount +
                    " bằng thẻ tín dụng. Hạn mức còn lại: " + creditLimit);
        }
    }
}
