package com.yuda16.textrpg.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yuda16.textrpg.entities.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

}
