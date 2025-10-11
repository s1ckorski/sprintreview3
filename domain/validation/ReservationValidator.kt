package domain.validation

// Temporal: si luego crean domain/model/Reservation.kt, reemplaza este data class por un import.
data class Reservation(val id:String, val userId:String, val roomId:String, val start:Long, val end:Long)

class ReservationValidator {

    fun validate(res: Reservation) {
        require(res.start < res.end) { "Start must be before end" }
        val duration = res.end - res.start
        require(duration in 15*60_000..3*60*60_000) { "Duration out of range (15m..3h)" }
    }

    fun overlaps(a: Reservation, b: Reservation): Boolean =
        a.roomId == b.roomId && a.start < b.end && b.start < a.end
}
