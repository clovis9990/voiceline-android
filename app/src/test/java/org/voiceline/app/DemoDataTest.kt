package org.voiceline.app

import org.junit.Assert.assertTrue
import org.junit.Test
import org.voiceline.app.model.DemoData

class DemoDataTest {
    @Test
    fun demoAppointmentsAlwaysHaveAProvider() {
        assertTrue(DemoData.appointments.all { it.provider.name.isNotBlank() })
    }
}
