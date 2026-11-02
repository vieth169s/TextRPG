package com.yuda16.textrpg.services;

import com.yuda16.textrpg.repositories.BookRepository;
import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.BeanInstanceSupplier;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link BookServiceImpl}.
 */
@Generated
public class BookServiceImpl__BeanDefinitions {
  /**
   * Get the bean instance supplier for 'bookServiceImpl'.
   */
  private static BeanInstanceSupplier<BookServiceImpl> getBookServiceImplInstanceSupplier() {
    return BeanInstanceSupplier.<BookServiceImpl>forConstructor(BookRepository.class)
            .withGenerator((registeredBean, args) -> new BookServiceImpl(args.get(0)));
  }

  /**
   * Get the bean definition for 'bookServiceImpl'.
   */
  public static BeanDefinition getBookServiceImplBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(BookServiceImpl.class);
    beanDefinition.setInstanceSupplier(getBookServiceImplInstanceSupplier());
    return beanDefinition;
  }
}
