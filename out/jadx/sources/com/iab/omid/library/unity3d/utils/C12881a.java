package com.iab.omid.library.unity3d.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.unity3d.adsession.DeviceCategory;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.utils.a */
/* JADX INFO: loaded from: classes11.dex */
public final class C12881a {

    /* JADX INFO: renamed from: a */
    private static UiModeManager f95241a;

    /* JADX INFO: renamed from: a */
    public static DeviceCategory m90504a() {
        UiModeManager uiModeManager = f95241a;
        if (uiModeManager == null) {
            return DeviceCategory.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        if (currentModeType != 1) {
            return currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV;
        }
        return DeviceCategory.MOBILE;
    }

    /* JADX INFO: renamed from: a */
    public static void m90505a(Context context) {
        if (context != null) {
            f95241a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
