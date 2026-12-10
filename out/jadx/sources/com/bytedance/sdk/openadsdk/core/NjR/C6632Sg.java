package com.bytedance.sdk.openadsdk.core.NjR;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NjR.Sg */
/* JADX INFO: loaded from: classes13.dex */
class C6632Sg {
    private static com.bytedance.sdk.openadsdk.core.NjR.YFl YFl;

    /* JADX INFO: renamed from: Sg */
    private String f66263Sg;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NjR.Sg$YFl */
    /* JADX INFO: loaded from: classes4.dex */
    private static class YFl {
        private static final C6632Sg YFl = new C6632Sg();
    }

    private C6632Sg() {
        this.f66263Sg = null;
        YFl = new com.bytedance.sdk.openadsdk.core.NjR.YFl();
    }

    /* JADX INFO: renamed from: Sg */
    public static C6632Sg m58929Sg() {
        return YFl.YFl;
    }

    public String AlY() {
        String strAlY;
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        return (yFl == null || (strAlY = yFl.AlY()) == null) ? "" : strAlY;
    }

    public int DSW() {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        if (yFl != null) {
            return yFl.DSW();
        }
        return 1;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58930Sg(String str) {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl;
        if (TextUtils.isEmpty(str) || (yFl = YFl) == null) {
            return;
        }
        yFl.m58936Sg(str);
    }

    public Map<String, String> YFl(String str, byte[] bArr) {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        return yFl != null ? yFl.YFl(str, bArr) : new HashMap();
    }

    public void YFl() {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        if (yFl != null) {
            yFl.m58938tN();
        }
    }

    public void YFl(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        if (yFl != null) {
            yFl.YFl(motionEvent);
        }
    }

    public void YFl(String str) {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl;
        if (TextUtils.isEmpty(str) || (yFl = YFl) == null) {
            return;
        }
        yFl.YFl(str);
    }

    /* JADX INFO: renamed from: tN */
    public void m58931tN(@NonNull String str) {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        if (yFl != null) {
            yFl.m58939tN(str);
        }
    }

    /* JADX INFO: renamed from: tN */
    public boolean m58932tN() {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        if (yFl == null) {
            return false;
        }
        return yFl.m58937Sg();
    }

    /* JADX INFO: renamed from: vc */
    public long m58933vc() {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        if (yFl != null) {
            return yFl.m58940vc();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: wN */
    public String m58934wN() {
        com.bytedance.sdk.openadsdk.core.NjR.YFl yFl = YFl;
        return yFl != null ? yFl.m58941wN() : "";
    }
}
