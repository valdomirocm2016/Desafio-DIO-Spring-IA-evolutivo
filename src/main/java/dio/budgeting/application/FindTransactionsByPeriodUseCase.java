package dio.budgeting.application;

import dio.budgeting.application.output.TransactionOutput;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
public class FindTransactionsByPeriodUseCase {

    private final TransactionRepository transactionRepository;

    public FindTransactionsByPeriodUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<TransactionOutput> execute(LocalDate startDate, LocalDate endDate){

        Objects.requireNonNull(startDate,"Data inicial é obrigatoria");
        Objects.requireNonNull(endDate,"Data final é obrigatoria");

        if(startDate.isAfter(endDate)){
            throw new IllegalArgumentException(
                    "Data inicial não pode ser posterior à data final"
            );
        }

       return transactionRepository.findAllByTransactionDateBetween(startDate, endDate)
               .stream()
               .map(TransactionOutput::from)
               .toList();
    }

}
