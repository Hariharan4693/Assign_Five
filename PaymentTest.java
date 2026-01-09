package index;

interface Payment {
    void pay();
}

class CreditCardPayment implements Payment {
  
    public void pay() {
        System.out.println("Payment done using Credit Card");
    }
}

class UPIPayment implements Payment {
  
    public void pay() {
        System.out.println("Payment done using UPI");
    }
}

public class PaymentTest {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        p1.pay();

        Payment p2 = new UPIPayment();
        p2.pay();
    }
}
