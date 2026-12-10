package com.bytedance.sdk.openadsdk.utils;

import android.content.SharedPreferences;
import com.bytedance.sdk.openadsdk.core.C6707lG;

/* JADX INFO: loaded from: classes13.dex */
public class VOe {
    public static boolean YFl = YFl();

    public static void YFl(int i3) {
        try {
            SharedPreferences.Editor editorEdit = C6707lG.YFl().getSharedPreferences("pag_sp_prop_switch", 0).edit();
            editorEdit.putInt("perf_con_use_prop", i3);
            editorEdit.apply();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
        }
    }

    private static boolean YFl() {
        SharedPreferences sharedPreferences;
        try {
            return C6707lG.YFl() == null || (sharedPreferences = C6707lG.YFl().getSharedPreferences("pag_sp_prop_switch", 0)) == null || sharedPreferences.getInt("perf_con_use_prop", 1) == 1;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg(th.getMessage());
        }
        return true;
    }
}
