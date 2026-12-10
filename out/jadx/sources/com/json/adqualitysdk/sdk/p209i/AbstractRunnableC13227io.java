package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.io */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractRunnableC13227io implements Runnable {

    /* JADX INFO: renamed from: ﱟ */
    private static int f98639 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98640 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98641 = 23;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98642 = {'k', 'Y', 'j', 'x', '}', '|', 'i', 140, 133, 'y', 131, '\\', 137, 134, '7', 128, 'z', 138, 'Z', '?', '@', '[', 139, 'Q'};

    /* JADX INFO: renamed from: ﾇ */
    private static boolean f98643 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static boolean f98644 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static String m92915(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98642;
                int i4 = f98641;
                if (f98643) {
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
                if (f98644) {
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

    @Override // java.lang.Runnable
    public final void run() {
        f98639 = (f98640 + 107) % 128;
        try {
            mo90808();
            int i3 = f98640 + 53;
            f98639 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 13 / 0;
            }
        } catch (Throwable th) {
            try {
                mo91123(th);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public abstract void mo90808() throws Exception;

    /* JADX INFO: renamed from: ﾒ */
    public void mo91123(Throwable th) {
        String strIntern = m92915(null, null, (-16777089) - Color.rgb(0, 0, 0), "\u0086\u008b\u008a\u0084\u0089\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        StringBuilder sb = new StringBuilder();
        sb.append(m92915(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "\u008f\u0092\u0092\u0084\u008b\u0091\u008f\u0089\u0090\u008f\u008d\u008e\u008d\u008d\u008c").intern());
        sb.append(getClass().getName());
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m92915(null, null, 127 - (ViewConfiguration.getEdgeSlop() >> 16), "\u0094\u0092\u0092\u0084\u008b\u0093").intern());
        sb2.append(getClass().getName());
        sb2.append(m92915(null, null, View.MeasureSpec.getSize(0) + 127, "\u0095").intern());
        C13262jw.m93189(strIntern, string, sb2.toString(), th);
        String strIntern2 = m92915(null, null, 127 - TextUtils.getOffsetBefore("", 0), "\u0086\u008b\u008a\u0084\u0089\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m92915(null, null, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 127, "\u008f\u0092\u0092\u0084\u008b\u0091\u008f\u0089\u0090\u008f\u008d\u008e\u008d\u008d\u008c").intern());
        sb3.append(getClass().getName());
        C13270l.m93301(strIntern2, sb3.toString());
        C13270l.m93303(m92915(null, null, 127 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), "\u0086\u008b\u008a\u0084\u0089\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m92915(null, null, 127 - TextUtils.getOffsetBefore("", 0), "\u0098\u0092\u008b\u0090\u0084\u0097\u0086\u0096").intern(), th);
        int i3 = f98639 + 93;
        f98640 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }
}
