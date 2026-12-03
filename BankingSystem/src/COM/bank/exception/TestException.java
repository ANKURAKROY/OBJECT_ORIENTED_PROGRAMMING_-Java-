
import com.bank.exception.InsufficientFundsException;

public class TestException {

    public static void main(String[] args) {

        try {
            throw new InsufficientFundsException(
                "Insufficient bank balance!"
            );
        }
        catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Program executed successfully.");
    }
}

