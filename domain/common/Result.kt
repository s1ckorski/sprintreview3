package domain.common

sealed class Result<out T> {
    data class Ok<out T>(val value: T) : Result<T>()
    data class Err(val message: String, val cause: Throwable? = null) : Result<Nothing>()

    inline fun <R> fold(onOk: (T) -> R, onErr: (Err) -> R): R = when (this) {
        is Ok -> onOk(value)
        is Err -> onErr(this)
    }
}
