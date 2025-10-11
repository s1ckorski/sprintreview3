package domain.logging

interface Logger {
    fun info(message: String, ctx: Map<String, Any?> = emptyMap())
    fun warn(message: String, ctx: Map<String, Any?> = emptyMap())
    fun error(message: String, ctx: Map<String, Any?> = emptyMap(), ex: Throwable? = null)
}

class ConsoleLogger : Logger {
    override fun info(message: String, ctx: Map<String, Any?>) {
        println("[INFO] $message | $ctx")
    }

    override fun warn(message: String, ctx: Map<String, Any?>) {
        println("[WARN] $message | $ctx")
    }

    override fun error(message: String, ctx: Map<String, Any?>, ex: Throwable?) {
        println("[ERROR] $message | $ctx")
        ex?.printStackTrace()
    }
}
