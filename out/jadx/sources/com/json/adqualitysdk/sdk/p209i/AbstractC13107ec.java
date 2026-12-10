package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.view.ViewConfiguration;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ec */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC13107ec extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﱟ */
    private static boolean f98036 = true;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98037 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98038 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98039 = {138, 140};

    /* JADX INFO: renamed from: ｋ */
    private static boolean f98040 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98041 = 47;

    /* JADX INFO: renamed from: ﻐ */
    private AbstractC13103dz f98042;

    /* JADX INFO: renamed from: ﾇ */
    private AbstractC13103dz f98043;

    AbstractC13107ec(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(c13090dm);
        this.f98043 = abstractC13103dz;
        this.f98042 = abstractC13103dz2;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92559(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f98039;
                int i4 = f98041;
                if (f98036) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f98040) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if (r5.f98043 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this == obj) {
            f98037 = (f98038 + 63) % 128;
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC13107ec abstractC13107ec = (AbstractC13107ec) obj;
            AbstractC13103dz abstractC13103dz = this.f98043;
            if (abstractC13103dz != null) {
                f98037 = (f98038 + 3) % 128;
                if (!abstractC13103dz.equals(abstractC13107ec.f98043)) {
                    f98038 = (f98037 + 5) % 128;
                    return false;
                }
                AbstractC13103dz abstractC13103dz2 = this.f98042;
                if (abstractC13103dz2 != null) {
                    int i3 = f98038 + 55;
                    f98037 = i3 % 128;
                    int i4 = i3 % 2;
                    AbstractC13103dz abstractC13103dz3 = abstractC13107ec.f98042;
                    if (i4 != 0) {
                        return abstractC13103dz2.equals(abstractC13103dz3);
                    }
                    abstractC13103dz2.equals(abstractC13103dz3);
                    throw null;
                }
                if (abstractC13107ec.f98042 == null) {
                    f98037 = (f98038 + 67) % 128;
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        AbstractC13103dz abstractC13103dz = this.f98043;
        int iHashCode2 = 0;
        if (abstractC13103dz != null) {
            int i3 = f98037 + 89;
            f98038 = i3 % 128;
            if (i3 % 2 != 0) {
                abstractC13103dz.hashCode();
                throw null;
            }
            iHashCode = abstractC13103dz.hashCode();
        } else {
            iHashCode = 0;
        }
        int i4 = iHashCode * 31;
        AbstractC13103dz abstractC13103dz2 = this.f98042;
        if (abstractC13103dz2 != null) {
            int i5 = f98037 + 67;
            f98038 = i5 % 128;
            if (i5 % 2 != 0) {
                abstractC13103dz2.hashCode();
                throw null;
            }
            iHashCode2 = abstractC13103dz2.hashCode();
        }
        return i4 + iHashCode2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m92561().toString());
        sb.append(m92559(null, null, (ViewConfiguration.getLongPressTimeout() >> 16) + 127, "\u0081").intern());
        sb.append(m92560().toString());
        sb.append(m92559(null, null, Color.argb(0, 0, 0, 0) + 127, "\u0082").intern());
        String string = sb.toString();
        f98037 = (f98038 + 37) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻐ */
    final AbstractC13103dz m92560() {
        int i3 = f98038 + BuildConfig.API_LEVEL;
        f98037 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f98042;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ */
    final AbstractC13103dz m92561() {
        int i3 = (f98038 + 51) % 128;
        f98037 = i3;
        AbstractC13103dz abstractC13103dz = this.f98043;
        int i4 = i3 + 27;
        f98038 = i4 % 128;
        if (i4 % 2 == 0) {
            return abstractC13103dz;
        }
        throw null;
    }
}
