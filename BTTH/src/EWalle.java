public class EWalle {
    public class EWallet extends PaymentMethod implements Payable {

        private String phoneNumber;
        private double balance;

        public EWallet(String accountName, String paymentId,
                       String phoneNumber, double balance) {
            super(accountName, paymentId);
            this.phoneNumber = phoneNumber;
            this.balance = balance;
        }

        @Override
        public void validate() {
            if (balance < 0) {
                throw new IllegalArgumentException("Số dư không hợp lệ");
            }
            System.out.println("✔ Ví điện tử hợp lệ");
        }

        @Override
        public void pay(double amount) {
            validate();
            if (amount > balance) {
                System.out.println("❌ Số dư ví không đủ");
            } else {
                balance -= amount;
                System.out.println("📱 Thanh toán " + amount +
                        " bằng ví điện tử. Số dư còn lại: " + balance);
            }
        }
    }

}
