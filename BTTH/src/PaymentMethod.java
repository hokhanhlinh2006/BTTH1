public abstract class PaymentMethod {
    protected String accountName;
    protected String paymentId;

    public PaymentMethod(String accountName, String paymentId) {
        this.accountName = accountName;
        this.paymentId = paymentId;
    }

    // Phương thức trừu tượng kiểm tra thông tin
    public abstract void validate();
}
