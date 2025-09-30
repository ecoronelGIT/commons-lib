package com.wenance.common.i18n.configuration

import com.wenance.common.i18n.I18nUtils
import com.wenance.common.i18n.message.ResourceBundleMessageProvider
import javax.annotation.PostConstruct
import org.springframework.context.annotation.Configuration

@Configuration
open class I18nConfiguration {

  @PostConstruct
  fun postConstruct() {
    I18nUtils.setMessageProvider(ResourceBundleMessageProvider())
  }
}
