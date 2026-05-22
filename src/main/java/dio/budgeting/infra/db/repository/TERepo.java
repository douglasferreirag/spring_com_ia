package dio.budgeting.infra.db.repository;

import dio.budgeting.domain.Category;
import dio.budgeting.infra.db.entity.TEntity;

import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.UUID;

public interface TERepo extends CrudRepository<TEntity, UUID> {
    List<TEntity> findAllByCategory(Category category);
}