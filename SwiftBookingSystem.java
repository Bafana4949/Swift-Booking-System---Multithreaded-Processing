/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swiftbookings;

import java.util.logging.Level;
import java.util.logging.Logger;

class SwiftBookingSystem {

 // Shared resources
    private static boolean isBookingValidated = false ;
    private static boolean isPaymentProcessed = false ;

    public static void main( String [] args ) {


    Thread bookingValidationThread = new BookingValidationThread ();
    Thread paymentProcessingThread = new PaymentProcessingThread ();
    Thread confirmationThread = new ConfirmationThread () ;

    bookingValidationThread.setPriority(Thread .MAX_PRIORITY) ;
    paymentProcessingThread.setPriority(Thread .NORM_PRIORITY) ;
    confirmationThread.setPriority(Thread .MIN_PRIORITY) ;

    bookingValidationThread.start();
    paymentProcessingThread.start();
    confirmationThread.start();
    }

    static class BookingValidationThread extends Thread {
        @Override
        public void run () {
            synchronized (SwiftBookingSystem . class ) {
            System.out.println(" Booking validation started. ") ;
            try {
                Thread.sleep(1000); 
            } catch ( InterruptedException e) {
                e.printStackTrace () ;
            }
            isBookingValidated = true ;
            System.out.println("Booking val id at io n completed .\n" ) ;
            SwiftBookingSystem.class.notifyAll();
            }
        }
    }

 
    static class PaymentProcessingThread extends Thread {
        @Override

        public void run () {
        
            synchronized (SwiftBookingSystem.class) {
                try {
                    while (!isBookingValidated) {  
                        System.out.println("Waiting for booking validation");
                        SwiftBookingSystem.class.wait();
                    }
                    System.out.println("Payment processing");
                    Thread.sleep(1000);
                    isPaymentProcessed=true;
                    System.out.println("Payment process completed\n");
                    SwiftBookingSystem.class.notifyAll();
                } catch (InterruptedException ex) {
                    Logger.getLogger(SwiftBookingSystem.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    static class ConfirmationThread extends Thread {
        @Override
        public void run () {
            synchronized (SwiftBookingSystem.class ) {
                try {
                    
                    while (!isPaymentProcessed ) {
                        System.out.println("Waiting f o r payment processing . . . ") ;
                        SwiftBookingSystem.class.wait () ; 
                    }
                    
                    System.out.println( "Sending confirmation . . . ") ;
                    Thread . sleep(1000); 
                    System.out.println( "Booking confirmed successfully" ) ;
                } catch ( InterruptedException e) {
                e . printStackTrace () ;
                }
            }
        }
    }
 }
