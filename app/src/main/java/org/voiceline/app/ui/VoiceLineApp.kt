package org.voiceline.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.voiceline.app.model.UserRole
import org.voiceline.app.ui.screens.*

object Routes {
    const val Splash = "splash"
    const val Welcome = "welcome"
    const val Role = "role"
    const val SignIn = "signin/{role}"
    const val ClientHome = "client/home"
    const val Providers = "client/providers"
    const val Appointments = "client/appointments"
    const val Messages = "client/messages"
    const val Profile = "client/profile"
    const val ConsultationChoice = "consultation/choice"
    const val ConsultNow = "consultation/now"
    const val ImmediateWaiting = "consultation/now/waiting"
    const val BookLater = "consultation/schedule"
    const val DeviceCheck = "call/device-check"
    const val Permissions = "call/permissions"
    const val Waiting = "call/waiting"
    const val LiveCall = "call/live"
    const val Connection = "call/connection"
    const val Safety = "call/safety"
    const val Complete = "call/complete"
    const val ProviderHome = "provider/home"
    const val Briefing = "provider/briefing"
    const val ProviderCall = "provider/call"
    const val Notes = "provider/notes"
    const val AdminHome = "admin/home"
    const val Verification = "admin/verification"
    const val SafetyCentre = "admin/safety"
    const val Services = "admin/services"

    fun signIn(role: UserRole) = "signin/${role.name.lowercase()}"
}

@Composable
fun VoiceLineApp(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen {
                navController.navigate(Routes.Welcome) {
                    popUpTo(Routes.Splash) { inclusive = true }
                }
            }
        }
        composable(Routes.Welcome) { WelcomeScreen(onContinue = { navController.navigate(Routes.Role) }) }
        composable(Routes.Role) {
            RoleScreen(
                onRole = { navController.navigate(Routes.signIn(it)) },
                onDemo = {
                    navController.navigate(Routes.ClientHome) {
                        popUpTo(Routes.Welcome) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.SignIn) { backStack ->
            val role = when (backStack.arguments?.getString("role")) {
                "provider" -> UserRole.PROVIDER
                "admin" -> UserRole.ADMIN
                else -> UserRole.CLIENT
            }
            SignInScreen(role, onBack = navController::popBackStack) {
                val target = when (role) {
                    UserRole.CLIENT -> Routes.ClientHome
                    UserRole.PROVIDER -> Routes.ProviderHome
                    UserRole.ADMIN -> Routes.AdminHome
                }
                navController.navigate(target) {
                    popUpTo(Routes.Welcome) { inclusive = true }
                }
            }
        }

        composable(Routes.ClientHome) { ClientHomeScreen(navController) }
        composable(Routes.Providers) { ProvidersScreen(navController) }
        composable(Routes.Appointments) { AppointmentsScreen(navController) }
        composable(Routes.Messages) { MessagesScreen(navController) }
        composable(Routes.Profile) { ProfileScreen(navController) }
        composable(Routes.ConsultationChoice) { ConsultationChoiceScreen(navController) }
        composable(Routes.ConsultNow) { ConsultNowScreen(navController) }
        composable(Routes.ImmediateWaiting) { ImmediateWaitingScreen(navController) }
        composable(Routes.BookLater) { BookLaterScreen(navController) }
        composable(Routes.DeviceCheck) { DeviceCheckScreen(navController) }
        composable(Routes.Permissions) { PermissionsScreen(navController) }
        composable(Routes.Waiting) { WaitingRoomScreen(navController) }
        composable(Routes.LiveCall) { LiveCallScreen(navController, providerMode = false) }
        composable(Routes.Connection) { ConnectionScreen(navController) }
        composable(Routes.Safety) { SafetySupportScreen(navController) }
        composable(Routes.Complete) { SessionCompleteScreen(navController) }

        composable(Routes.ProviderHome) { ProviderHomeScreen(navController) }
        composable(Routes.Briefing) { SessionBriefingScreen(navController) }
        composable(Routes.ProviderCall) { LiveCallScreen(navController, providerMode = true) }
        composable(Routes.Notes) { ClinicalNotesScreen(navController) }

        composable(Routes.AdminHome) { AdminHomeScreen(navController) }
        composable(Routes.Verification) { VerificationScreen(navController) }
        composable(Routes.SafetyCentre) { SafetyCentreScreen(navController) }
        composable(Routes.Services) { ServiceControlsScreen(navController) }
    }
}