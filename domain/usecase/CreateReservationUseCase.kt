package domain.usecase

import domain.common.Result
import domain.common.Result.Ok
import domain.common.Result.Err
import domain.logging.Logger
import domain.logging.ConsoleLogger
import domain.model.Reservation
import domain.notification.NoopNotifier
import domain.notification.Notifier
import domain.repository.ReservationRepository
import domain.validation.ReservationValidator
import java.util.UUID

data class CreateReservationCommand(
    val userId: String,
    val roomId: String,
    val start: Long,
    val end: Long
)

class CreateReservationUseCase(
    private val repo: ReservationRepository,
    private val validator: ReservationValidator,
    private val notifier: Notifier = NoopNotifier(),
    private val logger: Logger = ConsoleLogger()
) {

    fun execute(cmd: CreateReservationCommand): Result<String> {
        val ctx = mapOf(
            "userId" to cmd.userId,
            "roomId" to cmd.roomId,
            "start" to cmd.start,
            "end" to cmd.end
        )

        return try {
            // 1) Validación
            val tmp = Reservation(id = "tmp", userId = cmd.userId, roomId = cmd.roomId, start = cmd.start, end = cmd.end)
            validator.validate(tmp)

            // 2) Regla de solapamiento en el repo
            require(!repo.overlaps(cmd.roomId, cmd.start, cmd.end)) { "overlapping" }

            // 3) Persistencia
            val id = UUID.randomUUID().toString()
            repo.save(tmp.copy(id = id))

            // 4) Notificación + log
            notifier.send(cmd.userId, id)
            logger.info("reservation.created", ctx + ("reservationId" to id))

            Ok(id)
        } catch (ex: IllegalArgumentException) {
            logger.warn("reservation.validation_failed", ctx + ("reason" to (ex.message ?: "invalid")))
            Err(ex.message ?: "validation_error", ex)
        } catch (ex: Exception) {
            logger.error("reservation.failed", ctx, ex)
            Err("unexpected_error", ex)
        }
    }
}
