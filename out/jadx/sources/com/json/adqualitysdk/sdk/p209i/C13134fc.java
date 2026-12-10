package com.json.adqualitysdk.sdk.p209i;

import android.view.KeyEvent;
import android.view.ViewConfiguration;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fc */
/* JADX INFO: loaded from: classes3.dex */
public final class C13134fc extends AbstractC13109ee {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98123 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98124 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98125 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98126 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98127 = 47253;

    public C13134fc(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92590(String str, String str2, String str3, char c3, int i3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (C13239j.f98781) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr3.clone();
                cArr4[0] = (char) (c3 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i3));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                C13239j.f98779 = 0;
                while (true) {
                    int i4 = C13239j.f98779;
                    if (i4 < length) {
                        int i5 = (i4 + 2) % 4;
                        int i6 = (i4 + 3) % 4;
                        int i7 = cArr4[i4 % 4] * 32718;
                        char c4 = cArr5[i5];
                        char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        C13239j.f98780 = c5;
                        cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        cArr4[i6] = c5;
                        int i8 = C13239j.f98779;
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98126) ^ ((long) f98123)) ^ ((long) f98127));
                        C13239j.f98779 = i8 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13109ee
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92564() {
        f98124 = (f98125 + 97) % 128;
        String strIntern = m92590("\u0000\u0000\u0000\u0000", "ꨰ", "舒䁻ᙷ䉲", (char) (29206 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (KeyEvent.getMaxKeyCode() >> 16) + 2000714626).intern();
        f98125 = (f98124 + 81) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098duM92552 = m92565().m92552(c13094dq, c13059ci);
        C13098du c13098duM92553 = m92566().m92552(c13094dq, c13059ci);
        if (!(c13098duM92552.m92538() instanceof String)) {
            int i3 = f98125 + 57;
            f98124 = i3 % 128;
            if (i3 % 2 != 0) {
                boolean z2 = c13098duM92553.m92538() instanceof String;
                throw null;
            }
            if (!(c13098duM92553.m92538() instanceof String)) {
                Number numberM92533 = c13098duM92552.m92533();
                Number numberM92534 = c13098duM92553.m92533();
                if ((numberM92533 instanceof Double) || (numberM92534 instanceof Double)) {
                    return new C13098du(Double.valueOf(numberM92533.doubleValue() + numberM92534.doubleValue()));
                }
                return ((numberM92533 instanceof Long) || (numberM92534 instanceof Long)) ? new C13098du(Long.valueOf(numberM92533.longValue() + numberM92534.longValue())) : new C13098du(Integer.valueOf(numberM92533.intValue() + numberM92534.intValue()));
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(c13098duM92552.m92538());
        sb.append(c13098duM92553.m92538());
        C13098du c13098du = new C13098du(sb.toString());
        f98125 = (f98124 + 55) % 128;
        return c13098du;
    }
}
