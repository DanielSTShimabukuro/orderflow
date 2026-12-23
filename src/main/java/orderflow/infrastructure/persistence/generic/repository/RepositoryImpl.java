package orderflow.infrastructure.persistence.generic.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import lombok.RequiredArgsConstructor;
import orderflow.domain.generic.model.DomainModel;
import orderflow.domain.generic.repository.Repository;
import orderflow.domain.pagination.PageInput;
import orderflow.domain.pagination.PageOutput;
import orderflow.infrastructure.persistence.generic.entity.JpaEntity;
import orderflow.infrastructure.persistence.generic.mapper.PersistenceMapper;
import orderflow.infrastructure.persistence.pagination.mapper.PagePersistenceMapper;

@RequiredArgsConstructor
public abstract class RepositoryImpl<
  D extends DomainModel,
  E extends JpaEntity,
  M extends PersistenceMapper<D, E>,
  J extends JpaRepository<E, UUID>
> implements Repository<D> {
  protected final M persistenceMapper;
  protected final J jpaRepository;

  @Override
  public D save(D domain) {
    E entity = this.persistenceMapper.toEntity(domain);

    this.jpaRepository.save(entity);

    return this.persistenceMapper.toDomain(entity);
  }

  @Override
  public PageOutput<D> findAll(PageInput pageInput) {
    Pageable pageable = PagePersistenceMapper.toPageable(pageInput);
    Page<D> page = this.jpaRepository.findAll(pageable).map(entity -> this.persistenceMapper.toDomain(entity));

    return PagePersistenceMapper.toOutput(page);
  }

  @Override
  public Optional<D> findById(UUID id) {
    return this.jpaRepository.findById(id).map(entity -> this.persistenceMapper.toDomain(entity));
  }

  @Override
  public boolean existsById(UUID id) {
    return this.jpaRepository.existsById(id);
  }
}
