package dio.budgeting;

import dio.budgeting.application.UpdateTransactionUseCase;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionId;
import dio.budgeting.domain.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateTransactionUseCaseTest {

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private UpdateTransactionUseCase updateTransactionUseCase;

    @Test
    void shouldUpdateTransactionSuccessfully() {

        UUID id = UUID.randomUUID();

        LocalDateTime createdAt = LocalDateTime.of(2026, 12, 29, 10, 0);
        LocalDate transactionDate = LocalDate.of(2026, 12, 20);

        Transaction existingTransaction = new Transaction(
                new TransactionId(id),
                "Compra no mercado",
                30000L,
                Category.GROCERIES,
                transactionDate,
                createdAt
        );

        when(transactionRepository.findById(id))
                .thenReturn(Optional.of(existingTransaction));

        when(transactionRepository.save(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Transaction result = updateTransactionUseCase.execute(
                id,
                "Compra no supermercado",
                35000L,
                Category.GROCERIES,
                LocalDate.of(2026, 12, 21)
        );

        assertNotNull(result);
        assertEquals(id, result.getId().uuid());
        assertEquals("Compra no supermercado", result.getDescription());
        assertEquals(35000L, result.getAmount());
        assertEquals(Category.GROCERIES, result.getCategory());
        assertEquals(LocalDate.of(2026, 12, 21), result.getTransactionDate());
        assertEquals(createdAt, result.getCreatedAt());

        verify(transactionRepository).findById(id);
        verify(transactionRepository).save(any(Transaction.class));
    }

    @Test
    void shouldThrowWhenTransactionNotFound() {

        UUID id = UUID.randomUUID();

        when(transactionRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                IllegalArgumentException.class,
                () -> updateTransactionUseCase.execute(
                        id,
                        "Compra no supermercado",
                        35000L,
                        Category.GROCERIES,
                        LocalDate.of(2026, 12, 21)
                )
        );

        verify(transactionRepository).findById(id);
        verify(transactionRepository, never()).save(any(Transaction.class));
    }
    @Test
    void shouldRejectInvalidAmount() {

        UUID id = UUID.randomUUID();

        Transaction existingTransaction = new Transaction(
                new TransactionId(id),
                "Compra no mercado",
                30000L,
                Category.GROCERIES,
                LocalDate.of(2026, 12, 20),
                LocalDateTime.now()
        );

        when(transactionRepository.findById(id))
                .thenReturn(Optional.of(existingTransaction));

        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> updateTransactionUseCase.execute(
                                id,
                                "Compra no mercado",
                                0L,
                                Category.GROCERIES,
                                LocalDate.of(2026, 12, 20)
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> updateTransactionUseCase.execute(
                                id,
                                "Compra no mercado",
                                -500L,
                                Category.GROCERIES,
                                LocalDate.of(2026, 12, 20)
                        )
                )
        );

        verify(transactionRepository, times(2)).findById(id);
        verify(transactionRepository, never()).save(any(Transaction.class));
    }
    @Test
    void shouldRejectBlankDescription() {

        UUID id = UUID.randomUUID();

        Transaction existingTransaction = new Transaction(
                new TransactionId(id),
                "Compra no mercado",
                30000L,
                Category.GROCERIES,
                LocalDate.of(2026, 12, 20),
                LocalDateTime.now()
        );

        when(transactionRepository.findById(id))
                .thenReturn(Optional.of(existingTransaction));

        assertAll(
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> updateTransactionUseCase.execute(
                                id,
                                "",
                                30000L,
                                Category.GROCERIES,
                                LocalDate.of(2026, 12, 20)
                        )
                ),
                () -> assertThrows(
                        IllegalArgumentException.class,
                        () -> updateTransactionUseCase.execute(
                                id,
                                "   ",
                                30000L,
                                Category.GROCERIES,
                                LocalDate.of(2026, 12, 20)
                        )
                )
        );

        verify(transactionRepository, times(2)).findById(id);
        verify(transactionRepository, never()).save(any(Transaction.class));
    }

    @Test
    void shouldRejectNullTransactionDate() {

        UUID id = UUID.randomUUID();

        Transaction existingTransaction = new Transaction(
                new TransactionId(id),
                "Compra no mercado",
                30000L,
                Category.GROCERIES,
                LocalDate.of(2026, 12, 20),
                LocalDateTime.now()
        );

        when(transactionRepository.findById(id))
                .thenReturn(Optional.of(existingTransaction));

        assertThrows(
                NullPointerException.class,
                () -> updateTransactionUseCase.execute(
                        id,
                        "Compra no mercado",
                        35000L,
                        Category.GROCERIES,
                        null
                )
        );

        verify(transactionRepository).findById(id);
        verify(transactionRepository, never()).save(any(Transaction.class));
    }
}
