package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dx */
/* JADX INFO: loaded from: classes3.dex */
public final class C13101dx extends AbstractC13103dz {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98003 = 1;

    /* JADX INFO: renamed from: ﻏ */
    private static int f98004 = 0;

    /* JADX INFO: renamed from: ﻐ */
    private static boolean f98005 = true;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98006 = 33;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f98007 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98008 = {'O', 132, 141, 130, 148};

    /* JADX INFO: renamed from: ﾇ */
    private String f98009;

    public C13101dx(String str, C13090dm c13090dm) {
        super(c13090dm);
        this.f98009 = C13096ds.m92512(str);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static String m92545(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98008;
                int i4 = f98006;
                if (f98005) {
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
                if (f98007) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            int i3 = (f98003 + 43) % 128;
            f98004 = i3;
            int i4 = i3 + 97;
            f98003 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 0 / 0;
            }
            return true;
        }
        if (obj != null) {
            int i6 = f98003 + 99;
            f98004 = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            if (C13101dx.class == obj.getClass()) {
                C13101dx c13101dx = (C13101dx) obj;
                String str = this.f98009;
                if (str == null) {
                    if (c13101dx.f98009 != null) {
                        return false;
                    }
                    int i7 = f98004 + 9;
                    f98003 = i7 % 128;
                    return i7 % 2 != 0;
                }
                int i8 = f98003 + 3;
                f98004 = i8 % 128;
                int i9 = i8 % 2;
                String str2 = c13101dx.f98009;
                if (i9 == 0) {
                    return str.equals(str2);
                }
                str.equals(str2);
                throw null;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r3.f98009 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (r3.f98009 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        r0 = r3.f98009.hashCode();
        com.json.adqualitysdk.sdk.p209i.C13101dx.f98004 = (com.json.adqualitysdk.sdk.p209i.C13101dx.f98003 + 39) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int hashCode() {
        int i3 = f98004 + 65;
        f98003 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 53 / 0;
        }
    }

    public final String toString() {
        int i3 = f98004;
        String str = this.f98009;
        f98003 = (i3 + 1) % 128;
        return str;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13103dz
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92511(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098du = new C13098du(c13059ci.m92057().m91209(C13267kb.m93251(this.f98009, m92545(null, null, 127 - Drawable.resolveOpacity(0, 0), "\u0085\u0085\u0084\u0083\u0082\u0081").intern())));
        f98004 = (f98003 + 33) % 128;
        return c13098du;
    }
}
