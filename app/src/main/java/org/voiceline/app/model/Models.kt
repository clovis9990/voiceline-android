package org.voiceline.app.model

enum class UserRole { CLIENT, PROVIDER, ADMIN }

enum class AppointmentStatus {
    REQUESTED,
    MATCHING,
    OFFERED,
    CONFIRMED,
    UPCOMING,
    WAITING,
    LIVE,
    COMPLETE,
    CANCELLED,
    DECLINED,
    EXPIRED,
    NO_SHOW
}

enum class BookingType { NOW, SCHEDULED }
enum class ConsultationMode { VIDEO, AUDIO, CHAT }
enum class ProviderPresence { AVAILABLE_NOW, BUSY, SCHEDULED_ONLY, OFFLINE }
enum class CallQuality { GOOD, UNSTABLE, AUDIO_ONLY }

data class Provider(
    val id: String,
    val name: String,
    val credential: String,
    val speciality: String,
    val available: Boolean,
    val initials: String,
    val presence: ProviderPresence = if (available) ProviderPresence.AVAILABLE_NOW else ProviderPresence.SCHEDULED_ONLY,
    val nextAvailableLabel: String = "Today"
)

data class Appointment(
    val id: String,
    val clientAlias: String,
    val provider: Provider,
    val dateLabel: String,
    val timeLabel: String,
    val reason: String,
    val status: AppointmentStatus,
    val bookingType: BookingType = BookingType.SCHEDULED,
    val consultationMode: ConsultationMode = ConsultationMode.VIDEO,
    val estimatedWaitMinutes: Int? = null,
    val roomName: String = "consultation_$id"
)

data class ConsultationRequest(
    val id: String,
    val clientAlias: String,
    val service: String,
    val reason: String,
    val mode: ConsultationMode,
    val requestedLabel: String,
    val estimatedDurationMinutes: Int = 20
)

data class AvailabilitySlot(
    val id: String,
    val dateLabel: String,
    val timeLabel: String,
    val providerId: String,
    val available: Boolean = true
)

data class MessagePreview(val sender: String, val message: String, val time: String, val unread: Boolean)

object DemoData {
    val amina = Provider(
        "p1",
        "Dr Amina Okafor",
        "Nurse (SRH)",
        "Sexual & reproductive health",
        true,
        "AO",
        ProviderPresence.AVAILABLE_NOW,
        "Available now"
    )
    val kaleb = Provider(
        "p2",
        "Kaleb Adeyemi",
        "Counsellor",
        "Relationships & wellbeing",
        true,
        "KA",
        ProviderPresence.AVAILABLE_NOW,
        "Available in about 8 min"
    )
    val naledi = Provider(
        "p3",
        "A. Naledi",
        "Clinical Officer",
        "STI support",
        false,
        "AN",
        ProviderPresence.SCHEDULED_ONLY,
        "Tomorrow at 09:00"
    )

    val appointments = listOf(
        Appointment(
            "a1",
            "River23",
            amina,
            "Today",
            "10:30",
            "Contraception advice",
            AppointmentStatus.CONFIRMED,
            BookingType.SCHEDULED,
            ConsultationMode.VIDEO
        ),
        Appointment(
            "a2",
            "BlueMoon",
            kaleb,
            "18 Jul",
            "14:00",
            "Relationship support",
            AppointmentStatus.UPCOMING,
            BookingType.SCHEDULED,
            ConsultationMode.AUDIO
        )
    )

    val immediateRequest = ConsultationRequest(
        id = "r1",
        clientAlias = "Hope17",
        service = "Sexual & reproductive health",
        reason = "Emergency contraception advice",
        mode = ConsultationMode.VIDEO,
        requestedLabel = "Requested 2 min ago"
    )

    val availabilitySlots = listOf(
        AvailabilitySlot("s1", "Today", "16:30", amina.id),
        AvailabilitySlot("s2", "Today", "17:00", amina.id),
        AvailabilitySlot("s3", "Tomorrow", "09:00", amina.id),
        AvailabilitySlot("s4", "Tomorrow", "10:30", kaleb.id),
        AvailabilitySlot("s5", "Friday", "14:00", naledi.id)
    )

    val messages = listOf(
        MessagePreview("Dr Amina Okafor", "Your care plan is ready.", "09:42", true),
        MessagePreview("VoiceLine support", "How did your consultation go?", "Yesterday", false)
    )
}