package io.github.crankshift.pairipblock;

import java.util.function.Consumer;

import io.github.libxposed.api.XposedInterface;

/** Interceptor for {@code ActivityStarter.executeRequest(Request)} that Blocks the License screen. */
public final class LicenseScreenHooker implements XposedInterface.Hooker {

    /** Reads the launch target out of an {@code ActivityStarter$Request}. */
    @FunctionalInterface
    public interface TargetReader {
        /** @return the explicit target, or {@code null} for an implicit launch. */
        LaunchTarget read(Object request) throws Exception;
    }

    private final TargetReader targetReader;
    private final Consumer<String> onBlocked;

    /** @param onBlocked receives the package name of each app whose License screen was Blocked */
    public LicenseScreenHooker(TargetReader targetReader, Consumer<String> onBlocked) {
        this.targetReader = targetReader;
        this.onBlocked = onBlocked;
    }

    @Override
    public Object intercept(XposedInterface.Chain chain) throws Throwable {
        LaunchTarget target = targetReader.read(chain.getArg(0));
        if (target == null) {
            return chain.proceed();
        }
        Integer result = LaunchDecision.startResultFor(target.className());
        if (result == null) {
            return chain.proceed();
        }
        onBlocked.accept(target.packageName());
        return result;
    }
}
