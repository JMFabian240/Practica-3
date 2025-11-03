import java.util.Date;

public class Cuenta {
    private int id;
    private double balance;
    private double annualInterestRate;
    private Date dateCreated;

    public Cuenta(){
        this.id = 0;
        this.balance = 0;
    }
    public Cuenta(int id, double balance){
        this.id = id;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public double getBalance() {
        return balance;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setAnnualInterestRate(double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    public double getMonthInterestRate(double annualInterestRate){
        annualInterestRate /= 12;
        annualInterestRate /= 100;
        return annualInterestRate;
    }
    public  double getMonthInterest(double balance, double annualInterestRate) {
        annualInterestRate = getMonthInterestRate(annualInterestRate);
        annualInterestRate *= balance;
        return annualInterestRate;
    }
    public void Withdraw(double Balance){

    }
    public void deposit (){
        
    }
}
