package dio.budgeting.application;

import dio.budgeting.domain.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class DeleteTransactionUseCase {

    private final TransactionRepository transactionRepository;

    public DeleteTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void execute(UUID id){

         transactionRepository.findById(id)
                 .orElseThrow(() -> new IllegalArgumentException("Transação não encontrada para o  id"+id));

        transactionRepository.deleteById(id);

    }
}
