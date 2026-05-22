package dio.budgeting.infra.db.repository;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import dio.budgeting.infra.db.entity.TEntity;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JTRepo implements TransactionRepository {
    private final TERepo transactionEntityRepository;

    public JTRepo(TERepo transactionEntityRepository) {
        this.transactionEntityRepository = transactionEntityRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        var entity = TEntity.from(transaction);
        return transactionEntityRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findAllByCategory(Category category) {
        return transactionEntityRepository.findAllByCategory(category)
                .stream()
                .map(TEntity::toDomain)
                .toList();
    }
}