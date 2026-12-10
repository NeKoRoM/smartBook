package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.text.AndroidCharacter;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fl */
/* JADX INFO: loaded from: classes4.dex */
public final class C13143fl extends C13147fp {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98148 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static long f98149 = 7547918168458532705L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98150;

    public C13143fl(AbstractC13103dz abstractC13103dz) {
        super(abstractC13103dz);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92599(String str, int i3) {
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
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98149);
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

    @Override // com.json.adqualitysdk.sdk.p209i.C13147fp
    public final String toString() {
        int i3 = f98148 + 75;
        f98150 = i3 % 128;
        if (i3 % 2 != 0) {
            m92605();
            throw null;
        }
        if (m92605() == null) {
            return m92599("ᜓ\ue8c3\ue89b\ue841\ue80f\ue9ec\ue9f0", AndroidCharacter.getMirror('0') + 65431).intern();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(m92599("ᜓ\uf757ힳ럭陟皐嚳", 57427 - Drawable.resolveOpacity(0, 0)).intern());
        sb.append(super.toString());
        String string = sb.toString();
        int i4 = f98148 + 65;
        f98150 = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.C13147fp, com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098duMo92596;
        boolean z2;
        int i3 = f98150 + 47;
        f98148 = i3 % 128;
        if (i3 % 2 == 0) {
            c13098duMo92596 = super.mo92596(c13094dq, c13059ci);
            z2 = false;
        } else {
            c13098duMo92596 = super.mo92596(c13094dq, c13059ci);
            z2 = true;
        }
        c13098duMo92596.m92536(z2);
        int i4 = f98150 + 5;
        f98148 = i4 % 128;
        if (i4 % 2 != 0) {
            return c13098duMo92596;
        }
        throw null;
    }
}
