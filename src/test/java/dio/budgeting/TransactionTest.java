package dio.budgeting;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TransactionTest {

    @Test
    void shouldRejectNullCategory(){

        assertThrows(NullPointerException.class,() -> new Transaction("Alimentação",1000L,null));

    }
    @Test
    void shouldRejectNullDescription(){
         assertThrows(IllegalArgumentException.class, () -> new Transaction(null,1000L, Category.AUTO));
    }
    @Test
    void shouldRejectDescriptionExceedingMaxLength(){

        String description= "a".repeat(256);

        assertThrows(IllegalArgumentException.class, () -> new Transaction(description, 1000L, Category.PHARMA));
    }
    @Test
    void shouldAcceptDescriptionWithMaxLength(){
        String description = "a".repeat(255);

        Transaction transaction= new Transaction(description, 1000L, Category.GROCERIES);

        assertEquals(255, transaction.getDescription().length());

    }

    @Test
    void shouldRejectZeroOrNegativeAmount(){

        assertAll(

                () -> assertThrows(IllegalArgumentException.class, () -> new Transaction("Almoço",0L,Category.GROCERIES)),
                () -> assertThrows(IllegalArgumentException.class, () -> new Transaction("Almoço", -500L, Category.GROCERIES))
        );
    }
    @Test
    void shouldRejectBlankOrEmptyDescription(){

        assertAll(

                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction("",1000L,Category.GROCERIES)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction("  \r \t",5000L, Category.GROCERIES))
        );


    }

    @Test
    void shouldCreateTransactionWhenFieldsAreValid(){
        Transaction transaction = new Transaction("  Compra no mercado ", 15000L, Category.GROCERIES);

        assertNotNull(transaction.getId());
        assertEquals("Compra no mercado", transaction.getDescription());
        assertEquals(15000L, transaction.getAmount());
        assertEquals(Category.GROCERIES, transaction.getCategory());
    }
}
