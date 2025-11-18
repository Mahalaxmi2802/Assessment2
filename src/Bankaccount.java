public class Bankaccount {

        public String accountHolder = "Mahalaxmi";
        protected String bankName = "SBI Bank";
        String accountType = "Savings";
        private double balance = 50000.75;

        public void showHolder() {
            System.out.println("Account Holder: " + accountHolder);
        }

        protected void showBank() {
            System.out.println("Bank Name: " + bankName);
        }

        void showAccountType() {
            System.out.println("Account Type: " + accountType);
        }

        private void showBalance() {
            System.out.println("Balance: " + balance);
        }

    }

