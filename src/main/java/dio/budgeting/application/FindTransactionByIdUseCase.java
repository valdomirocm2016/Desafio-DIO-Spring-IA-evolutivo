package dio.budgeting.application;

import dio.budgeting.application.output.TransactionOutput;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class FindTransactionByIdUseCase {

    private final TransactionRepository transactionRepository;

    public FindTransactionByIdUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public TransactionOutput execute(UUID id){
       return transactionRepository.findById(id)
               .map(TransactionOutput::from)
               .orElseThrow( () -> new IllegalArgumentException("Transação não encontrada para o id"+id)
               );
    }
}
