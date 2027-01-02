package dio.budgeting;

import dio.budgeting.application.FindTransactionByIdUseCase;
import dio.budgeting.application.output.TransactionOutput;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionId;
import dio.budgeting.domain.TransactionRepository;
import dio.budgeting.infrastructure.exception.TransactionNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class FindTransactionByIdUseCaseTest {

    private TransactionRepository transactionRepository;
    private FindTransactionByIdUseCase useCase;

    @BeforeEach
    void setUp() {
        transactionRepository = mock(TransactionRepository.class);
        useCase = new FindTransactionByIdUseCase(transactionRepository);
    }

    @Test
    void shouldFindTransactionSuccessfully() {

        UUID id = UUID.randomUUID();

        Transaction transaction = new Transaction(
                new TransactionId(id),
                "Compra no supermercado",
                15000,
                Category.GROCERIES,
                java.time.LocalDate.now(),
                java.time.LocalDateTime.now()
        );

        when(transactionRepository.findById(id))
                .thenReturn(Optional.of(transaction));

        TransactionOutput result = useCase.execute(id);

        assertNotNull(result);
        verify(transactionRepository).findById(id);
    }

    @Test
    void shouldThrowWhenTransactionNotFound() {

        UUID id = UUID.randomUUID();

        when(transactionRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                TransactionNotFoundException.class,
                () -> useCase.execute(id)
        );

        verify(transactionRepository).findById(id);
    }
}
