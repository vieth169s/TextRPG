package com.yuda16.textrpg.services;

import java.util.List;

import com.yuda16.textrpg.entities.Scene;

public interface SceneService {
	List<Scene> findAll();

	List<Scene> findAllByBookId(int bookId);

	Scene findLatestSceneByBookId(int bookId);

	Scene findById(int id);

	Scene save(Scene scene);
}
