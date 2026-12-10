package com.json.adqualitysdk.sdk.p209i;

import android.view.View;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fi */
/* JADX INFO: loaded from: classes2.dex */
public final class C13140fi extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98137 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98138 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98139 = -8888446849691046973L;

    /* JADX INFO: renamed from: ｋ */
    private static String m92595(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98139);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final String toString() {
        int i3 = f98138 + 113;
        f98137 = i3 % 128;
        return m92595("ꮡ簌Ӝⲕ\uf55c鵉", (i3 % 2 == 0 ? View.resolveSizeAndState(1, 1, 0) : View.resolveSizeAndState(0, 0, 0)) + 55229).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098du = new C13098du(null);
        c13098du.m92531();
        f98138 = (f98137 + 13) % 128;
        return c13098du;
    }
}
