package orderflow.domain.generic.repository;

import orderflow.domain.generic.model.DomainModel;

public interface Repository<D extends DomainModel> {
  D save(D domain);
}
