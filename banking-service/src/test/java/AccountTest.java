import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.skypay.banking.helpers.DateProvider;
import com.skypay.banking.models.Account;

public class AccountTest {

    private Account createAccount(){
        return new Account(new DateProvider());
    }
    
  @Test
  void shouldHandleDepositsAndWithdrawalsCorrectly(){
    Account account = createAccount();

    account.deposit(1000);
    account.deposit(2000);
    account.withdraw(500);

    account.printStatement();
  }

  @Test 
  void shouldRejectNegativeAmount(){
    Account account = createAccount();

    assertThrows(IllegalArgumentException.class,()-> account.deposit(-100));
    assertThrows(IllegalArgumentException.class,()-> account.withdraw(-100));
  }

  @Test
  void shouldRejectWithdrawWhenInsufficientBalance(){
    Account account = createAccount();

    account.deposit(500);

    assertThrows(IllegalArgumentException.class, ()->account.withdraw(1000));
  }
}
