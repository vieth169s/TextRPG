package com.yuda16.textrpg.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.yuda16.textrpg.entities.Scene;
import com.yuda16.textrpg.repositories.SceneRepository;

@Service
public class SceneServiceImpl implements SceneService {

	private final SceneRepository sceneRepository;

	public SceneServiceImpl(SceneRepository sceneRepository) {
		this.sceneRepository = sceneRepository;
	}

	@Override
	public List<Scene> findAll() {
		return sceneRepository.findAll();
	}

	@Override
	public List<Scene> findAllByBookId(int bookId) {
		return sceneRepository.findAllByBookId(bookId);
	}

	@Override
	public Scene findLatestSceneByBookId(int bookId) {
		return sceneRepository.findLatestSceneByBookId(bookId);
	}

	@Override
	public Scene findById(int id) {
		return sceneRepository.findById(id)
				.orElseThrow(() -> new NoSuchElementException("No Scene find with ID:" + id));
	}

	@Override
	public Scene save(Scene scene) {
		return sceneRepository.save(scene);
	}

}
