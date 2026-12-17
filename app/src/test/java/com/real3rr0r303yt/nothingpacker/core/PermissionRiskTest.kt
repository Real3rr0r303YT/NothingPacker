package com.real3rr0r303yt.nothingpacker.core

import com.real3rr0r303yt.nothingpacker.core.analysis.PermissionRisk
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PermissionRiskTest {

    @Test fun `flags runtime, special and iOS privacy permissions`() {
        assertTrue(PermissionRisk.isSensitive("android.permission.CAMERA"))
        assertTrue(PermissionRisk.isSensitive("android.permission.SYSTEM_ALERT_WINDOW"))
        assertTrue(PermissionRisk.isSensitive("NSLocationWhenInUseUsageDescription"))
        assertFalse(PermissionRisk.isSensitive("android.permission.INTERNET"))
        assertFalse(PermissionRisk.isSensitive("com.example.CAMERA"))
    }

    @Test fun `sorts sensitive first and keeps order inside groups`() {
        val input = listOf("android.permission.INTERNET", "android.permission.READ_SMS", "android.permission.VIBRATE", "android.permission.CAMERA")
        assertEquals(
            listOf("android.permission.READ_SMS", "android.permission.CAMERA", "android.permission.INTERNET", "android.permission.VIBRATE"),
            PermissionRisk.sortedByRisk(input) { it },
        )
    }
}
