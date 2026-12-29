package dio.budgeting;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class TransactionTest {

    private final LocalDate transactionDate = LocalDate.of(2026, 12, 27);

    @Test
    void shouldRejectNullCategory(){

        assertThrows(NullPointerException.class,() -> new Transaction("Alimentação",1000L,null,transactionDate));

    }
    @Test
    void shouldRejectNullDescription(){
         assertThrows(IllegalArgumentException.class, () -> new Transaction(null,1000L, Category.AUTO,transactionDate));
    }
    @Test
    void shouldRejectDescriptionExceedingMaxLength(){

        String description= "a".repeat(256);

        assertThrows(IllegalArgumentException.class, () -> new Transaction(description, 1000L, Category.PHARMA,transactionDate));
    }
    @Test
    void shouldAcceptDescriptionWithMaxLength(){
        String description = "a".repeat(255);

        Transaction transaction= new Transaction(description, 1000L, Category.GROCERIES,transactionDate);

        assertEquals(255, transaction.getDescription().length());

    }

    @Test
    void shouldRejectZeroOrNegativeAmount(){

        assertAll(

                () -> assertThrows(IllegalArgumentException.class, () -> new Transaction("Almoço",0L,Category.GROCERIES,transactionDate)),
                () -> assertThrows(IllegalArgumentException.class, () -> new Transaction("Almoço", -500L, Category.GROCERIES,transactionDate))
        );
    }
    @Test
    void shouldRejectBlankOrEmptyDescription(){

        assertAll(

                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction("",1000L,Category.GROCERIES,transactionDate)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new Transaction("  \r \t",5000L, Category.GROCERIES,transactionDate))
        );


    }

    @Test
    void shouldCreateTransactionWhenFieldsAreValid(){
        Transaction transaction = new Transaction("  Compra no mercado ", 15000L, Category.GROCERIES,transactionDate);

        assertNotNull(transaction.getId());
        assertEquals("Compra no mercado", transaction.getDescription());
        assertEquals(15000L, transaction.getAmount());
        assertEquals(Category.GROCERIES, transaction.getCategory());
    }

    @Test
    void shouldPreserveTransactionDate() {
        LocalDate transactionDate = LocalDate.of(2026, 12, 27);

        Transaction transaction = new Transaction(
                "Alimentação",
                1000L,
                Category.GROCERIES,
                transactionDate
        );

        assertEquals(transactionDate, transaction.getTransactionDate());
    }

    @Test
    void shouldRejectNullTransactionDate() {
        assertThrows(NullPointerException.class,
                () -> new Transaction(
                        "Alimentação",
                        1000L,
                        Category.GROCERIES,
                        null
                ));
    }
}
