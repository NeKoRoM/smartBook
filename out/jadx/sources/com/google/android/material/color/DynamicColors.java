package com.google.android.material.color;

import android.app.Activity;
import android.app.Application;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import androidx.core.os.BuildCompat;
import com.google.android.material.R;
import com.google.android.material.color.utilities.Hct;
import com.google.android.material.color.utilities.SchemeContent;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
public class DynamicColors {

    /* JADX INFO: renamed from: a */
    private static final int[] f82959a = {R.attr.f81242w};

    /* JADX INFO: renamed from: b */
    private static final DeviceSupportCondition f82960b;

    /* JADX INFO: renamed from: c */
    private static final DeviceSupportCondition f82961c;

    /* JADX INFO: renamed from: d */
    private static final Map f82962d;

    /* JADX INFO: renamed from: e */
    private static final Map f82963e;

    /* JADX INFO: renamed from: f */
    private static final String f82964f;

    /* JADX INFO: loaded from: classes11.dex */
    private interface DeviceSupportCondition {
        boolean isSupported();
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static class DynamicColorsActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: b */
        private final DynamicColorsOptions f82966b;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            DynamicColors.m75887a(activity, this.f82966b);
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

    public interface OnAppliedCallback {
        /* JADX INFO: renamed from: a */
        void mo75891a(Activity activity);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface Precondition {
        /* JADX INFO: renamed from: a */
        boolean mo75892a(Activity activity, int i3);
    }

    static {
        DeviceSupportCondition deviceSupportCondition = new DeviceSupportCondition() { // from class: com.google.android.material.color.DynamicColors.1
            @Override // com.google.android.material.color.DynamicColors.DeviceSupportCondition
            public boolean isSupported() {
                return true;
            }
        };
        f82960b = deviceSupportCondition;
        DeviceSupportCondition deviceSupportCondition2 = new DeviceSupportCondition() { // from class: com.google.android.material.color.DynamicColors.2

            /* JADX INFO: renamed from: a */
            private Long f82965a;

            @Override // com.google.android.material.color.DynamicColors.DeviceSupportCondition
            public boolean isSupported() {
                if (this.f82965a == null) {
                    try {
                        Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                        declaredMethod.setAccessible(true);
                        Long l2 = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                        l2.longValue();
                        this.f82965a = l2;
                    } catch (Exception unused) {
                        this.f82965a = -1L;
                    }
                }
                return this.f82965a.longValue() >= 40100;
            }
        };
        f82961c = deviceSupportCondition2;
        HashMap map = new HashMap();
        map.put("fcnt", deviceSupportCondition);
        map.put(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE, deviceSupportCondition);
        map.put("hmd global", deviceSupportCondition);
        map.put("infinix", deviceSupportCondition);
        map.put("infinix mobility limited", deviceSupportCondition);
        map.put("itel", deviceSupportCondition);
        map.put("kyocera", deviceSupportCondition);
        map.put("lenovo", deviceSupportCondition);
        map.put("lge", deviceSupportCondition);
        map.put("meizu", deviceSupportCondition);
        map.put("motorola", deviceSupportCondition);
        map.put("nothing", deviceSupportCondition);
        map.put("oneplus", deviceSupportCondition);
        map.put("oppo", deviceSupportCondition);
        map.put("realme", deviceSupportCondition);
        map.put("robolectric", deviceSupportCondition);
        map.put("samsung", deviceSupportCondition2);
        map.put("sharp", deviceSupportCondition);
        map.put("shift", deviceSupportCondition);
        map.put("sony", deviceSupportCondition);
        map.put("tcl", deviceSupportCondition);
        map.put("tecno", deviceSupportCondition);
        map.put("tecno mobile limited", deviceSupportCondition);
        map.put("vivo", deviceSupportCondition);
        map.put("wingtech", deviceSupportCondition);
        map.put("xiaomi", deviceSupportCondition);
        f82962d = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("asus", deviceSupportCondition);
        map2.put("jio", deviceSupportCondition);
        f82963e = Collections.unmodifiableMap(map2);
        f82964f = DynamicColors.class.getSimpleName();
    }

    /* JADX INFO: renamed from: a */
    public static void m75887a(Activity activity, DynamicColorsOptions dynamicColorsOptions) {
        int iM75888b;
        if (m75890d()) {
            if (dynamicColorsOptions.m75893a() == null) {
                iM75888b = dynamicColorsOptions.m75896d() == 0 ? m75888b(activity, f82959a) : dynamicColorsOptions.m75896d();
            } else {
                iM75888b = 0;
            }
            if (dynamicColorsOptions.m75895c().mo75892a(activity, iM75888b)) {
                if (dynamicColorsOptions.m75893a() != null) {
                    SchemeContent schemeContent = new SchemeContent(Hct.m75969b(dynamicColorsOptions.m75893a().intValue()), !MaterialColors.m75907j(activity), m75889c(activity));
                    ColorResourcesOverride colorResourcesOverrideM75926a = AbstractC10503i.m75926a();
                    if (colorResourcesOverrideM75926a == null || !colorResourcesOverrideM75926a.mo75847a(activity, MaterialColorUtilitiesHelper.m75897a(schemeContent))) {
                        return;
                    }
                } else {
                    ThemeUtils.m75916a(activity, iM75888b);
                }
                dynamicColorsOptions.m75894b().mo75891a(activity);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static int m75888b(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX INFO: renamed from: c */
    private static float m75889c(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        if (uiModeManager == null || Build.VERSION.SDK_INT < 34) {
            return 0.0f;
        }
        return uiModeManager.getContrast();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m75890d() {
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (BuildCompat.m27410b()) {
            return true;
        }
        Map map = f82962d;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.ROOT;
        DeviceSupportCondition deviceSupportCondition = (DeviceSupportCondition) map.get(str.toLowerCase(locale));
        if (deviceSupportCondition == null) {
            deviceSupportCondition = (DeviceSupportCondition) f82963e.get(Build.BRAND.toLowerCase(locale));
        }
        return deviceSupportCondition != null && deviceSupportCondition.isSupported();
    }
}
