package com.wenance.common.cache

object CacheUtils {

  private lateinit var cacheProvider: CacheProvider

  fun setCacheProvider(cacheProvider: CacheProvider) {
    CacheUtils.cacheProvider = cacheProvider
  }

  fun get(key: String): String? {
    return cacheProvider.get(key)
  }

  fun <T> get(key: String, deserializer: (String) -> T): T? {
    return cacheProvider.get(key, deserializer)
  }

  fun set(key: String, value: String): Boolean {
    return cacheProvider.set(key, value)
  }

  fun <T> set(key: String, value: T, serializer: (T) -> String): Boolean {
    return cacheProvider.set(key, value, serializer)
  }

  fun set(seconds: Int, key: String, value: String): Boolean {
    return cacheProvider.set(seconds, key, value)
  }

  fun <T> set(seconds: Int, key: String, value: T, serializer: (T) -> String): Boolean {
    return cacheProvider.set(seconds, key, value, serializer)
  }

  fun set(seconds: CacheTime, key: String, value: String): Boolean {
    return cacheProvider.set(seconds, key, value)
  }

  fun <T> set(seconds: CacheTime, key: String, value: T, serializer: (T) -> String): Boolean {
    return cacheProvider.set(seconds, key, value, serializer)
  }

  fun delete(key: String): Boolean {
    return cacheProvider.delete(key)
  }

  fun delete(vararg keys: String): Long {
    return cacheProvider.delete(*keys)
  }

  fun exists(key: String): Boolean {
    return cacheProvider.exists(key)
  }

  fun incrementCounter(counterName: String): Long? {
    return cacheProvider.incrementCounter(counterName)
  }

  fun incrementCounter(counterName: String, units: Long): Long? {
    return cacheProvider.incrementCounter(counterName, units)
  }

  fun decrementCounter(counterName: String): Long? {
    return cacheProvider.decrementCounter(counterName)
  }

  fun decrementCounter(counterName: String, units: Long): Long? {
    return cacheProvider.decrementCounter(counterName, units)
  }

  fun deleteByPattern(keyPattern: String): Long {
    return cacheProvider.deleteByPattern(keyPattern)
  }

  fun getKeysByPattern(keyPattern: String): MutableSet<String> {
    return cacheProvider.getKeysByPattern(keyPattern)
  }

  fun getKeysPatternOrderByKey(sortKey: String): MutableList<String> {
    return cacheProvider.getKeysPatternOrderByKey(sortKey)
  }
}
