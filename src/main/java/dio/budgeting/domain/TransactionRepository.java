package dio.budgeting.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TransactionRepository {
    Transaction save(Transaction transaction);

    List<Transaction> findAllByCategory(Category category);

    List<Transaction> findAll();

    Optional<Transaction> findById(UUID id);

    void deleteById(UUID id);
}
