import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String CustomerName;
    private String CustomerID;
    private String CompanyName;
    private String CustomerPhysicalAddress;
    private String CompanyAddress;

    private List<Account> accounts = new ArrayList<Account>();

    public Customer() {
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String CustomerName) {
        this.CustomerName = CustomerName;
    }

    public String getCustomerID() {
        return CustomerID;
    }

    public void setCustomerID(String CustomerID) {
        this.CustomerID = CustomerID;
    }

    public String getCompanyName() {
        return CompanyName;
    }

    public void setCompanyName(String CompanyName) {
        this.CompanyName = CompanyName;
    }

    public String getCustomerPhysicalAddress() {
        return CustomerPhysicalAddress;
    }

    public void setCustomerPhysicalAddress(String CustomerPhysicalAddress) {
        this.CustomerPhysicalAddress = CustomerPhysicalAddress;
    }

    public String getCompanyAddress() {
        return CompanyAddress;
    }

    public void setCompanyAddress(String CompanyAddress) {
        this.CompanyAddress = CompanyAddress;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}
