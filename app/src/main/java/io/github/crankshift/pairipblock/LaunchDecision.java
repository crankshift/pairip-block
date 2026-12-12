package io.github.crankshift.pairipblock;

/** Decides what happens to an activity launch, given the class name being launched. */
public final class LaunchDecision {

    /** PairIP's "Get this app from Play" screen. */
    static final String LICENSE_SCREEN = "com.pairip.licensecheck.LicenseActivity";

    /** ActivityManager.START_ABORTED: silent cancel, the caller sees no error. */
    static final int START_ABORTED = 102;

    private LaunchDecision() {}

    /**
     * @return the start result to return instead of launching, or {@code null} to let the
     *     launch through.
     */
    public static Integer startResultFor(String className) {
        return LICENSE_SCREEN.equals(className) ? START_ABORTED : null;
    }
}
