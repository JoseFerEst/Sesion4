package Mihexagonal.core.driver_ports;

import Mihexagonal.core.domain.Book;

public interface BookService {
	Book getBook(Long id);
}
