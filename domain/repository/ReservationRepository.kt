package domain.repository

import domain.model.Reservation

interface ReservationRepository {
    fun save(reservation: Reservation): Reservation
    fun overlaps(roomId: String, start: Long, end: Long): Boolean
}
