package com.yuda16.textrpg.repositories;

import com.yuda16.textrpg.entities.Scene;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.lang.String;
import java.util.List;
import org.springframework.aot.generate.Generated;
import org.springframework.data.jpa.repository.aot.AotRepositoryFragmentSupport;
import org.springframework.data.jpa.repository.query.QueryEnhancerSelector;
import org.springframework.data.repository.core.support.RepositoryFactoryBeanSupport;
import org.springframework.data.repository.query.Param;

/**
 * AOT generated JPA repository implementation for {@link SceneRepository}.
 */
@Generated
public class SceneRepositoryImpl__AotRepository extends AotRepositoryFragmentSupport {
  private final RepositoryFactoryBeanSupport.FragmentCreationContext context;

  private final EntityManager entityManager;

  public SceneRepositoryImpl__AotRepository(EntityManager entityManager,
      RepositoryFactoryBeanSupport.FragmentCreationContext context) {
    super(QueryEnhancerSelector.DEFAULT_SELECTOR, context);
    this.entityManager = entityManager;
    this.context = context;
  }

  /**
   * AOT generated implementation of {@link SceneRepository#findAllByStoryId(int)}.
   */
  public List<Scene> findAllByStoryId(int storyId) {
    String queryString = "FROM Scene WHERE storyId = :storyId";
    Query query = this.entityManager.createQuery(queryString);
    query.setParameter("storyId", storyId);

    return (List<Scene>) query.getResultList();
  }

  /**
   * AOT generated implementation of {@link SceneRepository#findLatestSceneByStoryId(int)}.
   */
  public Scene findLatestSceneByStoryId(@Param("storyId") int storyId) {
    String queryString = "SELECT * FROM Scene WHERE storyId = :storyId ORDER BY id DESC LIMIT 1";
    Query query = this.entityManager.createNativeQuery(queryString, Scene.class);
    query.setParameter("storyId", storyId);

    return (Scene) convertOne(query.getSingleResultOrNull(), true, Scene.class);
  }
}
