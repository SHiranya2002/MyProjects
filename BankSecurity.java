final class BankSecurity {
    private final String Bank_Name = "AC International Bank";
    private String customerName;
    private String accountNumber;

    BankSecurity(String customerName, String accountNumber) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }
    public String getAccountNumber() {
        return accountNumber;
    }

    public final void displaySecurityMessage() {
        System.out.println("Secure Banking Access Enabled");

    }

    public static void main (String[] args) {
        BankSecurity bank = new BankSecurity( "Nimal Perera", "ACC1001");
        System.out.println("Bank Name: " + bank.Bank_Name);
        System.out.println("Customer Name: " + bank.getCustomerName());
        System.out.println("Account Number: " + bank.getAccountNumber());
        bank.displaySecurityMessage();
    }
}
