package io.github.crankshift.pairipblock;

import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import io.github.libxposed.api.XposedModule;

/**
 * Hooks {@code ActivityStarter.executeRequest} in system_server and blocks every launch of
 * PairIP's License screen. See docs/adr/0001-block-in-system-server.md.
 */
public final class ModuleMain extends XposedModule {

    private static final String TAG = "PairIPBlock";

    @Override
    public void onSystemServerStarting(SystemServerStartingParam param) {
        try {
            ClassLoader cl = param.getClassLoader();
            Class<?> requestClass =
                    Class.forName("com.android.server.wm.ActivityStarter$Request", false, cl);
            Method executeRequest = Class.forName("com.android.server.wm.ActivityStarter", false, cl)
                    .getDeclaredMethod("executeRequest", requestClass);
            Field intentField = requestClass.getDeclaredField("intent");
            intentField.setAccessible(true);

            hook(executeRequest)
                    .setExceptionMode(ExceptionMode.PROTECTIVE)
                    .intercept(chain -> {
                        Intent intent = (Intent) intentField.get(chain.getArg(0));
                        ComponentName component = intent != null ? intent.getComponent() : null;
                        Integer result = LaunchDecision.startResultFor(
                                component != null ? component.getClassName() : null);
                        if (result == null) {
                            return chain.proceed();
                        }
                        log(Log.INFO, TAG, "Blocked License screen for " + component.getPackageName());
                        return result;
                    });
            log(Log.INFO, TAG, "Hooked ActivityStarter.executeRequest");
        } catch (ReflectiveOperationException e) {
            log(Log.ERROR, TAG, "Could not hook ActivityStarter.executeRequest", e);
        }
    }
}
