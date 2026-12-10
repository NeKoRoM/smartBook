package com.iab.omid.library.applovin.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.applovin.adsession.DeviceCategory;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C12649a {

    /* JADX INFO: renamed from: a */
    private static UiModeManager f94614a;

    /* JADX INFO: renamed from: a */
    public static DeviceCategory m89335a() {
        UiModeManager uiModeManager = f94614a;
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
    public static void m89336a(Context context) {
        if (context != null) {
            f94614a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
