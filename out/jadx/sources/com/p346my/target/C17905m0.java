package com.p346my.target;

import android.app.UiModeManager;
import android.content.Context;
import com.p346my.target.common.MyTargetConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.m0 */
/* JADX INFO: loaded from: classes8.dex */
public class C17905m0 extends AbstractC17987q1 {
    /* JADX INFO: renamed from: a */
    public static boolean m117286a(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 3;
    }

    /* JADX INFO: renamed from: a */
    public Map m117287a(MyTargetConfig myTargetConfig, Context context) {
        HashMap map = new HashMap();
        if (m117286a(context)) {
            map.put("isc", "1");
        }
        return map;
    }
}
