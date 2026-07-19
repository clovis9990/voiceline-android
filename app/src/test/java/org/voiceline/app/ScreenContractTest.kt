package org.voiceline.app

import org.junit.Assert.assertEquals
import org.junit.Test
import org.voiceline.app.model.UserRole
import org.voiceline.app.ui.Routes
import org.voiceline.app.ui.VoiceLineScreens

class ScreenContractTest {
    @Test
    fun acceptedScreenContractContains48UniqueRoutes() {
        assertEquals(48, VoiceLineScreens.size)
        assertEquals(48, VoiceLineScreens.map { it.route }.distinct().size)
        assertEquals((1..48).toList(), VoiceLineScreens.map { it.number })
    }

    @Test
    fun criticalDestinationsHaveUniqueRoutes() {
        val routes = listOf(
            Routes.ClientHome, Routes.Providers, Routes.Appointments,
            Routes.Messages, Routes.CareSummary, Routes.Profile,
            Routes.ProviderHome, Routes.AdminHome
        )
        assertEquals(routes.size, routes.distinct().size)
    }

    @Test
    fun roleSignInRoutesRetainSelectedRole() {
        assertEquals("entry/sign-in/client", Routes.signIn(UserRole.CLIENT))
        assertEquals("entry/sign-in/provider", Routes.signIn(UserRole.PROVIDER))
        assertEquals("entry/sign-in/admin", Routes.signIn(UserRole.ADMIN))
    }

    @Test
    fun everyRoleFamilyIsPresent() {
        assertEquals(8, VoiceLineScreens.count { it.section == "ENTRY & PRIVACY" })
        assertEquals(8, VoiceLineScreens.count { it.section == "CLIENT CARE" })
        assertEquals(8, VoiceLineScreens.count { it.section == "CLIENT CONSULTATION" })
        assertEquals(8, VoiceLineScreens.count { it.section == "PROVIDER WORKSPACE" })
        assertEquals(8, VoiceLineScreens.count { it.section == "PROVIDER CONSULTATION" })
        assertEquals(8, VoiceLineScreens.count { it.section == "ADMIN & GOVERNANCE" })
    }
}
