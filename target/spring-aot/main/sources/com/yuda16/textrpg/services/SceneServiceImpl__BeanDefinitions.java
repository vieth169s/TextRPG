package com.yuda16.textrpg.services;

import com.yuda16.textrpg.repositories.SceneRepository;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link SceneServiceImpl}.
 */
@Generated
public class SceneServiceImpl__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'sceneServiceImpl'.
   */
  private static BeanInstanceSupplier<SceneServiceImpl> getSceneServiceImplInstanceSupplier() {
    return BeanInstanceSupplier.<SceneServiceImpl>forConstructor(SceneRepository.class)
            .withGenerator((registeredBean, args) -> new SceneServiceImpl(args.get(0)));
  }

  /**
   * Get the bean definition for 'sceneServiceImpl'.
   */
  public static BeanDefinition getSceneServiceImplBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(SceneServiceImpl.class);
    beanDefinition.setInstanceSupplier(getSceneServiceImplInstanceSupplier());
    return beanDefinition;
  }
}
