package org.voiceline.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.voiceline.app.model.UserRole
import org.voiceline.app.ui.screens.*

object Routes {
    const val Splash="entry/launch"; const val Welcome="entry/welcome"; const val PrivacyFirst="entry/privacy-first"; const val SignIn="entry/sign-in"
    const val CreatePin="entry/create-pin"; const val Consent="entry/consent"; const val UrgentSupport="entry/urgent-support"; const val NotificationPrivacy="entry/notification-privacy"
    const val ClientHome="client/home"; const val Providers="client/find-care"; const val Book="client/book"; const val ConsultationDetail="client/consultation-detail"
    const val Appointments="client/my-care"; const val CareSummary="client/care-summary"; const val Prescriptions="client/prescriptions"; const val Profile="client/profile"
    const val DeviceCheck="client-call/device-check"; const val Waiting="client-call/waiting"; const val LiveCall="client-call/live"; const val Complete="client-call/complete"
    const val Incoming="client-call/incoming"; const val Permissions="client-call/permissions"; const val Connection="client-call/connection"; const val Safety="client-call/safety"
    const val ProviderHome="provider/home"; const val ProviderQueue="provider/queue"; const val ClientContext="provider/client-context"; const val Notes="provider/consultation-notes"
    const val Availability="provider/availability"; const val Referral="provider/referral"; const val FollowUps="provider/follow-ups"; const val Resources="provider/resources"
    const val Briefing="provider-call/briefing"; const val ProviderJoining="provider-call/joining"; const val ProviderCall="provider-call/live"; const val NotesDrawer="provider-call/notes-drawer"
    const val SecureBriefing="provider-call/secure-briefing"; const val SecureJoining="provider-call/secure-joining"; const val SecureCall="provider-call/secure-live"; const val ClinicalComplete="provider-call/clinical-complete"
    const val AdminHome="admin/overview"; const val Verification="admin/verification"; const val SafetyCentre="admin/safety"; const val Services="admin/services"
    const val UserManagement="admin/users"; const val Analytics="admin/analytics"; const val AuditLog="admin/audit-log"; const val Incident="admin/incident"
    const val Role="role"; const val RoleSignIn="entry/sign-in/{role}"; const val Messages="client/messages"; const val Index="screen-index"
    fun signIn(role: UserRole) = "entry/sign-in/${role.name.lowercase()}"
}

data class ScreenSpec(
    val number: Int, val route: String, val section: String, val header: String, val title: String, val subtitle: String,
    val cards: List<Triple<String,String,String?>>,
    val primaryLabel: String, val nextRoute: String,
    val secondaryLabel: String? = null, val notice: String? = null,
    val allowBack: Boolean = true, val showProfile: Boolean = false
)

private fun card(title:String, subtitle:String, trailing:String?=null)=Triple(title,subtitle,trailing)

val VoiceLineScreens = listOf(
    ScreenSpec(1,Routes.Splash,"ENTRY & PRIVACY","VoiceLine","Care starts with your voice","Private sexual and reproductive health support for young people.",listOf(card("Private by design","Your consultation details stay protected.")),"Get started",Routes.Welcome,allowBack=false),
    ScreenSpec(2,Routes.Welcome,"ENTRY & PRIVACY","Welcome","Speak freely. Get trusted care.","Connect with verified healthcare professionals in a calm, judgement-free space.",listOf(card("Chat or video","Choose what feels comfortable"),card("Youth-centred care","Advice made clear and respectful")),"Continue",Routes.PrivacyFirst,"Explore all 48 screens"),
    ScreenSpec(3,Routes.PrivacyFirst,"ENTRY & PRIVACY","Your privacy","You control what is shared","VoiceLine uses only the information needed to provide safe, appropriate care.",listOf(card("Private profile","Use a display name"),card("Protected sessions","Encrypted consultation rooms")),"I understand",Routes.SignIn,"Read privacy policy",notice="If you may be in immediate danger, use Urgent support without signing in."),
    ScreenSpec(4,Routes.SignIn,"ENTRY & PRIVACY","Sign in","Welcome back","Enter your mobile number or email to continue privately.",listOf(card("Mobile or email","you@example.com"),card("Password","••••••••")),"Sign in",Routes.CreatePin,"Use a one-time code"),
    ScreenSpec(5,Routes.CreatePin,"ENTRY & PRIVACY","Secure your account","Create a private PIN","Use four digits that are difficult for someone else to guess.",listOf(card("PIN","••••"),card("Confirm PIN","••••")),"Create PIN",Routes.Consent,"Skip for now"),
    ScreenSpec(6,Routes.Consent,"ENTRY & PRIVACY","Consent","Before you continue","Choose what you agree to. You can change these choices later.",listOf(card("Telehealth consultation","I agree","On"),card("Health information use","Required for care","On"),card("Anonymous service research","Optional","Off")),"Accept and continue",Routes.NotificationPrivacy),
    ScreenSpec(7,Routes.UrgentSupport,"ENTRY & PRIVACY","Urgent support","Are you safe right now?","VoiceLine is not an emergency service. Get immediate help when you need it.",listOf(card("Call emergency services","Immediate danger","Call"),card("Talk to a counsellor","Confidential crisis support","Open")),"Return to VoiceLine",Routes.Welcome),
    ScreenSpec(8,Routes.NotificationPrivacy,"ENTRY & PRIVACY","Notification privacy","Choose discreet alerts","Control how VoiceLine appears on your lock screen.",listOf(card("Private wording","Show “You have an update”","On"),card("Hide previews","Do not show message content","On")),"Save preferences",Routes.ClientHome),

    ScreenSpec(9,Routes.ClientHome,"CLIENT CARE","Home","Good morning, River","What would you like support with today?",listOf(card("Next consultation","Today, 14:30 · Amina Okafor","Prepare"),card("Find care","Browse confidential services","Open"),card("Messages","1 private update","View")),"Find care",Routes.Providers,showProfile=true),
    ScreenSpec(10,Routes.Providers,"CLIENT CARE","Find care","How can we support you?","Choose a topic. You can explain more privately to your provider.",listOf(card("Contraception","Explore options"),card("STI support","Testing, symptoms and treatment"),card("Period health","Cycles, pain and wellbeing"),card("Relationships","Consent and healthy relationships")),"View available providers",Routes.Book),
    ScreenSpec(11,Routes.Book,"CLIENT CARE","Book consultation","Choose a time","Times shown in your local timezone.",listOf(card("Amina Okafor","Nurse · Youth sexual health","4.9"),card("Today · 14:30","Video · 30 minutes","Select"),card("Tomorrow · 09:00","Chat · 30 minutes","Select")),"Confirm consultation",Routes.ConsultationDetail),
    ScreenSpec(12,Routes.ConsultationDetail,"CLIENT CARE","Consultation","You’re booked","Amina Okafor · Today at 14:30",listOf(card("Video consultation","Private room opens 10 minutes before"),card("Your topic","Contraception advice","Edit"),card("Reminder","Discreet notification enabled","On")),"Prepare to join",Routes.DeviceCheck,"Reschedule"),
    ScreenSpec(13,Routes.Appointments,"CLIENT CARE","My care","Your care in one place","Review upcoming consultations and previous advice.",listOf(card("Today · 14:30","Amina Okafor · Video","Upcoming"),card("12 May","STI support · Care summary","Complete")),"Open next consultation",Routes.ConsultationDetail),
    ScreenSpec(14,Routes.CareSummary,"CLIENT CARE","Care summary","Your consultation summary","Advice shared by Amina Okafor on 12 May.",listOf(card("What we discussed","Contraception options and preferences"),card("Next steps","Review the options and follow up in 2 weeks"),card("Private message","Ask your care team a question","Open")),"View prescriptions",Routes.Prescriptions),
    ScreenSpec(15,Routes.Prescriptions,"CLIENT CARE","Prescriptions & referrals","Your next steps","Secure care items from your provider.",listOf(card("Prescription","Combined oral contraceptive","Active"),card("Referral","Community youth clinic · Lab test","Pending")),"Back to my care",Routes.Appointments),
    ScreenSpec(16,Routes.Profile,"CLIENT CARE","Profile & privacy","Your account","Control your identity, access and discreet notifications.",listOf(card("Display name","River23","Edit"),card("PIN and biometrics","PIN enabled","Manage"),card("Notification privacy","Previews hidden","Manage"),card("Delete account","Download data first","Open")),"Save changes",Routes.ClientHome),

    ScreenSpec(17,Routes.DeviceCheck,"CLIENT CONSULTATION","Device check","Let’s get you ready","Check camera, microphone and connection before joining.",listOf(card("Camera","Working","Ready"),card("Microphone","Working","Ready"),card("Connection","Strong","Ready")),"Continue",Routes.Waiting,"Join by audio only"),
    ScreenSpec(18,Routes.Waiting,"CLIENT CONSULTATION","Private waiting room","Amina will join shortly","You are the only person visible until your provider enters.",listOf(card("Camera and microphone","Both are on","Ready"),card("Estimated wait","Less than 2 minutes","Live")),"Enter consultation",Routes.LiveCall,"Leave waiting room",notice="Use headphones and find a private place if possible."),
    ScreenSpec(19,Routes.LiveCall,"CLIENT CONSULTATION","Live consultation","Amina Okafor","Nurse · Connected securely · 08:42",listOf(card("Video","Camera on","On"),card("Microphone","You are unmuted","On"),card("Private chat","Send a message","Open")),"End consultation",Routes.Complete,"Safety options"),
    ScreenSpec(20,Routes.Complete,"CLIENT CONSULTATION","Session complete","You’re all set","Your care summary will be ready shortly.",listOf(card("How was your consultation?","Your feedback is anonymous","Rate"),card("Follow-up","Suggested in 2 weeks","View")),"View care summary",Routes.CareSummary,"Done"),
    ScreenSpec(21,Routes.Incoming,"CLIENT CONSULTATION","Incoming consultation","Amina Okafor is calling","Your scheduled private consultation is ready.",listOf(card("Video call","Camera preview stays private until accepted")),"Accept",Routes.Permissions,"Decline"),
    ScreenSpec(22,Routes.Permissions,"CLIENT CONSULTATION","Permissions needed","Allow camera and microphone","VoiceLine uses these only during your consultation.",listOf(card("Camera","For video consultations","Allow"),card("Microphone","For speaking with your provider","Allow")),"Allow and continue",Routes.Waiting,"Continue with chat"),
    ScreenSpec(23,Routes.Connection,"CLIENT CONSULTATION","Connection unstable","We’re keeping you connected","Your video quality has been reduced to protect the conversation.",listOf(card("Switch to audio","Uses less data","Recommended"),card("Reconnect video","Try when connection improves","Try")),"Continue with audio",Routes.LiveCall,"Leave consultation"),
    ScreenSpec(24,Routes.Safety,"CLIENT CONSULTATION","Safety support","Your safety comes first","Choose a quiet action. Your provider will not be alerted unless you ask.",listOf(card("Leave quietly","Close the consultation"),card("Get urgent support","Open emergency options"),card("Report a concern","Contact safeguarding team")),"Return to consultation",Routes.LiveCall,"Leave quietly"),

    ScreenSpec(25,Routes.ProviderHome,"PROVIDER WORKSPACE","Provider home","Good morning, Amina","Your consultations and clinical tasks for today.",listOf(card("Next client","River23 · 14:30","Briefing"),card("Waiting now","2 clients","Open"),card("Follow-ups","4 due today","Review")),"Open queue",Routes.ProviderQueue,showProfile=true),
    ScreenSpec(26,Routes.ProviderQueue,"PROVIDER WORKSPACE","Consultation queue","Clients waiting","Prioritised by appointment time and safety needs.",listOf(card("River23","Contraception · Waiting 2 min","Open"),card("StarGirl","Relationship support · 09 min","Open"),card("BlueMoon","STI support · Scheduled 15:00","Later")),"Open client context",Routes.ClientContext),
    ScreenSpec(27,Routes.ClientContext,"PROVIDER WORKSPACE","Client context","River23","Only information relevant to this consultation is shown.",listOf(card("Reason for visit","Contraception advice"),card("Preferences","Video · English · She/her"),card("Safety notes","No active alerts","Clear")),"Review briefing",Routes.Briefing),
    ScreenSpec(28,Routes.Notes,"PROVIDER WORKSPACE","Consultation notes","Document the visit","Clinical notes are private and auditable.",listOf(card("Presenting need","Contraception counselling"),card("Assessment","Add clinical assessment","Edit"),card("Plan","Add advice and follow-up","Edit")),"Save notes",Routes.ClinicalComplete,"Save draft"),
    ScreenSpec(29,Routes.Availability,"PROVIDER WORKSPACE","Availability","Manage your schedule","Set consultation hours and temporary pauses.",listOf(card("Today","Online until 17:00","Edit"),card("Tomorrow","09:00–16:00","Edit"),card("New bookings","Accepting clients","On")),"Save availability",Routes.ProviderHome),
    ScreenSpec(30,Routes.Referral,"PROVIDER WORKSPACE","Referral builder","Create secure referral","Share only the information required by the receiving service.",listOf(card("Service","Community youth clinic","Change"),card("Reason","Laboratory STI screening","Edit"),card("Client consent","Confirmed","Yes")),"Send referral",Routes.FollowUps,"Save draft"),
    ScreenSpec(31,Routes.FollowUps,"PROVIDER WORKSPACE","Follow-ups","Tasks due","Keep care moving after consultations.",listOf(card("River23","Check-in due in 14 days","Schedule"),card("QuietOne","Referral status update","Review"),card("StarGirl","Safety check-in today","Priority")),"Open first task",Routes.ClientContext),
    ScreenSpec(32,Routes.Resources,"PROVIDER WORKSPACE","Clinical resources","Trusted guidance","Approved youth-friendly clinical and safeguarding resources.",listOf(card("Contraception guide","Updated May 2026","Open"),card("STI protocols","Clinical pathway","Open"),card("Safeguarding protocol","Escalation steps","Open")),"Return home",Routes.ProviderHome),

    ScreenSpec(33,Routes.Briefing,"PROVIDER CONSULTATION","Session briefing","River23 · Contraception","Review context before entering the private room.",listOf(card("Consent","Telehealth consent confirmed","Ready"),card("Client preference","Clear, non-judgemental advice"),card("Safety check","No current escalation","Clear")),"Open consultation room",Routes.ProviderJoining),
    ScreenSpec(34,Routes.ProviderJoining,"PROVIDER CONSULTATION","Client joining","Prepare the room","River23 has been notified that you are ready.",listOf(card("Camera","Working","Ready"),card("Microphone","Working","Ready"),card("Clinical notes","Secure draft opened","Ready")),"Start consultation",Routes.ProviderCall,"Return to queue"),
    ScreenSpec(35,Routes.ProviderCall,"PROVIDER CONSULTATION","Live consultation","River23","Connected securely · 08:42",listOf(card("Clinical notes","Open beside call","Open"),card("Share resource","Send approved information","Share"),card("Safety protocol","Discreet support controls","Open")),"End and document",Routes.NotesDrawer),
    ScreenSpec(36,Routes.NotesDrawer,"PROVIDER CONSULTATION","Notes drawer","Consultation in progress","Document without leaving the secure call.",listOf(card("Presenting need","Contraception options"),card("Advice shared","Add note","Edit"),card("Follow-up","2 weeks","Edit")),"Save and return to call",Routes.ProviderCall,"End consultation"),
    ScreenSpec(37,Routes.SecureBriefing,"PROVIDER CONSULTATION","Secure briefing","Sensitive consultation","Additional privacy and safeguarding controls are active.",listOf(card("Identity display","Client alias only","Protected"),card("Recording","Disabled","Off"),card("Safety pathway","Ready","Open")),"Continue securely",Routes.SecureJoining),
    ScreenSpec(38,Routes.SecureJoining,"PROVIDER CONSULTATION","Secure room","Client joining privately","Do not say identifying information until the client confirms privacy.",listOf(card("Privacy check","Ask whether it is safe to speak"),card("Quiet exit","Enabled for client","On")),"Begin privacy check",Routes.SecureCall),
    ScreenSpec(39,Routes.SecureCall,"PROVIDER CONSULTATION","Secure consultation","QuietOne","Protected identity · Connected securely",listOf(card("Privacy confirmed","Safe to continue","Yes"),card("Safety plan","Open discreetly","Open"),card("Secure notes","Restricted access","Open")),"End and complete notes",Routes.ClinicalComplete),
    ScreenSpec(40,Routes.ClinicalComplete,"PROVIDER CONSULTATION","Clinical notes","Complete documentation","Finish the care record and assign next actions.",listOf(card("Consultation summary","Complete","Ready"),card("Prescription or referral","Referral created","Ready"),card("Follow-up","Assigned for 14 days","Ready")),"Sign and complete",Routes.ProviderHome,"Save draft"),

    ScreenSpec(41,Routes.AdminHome,"ADMIN & GOVERNANCE","Admin overview","Good morning, Admin","Here’s what needs attention across VoiceLine.",listOf(card("Active consultations","128","Live"),card("Providers online","42","Online"),card("Waiting clients","37","Review"),card("Safety escalations","6","Priority")),"Review provider verifications",Routes.Verification,showProfile=true),
    ScreenSpec(42,Routes.Verification,"ADMIN & GOVERNANCE","Provider verification","Amina Okafor","Nurse (SRH) · Applicant ID PV-2025-0412",listOf(card("Professional certificate","Verified","Valid"),card("Practice licence","Verified","Valid"),card("Government ID","Verified","Match"),card("Safeguarding training","Completed","Valid")),"Approve provider",Routes.AdminHome,"Request information"),
    ScreenSpec(43,Routes.SafetyCentre,"ADMIN & GOVERNANCE","Safety centre","Active escalations","Review and assign safeguarding concerns promptly.",listOf(card("River23","Suicidal thoughts · 12 min ago","Critical"),card("StarGirl","Intimate partner violence","High"),card("BlueMoon","Coercive sexual experience","High")),"Open escalation protocol",Routes.Incident),
    ScreenSpec(44,Routes.Services,"ADMIN & GOVERNANCE","Service controls","Service availability","Manage categories, providers, waiting times and client notices.",listOf(card("Contraception","12 online · 8 min wait","On"),card("STI support","9 online · 12 min wait","On"),card("Period health","8 online · 10 min wait","On")),"Publish changes",Routes.AdminHome),
    ScreenSpec(45,Routes.UserManagement,"ADMIN & GOVERNANCE","User management","Accounts and access","Find users, manage roles and review access status.",listOf(card("Amina Okafor","Provider · Active","Open"),card("River23","Client · Active","Open"),card("T. Moyo","Safety lead · Active","Open")),"Invite team member",Routes.AdminHome),
    ScreenSpec(46,Routes.Analytics,"ADMIN & GOVERNANCE","Platform analytics","Care access this month","Privacy-preserving operational and service insights.",listOf(card("Consultations completed","2,481","+12%"),card("Median wait time","9 min","-3 min"),card("Client satisfaction","4.8 / 5","Stable"),card("Follow-up completed","86%","+4%")),"Export report",Routes.AdminHome),
    ScreenSpec(47,Routes.AuditLog,"ADMIN & GOVERNANCE","Audit log","Security and clinical events","Every privileged action is timestamped and attributable.",listOf(card("Provider approved","Amina Okafor · by Admin","09:42"),card("Safety record opened","Incident VL-2041 · T. Moyo","09:31"),card("Service notice updated","Contraception · Admin","09:27")),"Open latest event",Routes.Incident),
    ScreenSpec(48,Routes.Incident,"ADMIN & GOVERNANCE","Incident detail","VL-2041 · Critical","Client River23 · Created 12 minutes ago",listOf(card("Concern","Suicidal thoughts"),card("Assigned lead","T. Moyo","Active"),card("Protocol","Immediate risk assessment","Open"),card("Audit trail","4 recorded actions","View")),"Record next action",Routes.SafetyCentre,"Close incident",notice="Access to this record is restricted and fully audited.")
)

@Composable
fun VoiceLineApp(navController: NavHostController = rememberNavController()) {
    NavHost(navController, startDestination = Routes.Splash) {
        val entryRoutes = VoiceLineScreens.filter { it.number in 1..8 }.map { it.route }.toSet()
        val purposeBuiltRoutes = setOf(
            Routes.ClientHome, Routes.Providers, Routes.Appointments, Routes.Messages, Routes.Profile,
            Routes.ProviderHome, Routes.AdminHome, Routes.Verification, Routes.SafetyCentre, Routes.Services
        )
        val interactiveRoutes = setOf(
            Routes.DeviceCheck, Routes.Permissions, Routes.Waiting, Routes.LiveCall,
            Routes.Connection, Routes.Safety, Routes.Complete, Routes.Briefing,
            Routes.ProviderCall, Routes.ClinicalComplete
        )
        val explicitlyRegistered = entryRoutes + purposeBuiltRoutes + interactiveRoutes

        VoiceLineScreens.filterNot { it.route in explicitlyRegistered }.forEach { spec ->
            composable(spec.route) { JourneyScreen(navController, spec) }
        }
        VoiceLineScreens.filter { it.number in 1..8 }.forEach { spec ->
            composable(spec.route) { FunctionalEntryScreen(navController, spec) }
        }

        composable(
            route = Routes.RoleSignIn,
            arguments = listOf(navArgument("role") { type = NavType.StringType })
        ) { backStackEntry ->
            val role = when (backStackEntry.arguments?.getString("role")) {
                "provider" -> UserRole.PROVIDER
                "admin" -> UserRole.ADMIN
                else -> UserRole.CLIENT
            }
            val signInSpec = VoiceLineScreens.first { it.number == 4 }
            FunctionalEntryScreen(navController, signInSpec, role)
        }

        composable(Routes.ClientHome) { ClientHomeScreen(navController) }
        composable(Routes.Providers) { ProvidersScreen(navController) }
        composable(Routes.Appointments) { AppointmentsScreen(navController) }
        composable(Routes.Messages) { MessagesScreen(navController) }
        composable(Routes.Profile) { ProfileScreen(navController) }

        composable(Routes.ProviderHome) { ProviderHomeScreen(navController) }

        composable(Routes.AdminHome) { AdminHomeScreen(navController) }
        composable(Routes.Verification) { VerificationScreen(navController) }
        composable(Routes.SafetyCentre) { SafetyCentreScreen(navController) }
        composable(Routes.Services) { ServiceControlsScreen(navController) }

        composable(Routes.DeviceCheck) { DeviceCheckScreen(navController) }
        composable(Routes.Permissions) { PermissionsScreen(navController) }
        composable(Routes.Waiting) { WaitingRoomScreen(navController) }
        composable(Routes.LiveCall) { LiveCallScreen(navController, providerMode = false) }
        composable(Routes.Connection) { ConnectionScreen(navController) }
        composable(Routes.Safety) { SafetySupportScreen(navController) }
        composable(Routes.Complete) { SessionCompleteScreen(navController) }
        composable(Routes.Briefing) { SessionBriefingScreen(navController) }
        composable(Routes.ProviderCall) { LiveCallScreen(navController, providerMode = true) }
        composable(Routes.ClinicalComplete) { ClinicalNotesScreen(navController) }

        composable(Routes.Index) { ScreenIndexScreen(navController, VoiceLineScreens) }
        composable(Routes.Role) { RoleGatewayScreen(navController) }
    }
}
