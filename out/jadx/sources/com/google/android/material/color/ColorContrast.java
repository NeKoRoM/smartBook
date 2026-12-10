package com.google.android.material.color;

import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ColorContrast {

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static class ColorContrastActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b */
        private final Set f82904b;

        /* JADX INFO: renamed from: c */
        private final ColorContrastOptions f82905c;

        /* JADX INFO: renamed from: d */
        private UiModeManager.ContrastChangeListener f82906d;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            this.f82904b.remove(activity);
            UiModeManager uiModeManager = (UiModeManager) activity.getSystemService("uimode");
            if (uiModeManager == null || this.f82906d == null || !this.f82904b.isEmpty()) {
                return;
            }
            uiModeManager.removeContrastChangeListener(this.f82906d);
            this.f82906d = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            UiModeManager uiModeManager = (UiModeManager) activity.getSystemService("uimode");
            if (uiModeManager != null && this.f82904b.isEmpty() && this.f82906d == null) {
                this.f82906d = new UiModeManager.ContrastChangeListener() { // from class: com.google.android.material.color.ColorContrast.ColorContrastActivityLifecycleCallbacks.1
                    @Override // android.app.UiModeManager.ContrastChangeListener
                    public void onContrastChanged(float f3) {
                        Iterator it = ColorContrastActivityLifecycleCallbacks.this.f82904b.iterator();
                        while (it.hasNext()) {
                            ((Activity) it.next()).recreate();
                        }
                    }
                };
                uiModeManager.addContrastChangeListener(ContextCompat.getMainExecutor(activity.getApplicationContext()), this.f82906d);
            }
            this.f82904b.add(activity);
            if (uiModeManager != null) {
                ColorContrast.m75840a(activity, this.f82905c);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75840a(Activity activity, ColorContrastOptions colorContrastOptions) {
        int iM75841b;
        if (m75842c() && (iM75841b = m75841b(activity, colorContrastOptions)) != 0) {
            ThemeUtils.m75916a(activity, iM75841b);
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m75841b(Context context, ColorContrastOptions colorContrastOptions) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (m75842c() && uiModeManager != null) {
            float contrast = uiModeManager.getContrast();
            int iM75845b = colorContrastOptions.m75845b();
            int iM75844a = colorContrastOptions.m75844a();
            if (contrast >= 0.6666667f) {
                return iM75844a == 0 ? iM75845b : iM75844a;
            }
            if (contrast >= 0.33333334f) {
                return iM75845b == 0 ? iM75844a : iM75845b;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m75842c() {
        return Build.VERSION.SDK_INT >= 34;
    }
}
