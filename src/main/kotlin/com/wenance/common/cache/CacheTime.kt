package com.wenance.common.cache

enum class CacheTime(private val seconds: Int) {
  FIFTEEN_MINUTES(900),
  THIRTY_MINUTES(1800),
  ONE_HOUR(3600),
  SIX_HOUR(21600),
  ONE_DAY(86400),
  ONE_WEEK(604800),
  ONE_MONTH(2419200);

  fun getSeconds(): Int {
    return seconds
  }
}
