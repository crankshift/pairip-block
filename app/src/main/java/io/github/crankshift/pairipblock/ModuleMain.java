package io.github.crankshift.pairipblock;

import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import io.github.libxposed.api.XposedModule;

/**
 * Hooks {@code ActivityStarter.executeRequest} in system_server and Blocks every launch of
 * PairIP's License screen. See docs/adr/0001-block-in-system-server.md.
 */
public final class ModuleMain extends XposedModule {

    private static final String TAG = "PairIPBlock";

    @Override
    public void onSystemServerStarting(SystemServerStartingParam param) {
        try {
            ClassLoader systemServerClassLoader = param.getClassLoader();
            Class<?> requestClass = Class.forName(
                    "com.android.server.wm.ActivityStarter$Request", false, systemServerClassLoader);
            Method executeRequest = Class.forName(
                            "com.android.server.wm.ActivityStarter", false, systemServerClassLoader)
                    .getDeclaredMethod("executeRequest", requestClass);
            Field intentField = requestClass.getDeclaredField("intent");
            intentField.setAccessible(true);

            hook(executeRequest)
                    .setExceptionMode(ExceptionMode.PROTECTIVE)
                    .intercept(new LicenseScreenHooker(
                            request -> launchTarget((Intent) intentField.get(request)),
                            pkg -> log(Log.INFO, TAG, "Blocked License screen for " + pkg)));
            log(Log.INFO, TAG, "Hooked ActivityStarter.executeRequest");
        } catch (ReflectiveOperationException e) {
            log(Log.ERROR, TAG, "Could not hook ActivityStarter.executeRequest", e);
        }
    }

    private static LaunchTarget launchTarget(Intent intent) {
        ComponentName component = intent != null ? intent.getComponent() : null;
        return component != null
                ? new LaunchTarget(component.getPackageName(), component.getClassName())
                : null;
    }
}
