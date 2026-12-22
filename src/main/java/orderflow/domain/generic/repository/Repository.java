package orderflow.domain.generic.repository;

import java.util.Optional;
import java.util.UUID;

import orderflow.domain.generic.model.DomainModel;
import orderflow.domain.pagination.PageOutput;

public interface Repository<D extends DomainModel> {
  D save(D domain);

  PageOutput<D> findAll();

  Optional<D> findById(UUID id);

  boolean existsById(UUID id);
}
