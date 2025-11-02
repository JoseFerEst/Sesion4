package Mihexagonal.core.driven_ports;

import Mihexagonal.core.domain.Book;

public interface BookRepository {
	Book findById(Long id);
}