package com.iab.omid.library.bytedance2.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.bytedance2.adsession.DeviceCategory;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C12696a {

    /* JADX INFO: renamed from: a */
    private static UiModeManager f94740a;

    /* JADX INFO: renamed from: a */
    public static DeviceCategory m89573a() {
        int currentModeType = f94740a.getCurrentModeType();
        if (currentModeType != 1) {
            return currentModeType != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV;
        }
        return DeviceCategory.MOBILE;
    }

    /* JADX INFO: renamed from: a */
    public static void m89574a(Context context) {
        if (context != null) {
            f94740a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
