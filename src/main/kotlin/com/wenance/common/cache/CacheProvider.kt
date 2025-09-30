package com.wenance.common.cache

interface CacheProvider {

  fun get(key: String): String?

  fun <T> get(key: String, deserializer: (String) -> T): T?

  fun set(key: String, value: String): Boolean

  fun <T> set(key: String, value: T, serializer: (T) -> String): Boolean

  fun set(seconds: Int, key: String, value: String): Boolean

  fun <T> set(seconds: Int, key: String, value: T, serializer: (T) -> String): Boolean

  fun set(seconds: CacheTime, key: String, value: String): Boolean

  fun <T> set(seconds: CacheTime, key: String, value: T, serializer: (T) -> String): Boolean

  fun delete(key: String): Boolean

  fun delete(vararg keys: String): Long

  fun exists(key: String): Boolean

  fun incrementCounter(counterName: String): Long?

  fun incrementCounter(counterName: String, units: Long): Long?

  fun decrementCounter(counterName: String): Long?

  fun decrementCounter(counterName: String, units: Long): Long?

  fun deleteByPattern(keyPattern: String): Long

  fun getKeysByPattern(keyPattern: String): MutableSet<String>

  fun getKeysPatternOrderByKey(sortKey: String): MutableList<String>
}
