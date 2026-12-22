package orderflow.domain.generic.repository;

import orderflow.domain.generic.model.DomainModel;
import orderflow.domain.pagination.PageOutput;

public interface Repository<D extends DomainModel> {
  D save(D domain);

  PageOutput<D> findAll();
}
