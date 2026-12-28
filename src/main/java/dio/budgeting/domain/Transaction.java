package dio.budgeting.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@Getter
@AllArgsConstructor
public class Transaction {

    private static final int MAX_DESCRIPTION_LENGTH = 255;
    private TransactionId id;
    private String description;
    private long amount;
    private Category category;

    public Transaction(String description, long amount, Category category) {

        this.description = validateDescription(description);
        this.amount= validateAmount(amount);
        this.id = new TransactionId();
        this.category =  Objects.requireNonNull(category, "Categoria não pode ser nulo"); ;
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
