abstract class Payment{
    private double amount;
    Payment( double amount){
        this.amount = amount;
    }
    abstract void processPayment();
    void displayAmount(){
        System.out.println("Amount : "+ amount);
    }
}

interface Refundable{
    void refund();
}

interface ReceiptGenerator{
    void generateReceipt();
}

class UPIPayment extends Payment implements Refundable, ReceiptGenerator{
    UPIPayment(double amount){
        super(amount);
    }
    @Override
    void processPayment(){
        System.out.println("Processing UPI Payment...");
    }
    public void refund(){
        System.out.println("UPI refund initiated...");
    }
    public void generateReceipt(){
        System.out.println("UPI receipt generated...");
    }
}

class CardPayment extends Payment implements ReceiptGenerator{
    CardPayment(double amount){
        super(amount);
    }
    @Override
    void processPayment(){
        System.out.println("Processing Card Payment...");
    }
    public void generateReceipt(){
        System.out.println("Card receipt generated...");
    }
}

public class PaymentProcessingSystem{
    public static void main(String[] args){
        UPIPayment p1 = new UPIPayment(1500);
        CardPayment p2 = new CardPayment(2500);
        p1.processPayment();
        p1.displayAmount();
        p1.refund();
        p1.generateReceipt();
        System.out.println(" ");
        p2.processPayment();
        p2.displayAmount();
        p2.generateReceipt();
    }
}