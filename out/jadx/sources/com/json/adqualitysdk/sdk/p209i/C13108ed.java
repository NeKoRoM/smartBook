package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ed */
/* JADX INFO: loaded from: classes8.dex */
public final class C13108ed extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﻐ */
    private static long f98044 = -850669941157485632L;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98045 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98046 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private AbstractC13103dz f98047;

    public C13108ed(AbstractC13103dz abstractC13103dz, C13090dm c13090dm) {
        super(c13090dm);
        this.f98047 = abstractC13103dz;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92562(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98044, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98044));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final boolean equals(Object obj) {
        int i3 = f98046 + 7;
        f98045 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || C13108ed.class != obj.getClass()) {
            return false;
        }
        C13108ed c13108ed = (C13108ed) obj;
        AbstractC13103dz abstractC13103dz = this.f98047;
        if (abstractC13103dz != null) {
            int i4 = f98046 + 51;
            f98045 = i4 % 128;
            if (i4 % 2 == 0) {
                return abstractC13103dz.equals(c13108ed.f98047);
            }
            int i5 = 63 / 0;
            return abstractC13103dz.equals(c13108ed.f98047);
        }
        if (c13108ed.f98047 == null) {
            f98045 = (f98046 + 13) % 128;
            return true;
        }
        int i6 = f98045 + 69;
        f98046 = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final int hashCode() {
        AbstractC13103dz abstractC13103dz = this.f98047;
        if (abstractC13103dz == null) {
            int i3 = f98045 + 71;
            f98046 = i3 % 128;
            if (i3 % 2 != 0) {
                return 0;
            }
            throw null;
        }
        int i4 = f98045 + 59;
        f98046 = i4 % 128;
        if (i4 % 2 == 0) {
            abstractC13103dz.hashCode();
            throw null;
        }
        int iHashCode = abstractC13103dz.hashCode();
        f98046 = (f98045 + 97) % 128;
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92562("熟ש⽐裀熷", Color.alpha(0)).intern());
        sb.append(this.f98047);
        sb.append(m92562("⼼㤬㝈ॺ⼕", ViewConfiguration.getLongPressTimeout() >> 16).intern());
        String string = sb.toString();
        int i3 = f98045 + 89;
        f98046 = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        f98045 = (f98046 + 35) % 128;
        C13098du c13098duM92552 = this.f98047.m92552(c13094dq, c13059ci);
        f98045 = (f98046 + 1) % 128;
        return c13098duM92552;
    }
}
