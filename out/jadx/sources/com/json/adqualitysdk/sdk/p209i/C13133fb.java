package com.json.adqualitysdk.sdk.p209i;

import android.view.KeyEvent;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fb */
/* JADX INFO: loaded from: classes.dex */
public final class C13133fb extends AbstractC13109ee {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98120 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static long f98121 = -4383350467052571734L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98122 = 1;

    public C13133fb(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92589(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98121, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98121));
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

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13109ee
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92564() {
        f98122 = (f98120 + 53) % 128;
        String strIntern = m92589("쵍촱\uf2fcĪ踌㘦", KeyEvent.getMaxKeyCode() >> 16).intern();
        int i3 = f98120 + 113;
        f98122 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        return m92566().m92552(r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
    
        if (r0.m92537() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if ((!r0.m92537()) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        com.json.adqualitysdk.sdk.p209i.C13133fb.f98120 = (com.json.adqualitysdk.sdk.p209i.C13133fb.f98122 + 63) % 128;
     */
    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098duM92552;
        int i3 = f98122 + 61;
        f98120 = i3 % 128;
        if (i3 % 2 != 0) {
            c13098duM92552 = m92565().m92552(c13094dq, c13059ci);
            int i4 = 19 / 0;
        } else {
            c13098duM92552 = m92565().m92552(c13094dq, c13059ci);
        }
    }
}
