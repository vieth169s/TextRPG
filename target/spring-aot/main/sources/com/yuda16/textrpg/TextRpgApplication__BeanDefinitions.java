package com.yuda16.textrpg;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link TextRpgApplication}.
 */
@Generated
public class TextRpgApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'textRpgApplication'.
   */
  public static BeanDefinition getTextRpgApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(TextRpgApplication.class);
    beanDefinition.setInstanceSupplier(TextRpgApplication::new);
    return beanDefinition;
  }
}
