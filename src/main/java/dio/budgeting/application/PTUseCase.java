package dio.budgeting.application;

import dio.budgeting.application.input.PTInput;
import dio.budgeting.application.output.TOutput;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PTUseCase {
    private final TransactionRepository transactionRepository;

    public PTUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TOutput execute(PTInput input) {
        var transaction = transactionRepository.save(
                new Transaction(input.description(), input.amount(), input.category()));

        return TOutput.from(transaction);
    }
}