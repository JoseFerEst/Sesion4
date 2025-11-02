package Mihexagonal.db_driven_adapter.jparepository;

import org.springframework.data.jpa.repository.JpaRepository;

import Mihexagonal.db_driven_adapter.BookEntity;

public interface HAAJpaRepository extends JpaRepository<BookEntity, Long> {}