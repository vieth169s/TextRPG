package com.yuda16.textrpg.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.yuda16.textrpg.entities.Lore;

@Repository
public interface LoreRepository extends JpaRepository<Lore, Integer> {

}
