package com.iab.omid.library.mmadbridge.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.mmadbridge.adsession.DeviceCategory;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.utils.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C12834a {

    /* JADX INFO: renamed from: a */
    private static UiModeManager f95112a;

    /* JADX INFO: renamed from: a */
    public static DeviceCategory m90263a() {
        UiModeManager uiModeManager = f95112a;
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
    public static void m90264a(Context context) {
        if (context != null) {
            f95112a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
