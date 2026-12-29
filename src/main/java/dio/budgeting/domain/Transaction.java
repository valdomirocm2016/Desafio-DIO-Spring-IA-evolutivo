package dio.budgeting.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Transaction {

    private static final int MAX_DESCRIPTION_LENGTH = 255;
    private TransactionId id;
    private String description;
    private long amount;
    private Category category;
    private LocalDate transactionDate;
    private LocalDateTime createdAt;

    public Transaction(String description, long amount, Category category, LocalDate transactionDate) {

        this.description = validateDescription(description);
        this.amount= validateAmount(amount);
        this.id = new TransactionId();
        this.category =  Objects.requireNonNull(category, "Categoria não pode ser nulo");
        this.transactionDate=Objects.requireNonNull(transactionDate, "Data da transação não pode ser nula");;
        this.createdAt= LocalDateTime.now();
    }

    public Transaction(TransactionId id, String description, long amount,
                       Category category, LocalDate transactionDate,
                       LocalDateTime createdAt) {

        this.id = Objects.requireNonNull(id);
        this.description = validateDescription(description);
        this.amount = validateAmount(amount);
        this.category = Objects.requireNonNull(category);
        this.transactionDate = Objects.requireNonNull(transactionDate);
        this.createdAt = Objects.requireNonNull(createdAt);
    }
    private static long validateAmount(long amount){

        if(amount<=0){
            throw new IllegalArgumentException("Valor não permitido");
        }
        return amount;
    }
    private static String validateDescription(String description){

        if( description == null || description.isBlank()){
            throw new IllegalArgumentException("Descrição não pode ser nula, vazia ou conter apenas espaços.!");
        }

        String normalize= description.trim();
        if(normalize.length()> MAX_DESCRIPTION_LENGTH ){

            throw new IllegalArgumentException("O campo descrição excede o maximo permitido de 255 caracteres!");

        }
       return normalize;
    }
}
