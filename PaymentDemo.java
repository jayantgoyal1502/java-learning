// abstract class Payment{
//     double amount;
//     Payment(double amount){
//         this.amount = amount;
//     }
//     abstract void processPayment();

//     void displayAmount(){
//         System.out.println("Amount : "+ amount);
//     }

// }

interface Payment{
    int MAX_LIMIT = 100000;
    abstract void processPayment();
    default void showReceipt(){
        System.out.println("Receipt generated successfuly");
    }
    static void paymentInfo(){
        System.out.println("Secure Payment System");
    }
}

class UPIPayment implements Payment{
    String upiId;
    UPIPayment(double amount,String upiId){
        //super(amount);
        this.upiId = upiId;
    }
    @Override
    public void processPayment(){
        System.out.println("Payment processed through UPI");
        System.out.println("UPI ID : " + upiId);
    }
}

class CardPayment implements Payment{
    String cardNumber;
    CardPayment(double amount,String cardNumber){
        //super(amount);
        this.cardNumber = cardNumber;
    }
    @Override
    public void processPayment(){
        System.out.println("Payment processed through Card");
        System.out.println("Card Number : "+ cardNumber);
    }

}

public class PaymentDemo{
    public static void main(String[] args){
        Payment p1 = new UPIPayment(1500, "jayant@okicici");
        Payment p2 = new CardPayment(2500, "1234567890123456");

        //p1.displayAmount();
        p1.processPayment();
        p1.showReceipt();
        System.out.println(" ");
        //p2.displayAmount();
        p2.processPayment();
        p2.showReceipt();

        Payment.paymentInfo();
        System.out.println(Payment.MAX_LIMIT);
    }
}