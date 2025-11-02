package Mihexagonal.db_driven_adapter.domain;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import Mihexagonal.core.driven_ports.BookRepository;
import Mihexagonal.core.driver_ports.BookService;
import Mihexagonal.core.driver_ports.BookServiceImpl;

@Configuration
public class SpringBeans {
        @Bean
        BookService bookService(final BookRepository bookRepository) {
            return new BookServiceImpl(bookRepository);
}
}