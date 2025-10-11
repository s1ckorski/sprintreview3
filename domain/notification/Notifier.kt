package domain.notification

interface Notifier {
    fun send(userId: String, reservationId: String)
}

class EmailNotifier : Notifier {
    override fun send(userId: String, reservationId: String) {
        println("enviar mail a $userId por reserva $reservationId")
    }
}

class NoopNotifier : Notifier {
    override fun send(userId: String, reservationId: String) {
        // Intencionalmente no hace nada
    }
}
