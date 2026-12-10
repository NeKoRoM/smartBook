package com.json.adqualitysdk.sdk.p209i;

import android.graphics.PointF;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import java.io.UnsupportedEncodingException;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fx */
/* JADX INFO: loaded from: classes3.dex */
public final class C13155fx implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻏ */
    private static int f98202 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98203 = {395, 407, 405, 342, 401, 410, 406, 411, 413, 397, 393, 396, 409, 404, 412, 417, 403, 369, 379, 361, 377, 343, 400, 351, 344};

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f98204 = true;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f98205 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98206 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98207 = 296;

    /* JADX INFO: renamed from: ﾇ */
    private static String m92617(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98203;
                int i4 = f98207;
                if (f98204) {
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
                if (f98205) {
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
        int i3 = f98202 + 57;
        f98206 = i3 % 128;
        String strIntern = m92617(null, null, i3 % 2 != 0 ? View.MeasureSpec.getSize(1) + 41 : View.MeasureSpec.getSize(0) + 127, "\u0090\u008f\u0085\u008e\u008b\u0089\u0095\u008c\u0094\u008a\u0081\u0086\u0089\u0082\u0093\u0087\u0082\u0086\u0092\u0084\u0091\u008c\u0088\u0084\u0091\u008c\u0088\u0090\u008f\u0085\u008e\u008b\u0089\u008d\u008c\u008b\u0084\u008a\u0081\u0086\u0089\u0082\u0088\u0087\u0082\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        f98202 = (f98206 + 69) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92617(null, null, 127 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "\u0088\u008e\u0085\u008f\u0089\u008c\u008a\u0086\u008b\u0097\u0088\u008d\u008c\u008b\u0096\u0088\u0086\u0082\u008f\u0081\u008a\u0087\u0087\u0082\u0081").intern(), m92617(null, null, (ViewConfiguration.getKeyRepeatDelay() >> 16) + 127, "\u0099\u0084\u0098").intern());
        int i3 = f98206 + 63;
        f98202 = i3 % 128;
        if (i3 % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98202 + 51;
        f98206 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 32 / 0;
        }
        return IronSourceAdQuality.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        int i3 = f98202 + 59;
        f98206 = i3 % 128;
        return m92617(null, null, i3 % 2 != 0 ? Gravity.getAbsoluteGravity(0, 1) + 91 : 127 - Gravity.getAbsoluteGravity(0, 0), "\u0088\u008e\u0085\u008f\u0089\u008c\u008a\u0086\u008b\u0097\u0088\u008d\u008c\u008b").intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13027bd c13027bd = new C13027bd(m92617(null, null, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + WebSocketProtocol.PAYLOAD_SHORT, "\u0088\u008e\u0085\u008f\u0089\u008c\u008a\u0086\u008b\u0097\u0088\u008d\u008c\u008b").intern());
        f98202 = (f98206 + 97) % 128;
        return c13027bd;
    }
}
