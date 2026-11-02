package com.yuda16.textrpg.services;

import com.yuda16.textrpg.repositories.LoreRepository;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link LoreServiceImpl}.
 */
@Generated
public class LoreServiceImpl__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'loreServiceImpl'.
   */
  private static BeanInstanceSupplier<LoreServiceImpl> getLoreServiceImplInstanceSupplier() {
    return BeanInstanceSupplier.<LoreServiceImpl>forConstructor(LoreRepository.class)
            .withGenerator((registeredBean, args) -> new LoreServiceImpl(args.get(0)));
  }

  /**
   * Get the bean definition for 'loreServiceImpl'.
   */
  public static BeanDefinition getLoreServiceImplBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(LoreServiceImpl.class);
    beanDefinition.setInstanceSupplier(getLoreServiceImplInstanceSupplier());
    return beanDefinition;
  }
}
