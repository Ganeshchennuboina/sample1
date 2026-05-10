package com.Abstract;
 abstract class Payment {
	 
	 
 
 public abstract void processpayment();
  public abstract void validateTransaction();
	// TODO Auto-generated method stub
	
}
  
   class creditcardpayment extends Payment{
	 String cardnumber;
	String  expiryDate;
	String cvv;
	 public creditcardpayment(String cardnumber, String expiryDate,String cvv) {
		 this.cardnumber=cardnumber;
		 this.expiryDate=expiryDate;
		 this.cvv=cvv;
	 }
	 @Override
	 public void processpayment() {
		 System.out.println("Processing credit card payment");
	 }
	 @Override
	 public void  validateTransaction() {
		 System.out.println("Validating card number, expiry, and CVV.");
		 
		 
	 }
	 void generateTransactionId() {
		 System.out.println("Generated transaction ID: 123456789");
	 }
	 
	 
 }
   class  UPIPayment extends Payment {
	   String upid;
	   String phonenumber;
	 public  UPIPayment(String upid,String phonenumber ) {
		 this.upid=upid;
		 this.phonenumber=phonenumber;
	 }
	 @Override
	 public void processpayment() {
		 System.out.println( "Processing UPI payment.");
	 }
	 @Override
	 public void validateTransaction() {
		 System.out.println("Validating UPI ID and phone number.");
	 }
	 void generateTransactionId() {
		 System.out.println("Generated transaction ID: 987654321");
		 
	 }
	 
	   
   }
  class PayoPalpayment extends Payment{
	   String email;
	   String authToken;
	   public PayoPalpayment(String email,String authToken) {
		   this.email=email;
		   this.authToken=authToken;
	   }
	   @Override
	   public void processpayment() {
		   System.out.println("Processing PayPal payment.");
		// TODO Auto-generated method stub
		
	   }
	   @Override
	   public void validateTransaction() {
		   System.out.println("Validating email and authentication");
		// TODO Auto-generated method stub
		
	   }
	   public void  generateTransactionId() {
		   
		   System.out.println("Generated transaction ID: 543216789");
		   }
	   }
   
 
   
   


public class Example3 {

	public static void main(String[] args) {
		creditcardpayment obj = new creditcardpayment( "1234567890123456", "12/25", "123");
		obj.processpayment();
		obj.validateTransaction();
		obj.generateTransactionId();
		UPIPayment obj1 = new UPIPayment("user@upi", "1234567890");
		obj1.processpayment();
		obj1.validateTransaction();
		obj1.generateTransactionId();
		PayoPalpayment obj2 = new PayoPalpayment("user@example.com", "abc123");
		obj2.processpayment();
		obj2.validateTransaction();
		obj2.generateTransactionId();
		
		
		
		
		
	}

	

}







