package dio.budgeting.application;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;


@Service
public class UpdateTransactionUseCase {

    private final TransactionRepository transactionRepository;


    public UpdateTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public Transaction execute(UUID id, String description, long amount, Category category, LocalDate transactionDate){

        var existingTransaction= transactionRepository.findById(id)
                .orElseThrow( () -> new IllegalArgumentException("Transação não encontrada para o id "+id));

        var updatedTransaction= new Transaction(existingTransaction.getId(),description,amount,category,transactionDate,existingTransaction.getCreatedAt());

        return transactionRepository.save(updatedTransaction);
    }
}
