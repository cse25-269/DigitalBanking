
public class Main {

    public static void main(String[] args) {

        // Creating a customer
        Customer customer = new Customer();

        customer.setCustomerName("John Smith");
        customer.setCustomerID("C001");
        customer.setCompanyName("Smith Holdings");
        customer.setCustomerPhysicalAddress("Gaborone");
        customer.setCompanyAddress("CBD");

        // Creating different account types
        ChequeAccount cheque = new ChequeAccount(
            "CH001", 2000, "Gaborone");

        SavingsAccount savings = new SavingsAccount(
            "SA001", 5000, "Francistown");

        InvestmentAccount investment = new InvestmentAccount(
            "IN001", 10000, "Maun");

        // Adding accounts to customer
        customer.addAccount(cheque);
        customer.addAccount(savings);
        customer.addAccount(investment);

        // Displaying customer details
        System.out.println("CUSTOMER DETAILS");
        System.out.println("----------------------");

        System.out.println("Name: " + customer.getCustomerName());
        System.out.println("Customer ID: " + customer.getCustomerID());
        System.out.println("Company: " + customer.getCompanyName());

        // Displaying account details
        System.out.println("\nACCOUNT DETAILS");
        System.out.println("----------------------");

        for (Account account : customer.getAccounts()) {

            System.out.println("Account Number: "
                + account.getAccountNumber());

            System.out.println("Balance: "
                + account.getBalance());

            System.out.println("Branch: "
                + account.getBranch());

            System.out.println();
        }

        // Testing deposit
        System.out.println("DEPOSIT");
        cheque.deposit(500);

        // Testing withdrawal
        System.out.println("\nWITHDRAWAL");
        cheque.Withdraw(200);

        // Testing interest calculation
        System.out.println("\nINTEREST CALCULATION");

        System.out.println("Savings Interest: "
            + savings.calculateInterest());

        System.out.println("Investment Interest: "
            + investment.calculateInterest());

    }
}
