package com.wenance.common.utils

import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID
import org.springframework.stereotype.Component

@Component
class StaticWrapper {

  fun getUUID() = UUID.randomUUID()

  fun getLocalDate() = LocalDate.now()

  fun getLocalDateTime() = LocalDateTime.now()
}
