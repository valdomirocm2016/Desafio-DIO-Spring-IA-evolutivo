package dio.budgeting.infrastructure.persistence.repository;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import dio.budgeting.infrastructure.persistence.entity.TransactionEntity;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.StreamSupport;

@Repository
public class JpaTransactionRepository implements TransactionRepository {
    private final TransactionEntityRepository transactionEntityRepository;

    public JpaTransactionRepository(TransactionEntityRepository transactionEntityRepository) {
        this.transactionEntityRepository = transactionEntityRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        var entity = TransactionEntity.from(transaction);
        return transactionEntityRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        return transactionEntityRepository.findAllByCategory(category)
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }

    @Override
    public List<Transaction> findAll() {
        var iterable= transactionEntityRepository.findAll();

        return StreamSupport.stream(iterable.spliterator(),false)
                .map(TransactionEntity::toDomain)
                .toList();
    }

    @Override
    public Optional<Transaction> findById(UUID id) {

        return transactionEntityRepository.findById(id)
                .map(TransactionEntity::toDomain);

    }

    @Override
    public void deleteById(UUID id) {

        transactionEntityRepository.deleteById(id);
    }

    @Override
    public List<Transaction> findAllByTransactionDateBetween(LocalDate startDate, LocalDate endDate) {

        return transactionEntityRepository.findAllByTransactionDateBetween(startDate,endDate)
                .stream()
                .map(TransactionEntity::toDomain)
                .toList();
    }
}
