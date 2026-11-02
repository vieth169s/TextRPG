package com.yuda16.textrpg.services;

import java.util.List;

import com.yuda16.textrpg.entities.Book;

public interface BookService {
	List<Book> findAll();

	Book findById(int id);

	Book save(Book book);
}
