package com.wenance.common.utils

object FileUtil {

  fun fileFromResources(pathResource: String) = this::class.java.classLoader.getResource(pathResource).readText()
}
