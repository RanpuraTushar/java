//q-10
// Write a program to create a custom exception InsufficientBalanceException. Throw it if withdrawal amount is greater than available balance.
package ass1;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

public class que_10 {

	public static void main(String[] args) {
		double balance = 1000, withdraw = 1500;

        try {
            if (withdraw > balance)
                throw new InsufficientBalanceException("Not enough balance!");
            else
                System.out.println("Withdraw successful");
        } catch (InsufficientBalanceException e) {
            System.out.println("Exception: " + e.getMessage());
        }
		
	}

}
