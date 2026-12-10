package com.bytedance.sdk.openadsdk.component.reward;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C6130lG;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import java.util.HashSet;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.GA */
/* JADX INFO: loaded from: classes10.dex */
class C6489GA {

    /* JADX INFO: renamed from: Sg */
    private final HashSet<String> f65705Sg = new HashSet<>();
    private final String YFl;

    C6489GA(String str) {
        this.YFl = TextUtils.isEmpty(str) ? "" : str;
    }

    private String qsH(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        return this.YFl + "_cache_" + str;
    }

    boolean AlY(String str) {
        try {
            return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "has_played", true);
        } catch (Throwable unused) {
            return true;
        }
    }

    void DSW(String str) {
        try {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str));
            this.f65705Sg.remove(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: Sg */
    String m58321Sg(String str) {
        try {
            return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg(qsH(str), "req_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    String YFl(String str) {
        try {
            return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg(qsH(str), "material_data", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    void YFl(String str, String str2, String str3) {
        try {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "has_played", Boolean.FALSE);
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "create_time", Long.valueOf(System.currentTimeMillis()));
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "material_data", str2);
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "in_use_process", "");
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "req_id", str3);
            this.f65705Sg.remove(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: tN */
    long m58322tN(String str) {
        try {
            return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "create_time", 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: vc */
    boolean m58323vc(String str) {
        try {
            String strM59799Sg = com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg(qsH(str), "in_use_process", "");
            if (TextUtils.isEmpty(strM59799Sg)) {
                return false;
            }
            if (strM59799Sg.equals(C6130lG.m57495Sg(C6707lG.YFl())) && !this.f65705Sg.contains(str)) {
                com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "in_use_process", "");
                return false;
            }
        } catch (Throwable unused) {
        }
        return true;
    }

    /* JADX INFO: renamed from: wN */
    void m58324wN(String str) {
        try {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl(qsH(str), "in_use_process", C6130lG.m57495Sg(C6707lG.YFl()));
            this.f65705Sg.add(str);
        } catch (Throwable unused) {
        }
    }
}
