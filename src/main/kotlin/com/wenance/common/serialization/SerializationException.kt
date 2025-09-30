package com.wenance.common.serialization

class SerializationException : RuntimeException {
  private var source: Any
  private var destination: Any

  constructor(cause: Throwable, source: Any, destination: Any) : super(cause) {
    this.source = source
    this.destination = destination
  }

  constructor(message: String, cause: Throwable, source: Any, destination: Any) : super(message, cause) {
    this.source = source
    this.destination = destination
  }
}
