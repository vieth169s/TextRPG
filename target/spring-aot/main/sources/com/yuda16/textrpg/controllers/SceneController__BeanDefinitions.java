package com.yuda16.textrpg.controllers;

import com.yuda16.textrpg.services.BookService;
import com.yuda16.textrpg.services.LoreService;
import com.yuda16.textrpg.services.SceneService;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link SceneController}.
 */
@Generated
public class SceneController__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'sceneController'.
   */
  private static BeanInstanceSupplier<SceneController> getSceneControllerInstanceSupplier() {
    return BeanInstanceSupplier.<SceneController>forConstructor(SceneService.class, LoreService.class, BookService.class)
            .withGenerator((registeredBean, args) -> new SceneController(args.get(0), args.get(1), args.get(2)));
  }

  /**
   * Get the bean definition for 'sceneController'.
   */
  public static BeanDefinition getSceneControllerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SceneController.class);
    beanDefinition.setInstanceSupplier(getSceneControllerInstanceSupplier());
    return beanDefinition;
  }
}
