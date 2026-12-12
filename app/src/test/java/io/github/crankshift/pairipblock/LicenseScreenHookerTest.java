package io.github.crankshift.pairipblock;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.lang.reflect.Executable;
import java.util.ArrayList;
import java.util.List;

import io.github.libxposed.api.XposedInterface;

public class LicenseScreenHookerTest {

    private static final Object REQUEST = new Object();

    @Test
    public void licenseScreenRequestReturnsStartAbortedWithoutProceeding() throws Throwable {
        FakeChain chain = new FakeChain(REQUEST, 0);
        LicenseScreenHooker hooker = new LicenseScreenHooker(
                request -> new LaunchTarget("com.example.paid",
                        "com.pairip.licensecheck.LicenseActivity"),
                pkg -> {});

        Object result = hooker.intercept(chain);

        assertEquals(102, result);
        assertFalse(chain.proceeded);
    }

    @Test
    public void blockReportsTheAppPackage() throws Throwable {
        List<String> blocked = new ArrayList<>();
        LicenseScreenHooker hooker = new LicenseScreenHooker(
                request -> new LaunchTarget("com.example.paid",
                        "com.pairip.licensecheck.LicenseActivity"),
                blocked::add);

        hooker.intercept(new FakeChain(REQUEST, 0));

        assertEquals(List.of("com.example.paid"), blocked);
    }

    @Test
    public void otherRequestsProceedAndKeepTheOriginalResult() throws Throwable {
        Object originalResult = new Object();
        FakeChain chain = new FakeChain(REQUEST, originalResult);
        LicenseScreenHooker hooker = new LicenseScreenHooker(
                request -> new LaunchTarget("com.example.app", "com.example.app.MainActivity"),
                pkg -> {});

        Object result = hooker.intercept(chain);

        assertTrue(chain.proceeded);
        assertSame(originalResult, result);
    }

    @Test
    public void implicitLaunchesProceed() throws Throwable {
        FakeChain chain = new FakeChain(REQUEST, 0);
        LicenseScreenHooker hooker = new LicenseScreenHooker(request -> null, pkg -> {});

        hooker.intercept(chain);

        assertTrue(chain.proceeded);
    }

    /** The framework's PROTECTIVE mode runs the original method when the hooker throws. */
    @Test
    public void unreadableRequestErrorReachesTheFramework() {
        FakeChain chain = new FakeChain(REQUEST, 0);
        LicenseScreenHooker hooker = new LicenseScreenHooker(
                request -> { throw new NoSuchFieldException("intent"); }, pkg -> {});

        assertThrows(NoSuchFieldException.class, () -> hooker.intercept(chain));
        assertFalse(chain.proceeded);
    }

    /** Stands in for the libxposed chain around ActivityStarter.executeRequest(Request). */
    static final class FakeChain implements XposedInterface.Chain {
        private final Object request;
        private final Object originalResult;
        boolean proceeded;

        FakeChain(Object request, Object originalResult) {
            this.request = request;
            this.originalResult = originalResult;
        }

        @Override public Executable getExecutable() { return null; }
        @Override public Object getThisObject() { return null; }
        @Override public List<Object> getArgs() { return List.of(request); }
        @Override public Object getArg(int index) { return getArgs().get(index); }

        @Override public Object proceed() {
            proceeded = true;
            return originalResult;
        }

        @Override public Object proceed(Object[] args) { return proceed(); }
        @Override public Object proceedWith(Object thisObject) { return proceed(); }
        @Override public Object proceedWith(Object thisObject, Object[] args) { return proceed(); }
    }
}
