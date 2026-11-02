package com.yuda16.textrpg.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.yuda16.textrpg.entities.Book;
import com.yuda16.textrpg.repositories.BookRepository;

@Service
public class BookServiceImpl implements BookService {

	private final BookRepository bookRepository;

	BookServiceImpl(BookRepository bookRepository) {
		this.bookRepository = bookRepository;
	}

	@Override
	public List<Book> findAll() {
		return bookRepository.findAll();
	}

	@Override
	public Book findById(int id) {
		return bookRepository.findById(id).orElseThrow(() -> new NoSuchElementException("No Book find with ID:" + id));
	}

	@Override
	public Book save(Book book) {
		return bookRepository.save(book);
	}

}
