package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import com.unity3d.services.UnityServices;
import com.unity3d.services.ads.adunit.AdUnitActivity;
import io.appmetrica.analytics.BuildConfig;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gu */
/* JADX INFO: loaded from: classes7.dex */
public final class C13179gu implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﱡ */
    private static int f98325 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static boolean f98326 = true;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98327 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f98328 = 120;

    /* JADX INFO: renamed from: ﾇ */
    private static boolean f98329 = true;

    /* JADX INFO: renamed from: ﾒ */
    private static char[] f98330 = {219, 231, 229, 166, 237, 230, 225, 236, 241, 171, 220, 235, 221, 234, 238, 205, 203, 167, 217, 175, 168};

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gu$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static class e implements InterfaceC13162gd {

        /* JADX INFO: renamed from: ﻐ */
        private static int f98331 = 0;

        /* JADX INFO: renamed from: ﻛ */
        private static int f98332 = 1;

        /* JADX INFO: renamed from: ｋ */
        private static int f98333 = 175;

        /* JADX INFO: renamed from: ﱟ */
        private static boolean m92645() {
            boolean zM91200 = C13024ba.m91200(new C13179gu());
            int i3 = f98331 + BuildConfig.API_LEVEL;
            f98332 = i3 % 128;
            if (i3 % 2 != 0) {
                return zM91200;
            }
            throw null;
        }

        /* JADX INFO: renamed from: ﾒ */
        private static String m92646(boolean z2, String str, int i3, int i4, int i5) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C12995a.f96254) {
                try {
                    char[] cArr2 = new char[i4];
                    C12995a.f96253 = 0;
                    while (true) {
                        int i6 = C12995a.f96253;
                        if (i6 >= i4) {
                            break;
                        }
                        C12995a.f96251 = cArr[i6];
                        cArr2[C12995a.f96253] = (char) (C12995a.f96251 + i3);
                        int i7 = C12995a.f96253;
                        cArr2[i7] = (char) (cArr2[i7] - f98333);
                        C12995a.f96253 = i7 + 1;
                    }
                    if (i5 > 0) {
                        C12995a.f96252 = i5;
                        char[] cArr3 = new char[i4];
                        System.arraycopy(cArr2, 0, cArr3, 0, i4);
                        int i8 = C12995a.f96252;
                        System.arraycopy(cArr3, 0, cArr2, i4 - i8, i8);
                        int i9 = C12995a.f96252;
                        System.arraycopy(cArr3, i9, cArr2, 0, i4 - i9);
                    }
                    if (z2) {
                        char[] cArr4 = new char[i4];
                        C12995a.f96253 = 0;
                        while (true) {
                            int i10 = C12995a.f96253;
                            if (i10 >= i4) {
                                break;
                            }
                            cArr4[i10] = cArr2[(i4 - i10) - 1];
                            C12995a.f96253 = i10 + 1;
                        }
                        cArr2 = cArr4;
                    }
                    str2 = new String(cArr2);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻐ */
        public final String mo92608() {
            f98331 = (f98332 + 75) % 128;
            if (!m92645()) {
                return m92646(false, "\u0001\u0003\u0011ￌ\uffff\u0002\u0011ￌ\uffff\u0002\u0013\f\u0007\u0012ￌ\uffdf\u0002\ufff3\f\u0007\u0012\uffdf\u0001\u0012\u0007\u0014\u0007\u0012\u0017\u0001\r\u000bￌ\u0013\f\u0007\u0012\u0017\uffd1\u0002ￌ\u0011\u0003\u0010\u0014\u0007", ExpandableListView.getPackedPositionGroup(0L) + FloatWebTemplateView.FLOAT_MINI_CARD, View.MeasureSpec.makeMeasureSpec(0, 0) + 46, Process.getGidForName("") + 30).intern();
            }
            int i3 = f98331 + 25;
            f98332 = i3 % 128;
            if (i3 % 2 != 0) {
                return null;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻛ */
        public final C13238iz.b mo92609() {
            C13238iz.b bVar = new C13238iz.b(m92646(false, "\ufffb\ufff9\n\u0005\b\tￅ\u000b\u0004\uffff\n\u000f\ufff7\ufffa\t\ufff9\u0005\u0004\u0004", TextUtils.indexOf("", "", 0) + 281, 19 - KeyEvent.getDeadChar(0, 0), 15 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern(), m92646(true, "\uffff�\u0006", (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 224, 3 - TextUtils.getOffsetAfter("", 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 3).intern());
            f98332 = (f98331 + 125) % 128;
            return bVar;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ｋ */
        public final Class mo92610() {
            f98332 = (f98331 + 113) % 128;
            if (m92645()) {
                return null;
            }
            int i3 = f98331 + 57;
            f98332 = i3 % 128;
            if (i3 % 2 != 0) {
                return AdUnitActivity.class;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾇ */
        public final String mo92611() {
            f98331 = (f98332 + 13) % 128;
            String strIntern = m92646(false, "\ufff3\ufff6\u0005\u0007\u0000\ufffb\u0006\u000b", 286 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 8 - View.resolveSizeAndState(0, 0, 0), View.combineMeasuredStates(0, 0) + 3).intern();
            f98331 = (f98332 + 65) % 128;
            return strIntern;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾒ */
        public final AbstractC13025bb mo92612() {
            C13053cc.d dVar = new C13053cc.d(m92646(false, "\ufff3\ufff6\u0005\u0007\u0000\ufffb\u0006\u000b", 286 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 9, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2).intern());
            int i3 = f98331 + 29;
            f98332 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 21 / 0;
            }
            return dVar;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92644(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98330;
                int i4 = f98328;
                if (f98329) {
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
                if (f98326) {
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
        f98327 = (f98325 + 59) % 128;
        String strIntern = m92644(null, null, ExpandableListView.getPackedPositionChild(0L) + 128, "\u008c\u008d\u0081\u0087\u008f\u008e\u008d\u0091\u0089\u0088\u0087\u0086\u0090\u0084\u008c\u008d\u0081\u0087\u008f\u008e\u008d\u008c\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern();
        int i3 = f98325 + 23;
        f98327 = i3 % 128;
        if (i3 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92644(null, null, 126 - TextUtils.lastIndexOf("", '0', 0, 0), "\u008c\u008b\u0093\u0089\u0088\u0087\u0086\u0085\u0092\u008c\u008e\u0082\u0088\u0081\u008d\u0086\u0086\u0082\u0081").intern(), m92644(null, null, 127 - (ViewConfiguration.getScrollBarSize() >> 8), "\u0095\u0084\u0094").intern());
        f98325 = (f98327 + 119) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98327 + 105) % 128;
        f98325 = i3;
        int i4 = i3 + 81;
        f98327 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return UnityServices.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98327 = (f98325 + 11) % 128;
        String strIntern = m92644(null, null, TextUtils.indexOf("", "") + 127, "\u008c\u008b\u0093\u0089\u0088\u0087\u0086\u0085").intern();
        f98327 = (f98325 + 41) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13053cc c13053cc = new C13053cc(m92644(null, null, 127 - Color.red(0), "\u008c\u008b\u0093\u0089\u0088\u0087\u0086\u0085").intern());
        f98327 = (f98325 + 71) % 128;
        return c13053cc;
    }
}
