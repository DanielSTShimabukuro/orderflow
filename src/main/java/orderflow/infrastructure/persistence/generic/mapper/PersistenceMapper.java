package orderflow.infrastructure.persistence.generic.mapper;

import orderflow.domain.generic.model.DomainModel;
import orderflow.infrastructure.persistence.generic.entity.JpaEntity;

public interface PersistenceMapper<D extends DomainModel, E extends JpaEntity> {
  E toEntity(D domain);
  D toDomain(E entity);
}
