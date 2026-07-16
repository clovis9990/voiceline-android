package org.voiceline.app.model

enum class UserRole { CLIENT, PROVIDER, ADMIN }
enum class AppointmentStatus { UPCOMING, WAITING, LIVE, COMPLETE }
enum class CallQuality { GOOD, UNSTABLE, AUDIO_ONLY }

data class Provider(
    val id: String,
    val name: String,
    val credential: String,
    val speciality: String,
    val available: Boolean,
    val initials: String
)

data class Appointment(
    val id: String,
    val clientAlias: String,
    val provider: Provider,
    val dateLabel: String,
    val timeLabel: String,
    val reason: String,
    val status: AppointmentStatus
)

data class MessagePreview(val sender: String, val message: String, val time: String, val unread: Boolean)

object DemoData {
    val amina = Provider("p1", "Dr Amina Okafor", "Nurse (SRH)", "Sexual & reproductive health", true, "AO")
    val kaleb = Provider("p2", "Kaleb Adeyemi", "Counsellor", "Relationships & wellbeing", true, "KA")
    val naledi = Provider("p3", "A. Naledi", "Clinical Officer", "STI support", false, "AN")

    val appointments = listOf(
        Appointment("a1", "River23", amina, "Today", "10:30", "Contraception advice", AppointmentStatus.UPCOMING),
        Appointment("a2", "BlueMoon", kaleb, "18 Jul", "14:00", "Relationship support", AppointmentStatus.UPCOMING)
    )

    val messages = listOf(
        MessagePreview("Dr Amina Okafor", "Your care plan is ready.", "09:42", true),
        MessagePreview("VoiceLine support", "How did your consultation go?", "Yesterday", false)
    )
}
