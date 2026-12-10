package com.bytedance.adsdk.p085Sg.p088tN;

import com.bytedance.adsdk.p085Sg.DSW;
import com.bytedance.adsdk.p085Sg.pDU;
import com.bytedance.component.sdk.annotation.RestrictTo;

/* JADX INFO: renamed from: com.bytedance.adsdk.Sg.tN.wN */
/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class C5766wN {
    private static final C5766wN YFl = new C5766wN();

    /* JADX INFO: renamed from: Sg */
    private final pDU<String, DSW> f63325Sg = new pDU<>(20);

    C5766wN() {
    }

    public static C5766wN YFl() {
        return YFl;
    }

    public DSW YFl(String str) {
        if (str == null) {
            return null;
        }
        return this.f63325Sg.YFl(str);
    }

    public void YFl(String str, DSW dsw) {
        if (str == null) {
            return;
        }
        this.f63325Sg.YFl(str, dsw);
    }
}
