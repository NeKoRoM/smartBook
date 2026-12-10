package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fp */
/* JADX INFO: loaded from: classes10.dex */
public class C13147fp extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﻏ */
    private static int f98173 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static long f98174 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98175 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98176 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98177 = 61937;

    /* JADX INFO: renamed from: ﻛ */
    private AbstractC13103dz f98178;

    public C13147fp(AbstractC13103dz abstractC13103dz) {
        this.f98178 = abstractC13103dz;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92604(String str, String str2, String str3, char c3, int i3) {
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
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98174) ^ ((long) f98176)) ^ ((long) f98177));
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

    public boolean equals(Object obj) {
        int i3 = f98173;
        f98175 = (i3 + 1) % 128;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            int i4 = i3 + 65;
            f98175 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            if (getClass() == obj.getClass()) {
                AbstractC13103dz abstractC13103dz = this.f98178;
                AbstractC13103dz abstractC13103dz2 = ((C13147fp) obj).f98178;
                if (abstractC13103dz != null) {
                    return abstractC13103dz.equals(abstractC13103dz2);
                }
                if (abstractC13103dz2 != null) {
                    return false;
                }
                f98175 = (f98173 + 75) % 128;
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i3 = (f98175 + 89) % 128;
        f98173 = i3;
        AbstractC13103dz abstractC13103dz = this.f98178;
        if (abstractC13103dz == null) {
            return 0;
        }
        int i4 = i3 + 49;
        f98175 = i4 % 128;
        if (i4 % 2 == 0) {
            return abstractC13103dz.hashCode();
        }
        int i5 = 0 / 0;
        return abstractC13103dz.hashCode();
    }

    public String toString() {
        f98175 = (f98173 + BuildConfig.API_LEVEL) % 128;
        if (this.f98178 == null) {
            String strIntern = m92604("\u0000\u0000\u0000\u0000", "뺵", "\udfb6꽳ࠋ腪", (char) (Color.alpha(0) + 27144), KeyEvent.keyCodeFromString("") + 196047839).intern();
            f98173 = (f98175 + 49) % 128;
            return strIntern;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f98178);
        sb.append(m92604("\u0000\u0000\u0000\u0000", "뺵", "\udfb6꽳ࠋ腪", (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 27144), TextUtils.getOffsetAfter("", 0) + 196047839).intern());
        return sb.toString();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        int i3 = (f98175 + 83) % 128;
        f98173 = i3;
        AbstractC13103dz abstractC13103dz = this.f98178;
        if (abstractC13103dz != null) {
            f98175 = (i3 + 19) % 128;
            return abstractC13103dz.m92552(c13094dq, c13059ci);
        }
        C13098du c13098du = new C13098du(null);
        int i4 = f98175 + 51;
        f98173 = i4 % 128;
        if (i4 % 2 != 0) {
            return c13098du;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    final AbstractC13103dz m92605() {
        int i3 = (f98173 + InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR) % 128;
        f98175 = i3;
        AbstractC13103dz abstractC13103dz = this.f98178;
        int i4 = i3 + 43;
        f98173 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 41 / 0;
        }
        return abstractC13103dz;
    }
}
