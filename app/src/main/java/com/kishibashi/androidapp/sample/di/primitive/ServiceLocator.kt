package com.kishibashi.androidapp.sample.di.primitive

object ServiceLocator {
    private val services = mutableMapOf<Class<*>, Any>()

    fun <T : Any> register(clazz: Class<T>, service: T) {
        services[clazz] = service
    }

    fun <T : Any> resolve(clazz: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return services[clazz] as T
    }
}
