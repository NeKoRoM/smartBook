package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.gms.ads.MobileAds;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fw */
/* JADX INFO: loaded from: classes10.dex */
public final class C13154fw implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻏ */
    private static int f98196 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98197 = 167;

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f98198 = true;

    /* JADX INFO: renamed from: ｋ */
    private static int f98199 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static boolean f98200 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98201 = {266, 278, 276, 213, 270, 275, 268, 264, 277, 267, 281, 272, 282, 244, 265, 232, 283, 214, 222, 215, 253, 240, 269};

    /* JADX INFO: renamed from: ﮐ */
    private static boolean m92615() {
        f98199 = (f98196 + 105) % 128;
        try {
            if (!Prode.m90742()) {
                Class.forName(m92616(null, null, 127 - (Process.myPid() >> 22), "\u0082\u0097\u0089\u0096\u0089\u0082\u008c\u008d\u008b\u0087\u0095\u0084\u008d\u008a\u0088\u0084\u008d\u0083\u0085\u0084\u008a\u008c\u0082\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0085\u0082\u0082\u0085\u0084\u0083\u0082\u0081").intern());
                return true;
            }
            f98199 = (f98196 + 57) % 128;
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92616(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98201;
                int i4 = f98197;
                if (f98200) {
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
                if (f98198) {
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98196 = (f98199 + 51) % 128;
        String strIntern = m92616(null, null, TextUtils.getOffsetBefore("", 0) + 127, "\u008d\u008a\u0090\u0087\u0086\u008c\u008f\u0082\u008e\u0084\u008d\u008a\u0088\u0084\u008d\u0083\u0085\u0084\u008a\u008c\u0082\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0085\u0082\u0082\u0085\u0084\u0083\u0082\u0081").intern();
        f98199 = (f98196 + 63) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92616(null, null, 127 - Color.green(0), "\u008f\u0082\u0083\u008a\u0088\u0092\u008d\u008b\u0082\u0091\u0081\u0087\u0089\u0089\u0082\u0081").intern(), m92616(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u0094\u0084\u0093").intern());
        int i3 = f98199 + 91;
        f98196 = i3 % 128;
        if (i3 % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        f98196 = (f98199 + 55) % 128;
        return MobileAds.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98196 = (f98199 + 125) % 128;
        String strIntern = m92616(null, null, 126 - ImageFormat.getBitsPerPixel(0), "\u008f\u0082\u0083\u008a\u0088").intern();
        int i3 = f98196 + 17;
        f98199 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 80 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        int i3 = f98196 + 31;
        f98199 = i3 % 128;
        if (i3 % 2 != 0) {
            m92615();
            throw null;
        }
        if (!m92615()) {
            return new C13026bc(m92616(null, null, (-16777089) - Color.rgb(0, 0, 0), "\u008f\u0082\u0083\u008a\u0088").intern());
        }
        C13026bc.b bVar = new C13026bc.b(m92616(null, null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, "\u008f\u0082\u0083\u008a\u0088").intern());
        int i4 = f98196 + 91;
        f98199 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return bVar;
    }
}
