package com.yuda16.textrpg.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.yuda16.textrpg.entities.Lore;

@Repository
public interface LoreRepository extends JpaRepository<Lore, Integer> {

	@Query("FROM Lore WHERE status = 1")
	List<Lore> findAll();

	@Query("FROM Lore WHERE id = :id AND status = 1")
	Lore findById(int id);

}
