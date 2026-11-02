package com.yuda16.textrpg.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.yuda16.textrpg.entities.Lore;
import com.yuda16.textrpg.repositories.LoreRepository;

@Service
public class LoreServiceImpl implements LoreService {

	private final LoreRepository loreRepository;

	LoreServiceImpl(LoreRepository loreRepository) {
		this.loreRepository = loreRepository;
	}

	@Override
	public List<Lore> findAll() {
		return loreRepository.findAll();
	}

	@Override
	public Lore findById(int id) {
		return loreRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("No Loreaa8a find with ID:\" + id"));
	}

	@Override
	public Lore save(Lore lore) {
		return loreRepository.save(lore);
	}

}
