package domain.model

data class Reservation(
    val id: String,
    val userId: String,
    val roomId: String,
    val start: Long,
    val end: Long
)
