/*
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
"Title: Payment Statistics Calculator						
						
Scenario:						
You are asked to implement a small Java program that processes a list of Payment objects.
 Each payment has:						
- `id` (String)						
- `amount` (double)						
- `currency` (String)						
- `status` (enum: `PENDING`, `SUCCESS`, `FAILED`)						
						
Requirements:						
1. Create the `Payment` class with proper encapsulation and `toString()`.						
2. Implement a `PaymentProcessor` class with methods to:						
- Add a new payment.						
- Retrieve all payments.						
- Retrieve payments filtered by status.						
- Calculate statistics:						
- Total number of payments.						
- Total amount of successful payments.						
- Average amount of successful payments.						
3. Demonstrate usage in a `main()` method:						
- Create a few sample payments.						
- Process them.						
- Print statistics.						
4. Bonus (if time allows):						
- Sort payments by amount (descending).						
- Use Java Streams to implement filtering and statistics.						
- Add a simple concurrency simulation: process payments in parallel using `CompletableFuture` or `parallelStream()`.	"
 */


/*
step1 - create enum for paymnets
step 2 creat payment class
step3 - payment process
step 4 - implement main()

*/

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;



enum PaymentStatus{
    PENDING, SUCCESS, FAILED
}

class Payment {
    private String id;
    private double amount;
    private String currency;
    private PaymentStatus status;


    public Payment(String id, double amount, String currency, PaymentStatus status) {
        this.id = id;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public double getAmout() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id='" + id + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", status=" + status +
                '}';
    }


}

class PaymentProcessor{
    private List<Payment> payments = new ArrayList();

    //Add a new payment.
    public void addPayment(Payment payment){
        payments.add(payment);
    }

    //Retrieve all payments
    public List<Payment> getAllPayments(){
        return payments;
    }

    //Retrieve payments filtered by status.	
    public List<Payment> getPaymentsByStatus(PaymentStatus status){
        return payments.stream().filter(p -> p.getStatus() == status).collect(Collectors.toList());
    }

    //Total number of payments.
    public int getTotalPayments(){
        return payments.size();
    }

    //Total amount of successful payments.	
    public double getTotalSuccessfulPayments(){
        return payments.stream().filter(p -> p.getStatus() == PaymentStatus.SUCCESS).mapToDouble(p -> p.getAmout()).sum();
    }
    
    //Average amount of successful payments.
    public double getAverageAmountOfSuccesfulPayments(){
        List<Payment> successfulPayments = getPaymentsByStatus(PaymentStatus.SUCCESS);
        return successfulPayments.stream().mapToDouble(p -> p.getAmout()).average().orElse(0.0);
    }


    //Sort payments by amount
    public List<Payment> getPaymentsSortedByAmount(){
        return payments.stream().sorted((p1, p2) -> Double.compare(p2.getAmout(), p1.getAmout())).collect(Collectors.toList());
    }

    //Parallell
    public void processPaymentInParallel(){
        System.out.println("\nProcessing payments in parallel...\n");

        payments.parallelStream().forEach(payment -> {
            System.out.println("Processing payment: " + payment.getId() + " with amount: " + payment.getAmout());
            try {
                Thread.sleep(500); // Simulate some processing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Finished processing payment: " + payment.getId());
        });
    }

}

public class Main {
    public static void main(String[] args) {
        
        //Create processor
        PaymentProcessor processor = new PaymentProcessor();
        
        //Create sample payments
        Payment payment1 = new Payment("P001", 100.0, "USD", PaymentStatus.SUCCESS);
        Payment payment2 = new Payment("P002", 200.0, "EUR", PaymentStatus.PENDING);
        Payment payment3 = new Payment("P003", 150.0, "USD", PaymentStatus.FAILED);
        Payment payment4 = new Payment("P004", 150.0, "USD", PaymentStatus.SUCCESS);

        processor.addPayment(payment1);
        processor.addPayment(payment2);
        processor.addPayment(payment3);
        processor.addPayment(payment4);


        //Print all payments
        System.out.println("--- All Payment---\n");
        processor.getAllPayments().forEach(System.out::println);

        //Print the Success Payments
        System.out.println("\n--- Successful Payments ---\n");
        processor.getPaymentsByStatus(PaymentStatus.SUCCESS).forEach(System.out::println);


        //Avg success payment
        System.out.println("\n--- Statistics ---\n");
        System.out.println("Total payments: " + processor.getTotalPayments()
         + "\nTotal amount of successful payments: "
          + processor.getTotalSuccessfulPayments() 
          +
                "\nAverage amount of successful payments: " + processor.getAverageAmountOfSuccesfulPayments()
        );

        //Sorted
        System.out.println("\n--- Sorted byt Amount--- \n");
        processor.getPaymentsSortedByAmount().forEach(System.out::println);

        //Parallell
        System.out.println("\n--- Paraleli--- \n");
        processor.processPaymentInParallel();
    }
}


