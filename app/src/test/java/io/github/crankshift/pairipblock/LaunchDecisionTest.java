package io.github.crankshift.pairipblock;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class LaunchDecisionTest {

    /** ActivityManager.START_ABORTED in AOSP (FIRST_START_NON_FATAL_ERROR_CODE 100 + 2). */
    private static final int START_ABORTED = 102;

    @Test
    public void licenseScreenLaunchIsBlockedWithStartAborted() {
        assertEquals(Integer.valueOf(START_ABORTED),
                LaunchDecision.startResultFor("com.pairip.licensecheck.LicenseActivity"));
    }

    @Test
    public void ordinaryActivityLaunchGoesThrough() {
        assertNull(LaunchDecision.startResultFor("com.example.app.MainActivity"));
    }

    @Test
    public void launchWithoutExplicitComponentGoesThrough() {
        assertNull(LaunchDecision.startResultFor(null));
    }

    @Test
    public void lookAlikeClassNamesGoThrough() {
        assertNull(LaunchDecision.startResultFor("com.pairip.licensecheck.LicenseActivity2"));
        assertNull(LaunchDecision.startResultFor("com.example.licensecheck.LicenseActivity"));
        assertNull(LaunchDecision.startResultFor("LicenseActivity"));
    }
}
