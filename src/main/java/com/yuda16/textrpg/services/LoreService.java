package com.yuda16.textrpg.services;

import java.util.List;

import com.yuda16.textrpg.entities.Lore;

public interface LoreService {
	List<Lore> findAll();

	Lore findById(int id);

	Lore save(Lore lore);
}
