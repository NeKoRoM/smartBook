package com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6800tN;
import com.json.C12918ad;

/* JADX INFO: loaded from: classes5.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private static volatile YFl f65266Sg;
    private String YFl = "";

    private YFl() {
    }

    public static YFl YFl() {
        if (f65266Sg == null) {
            synchronized (YFl.class) {
                try {
                    if (f65266Sg == null) {
                        f65266Sg = new YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f65266Sg;
    }

    public static void YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C6800tN.YFl(C6707lG.YFl()).YFl(C12918ad.f95392D0, str);
    }

    /* JADX INFO: renamed from: Sg */
    public String m58006Sg() {
        if (!C6707lG.AlY().dXO(C12918ad.f95392D0)) {
            return "";
        }
        if (!TextUtils.isEmpty(this.YFl)) {
            return this.YFl;
        }
        String strM59706Sg = C6800tN.YFl(C6707lG.YFl()).m59706Sg(C12918ad.f95392D0, "");
        this.YFl = strM59706Sg;
        return strM59706Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58007Sg(String str) {
        this.YFl = str;
    }
}
