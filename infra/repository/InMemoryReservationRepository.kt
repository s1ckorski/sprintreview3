package infra.repository

import domain.model.Reservation
import domain.repository.ReservationRepository

class InMemoryReservationRepository : ReservationRepository {
    private val store = mutableListOf<Reservation>()

    override fun save(reservation: Reservation): Reservation {
        store.add(reservation)
        return reservation
    }

    override fun overlaps(roomId: String, start: Long, end: Long): Boolean =
        store.any { it.roomId == roomId && it.start < end && start < it.end }
}
