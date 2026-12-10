package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.vungle.ads.internal.network.VungleApiClient;
import java.io.UnsupportedEncodingException;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gt */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC13178gt implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﱡ */
    private static int f98307 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98308 = {282, 294, 293, 284, 299, 297, 298, 230, 301, 300, 286, 291, 238, 229, 231};

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f98309 = true;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f98310 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98311 = 183;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98312;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gt$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static class b extends AbstractC13178gt {

        /* JADX INFO: renamed from: ﻐ */
        private static int f98313 = 0;

        /* JADX INFO: renamed from: ﻛ */
        private static char f98314 = 18073;

        /* JADX INFO: renamed from: ｋ */
        private static long f98315 = 0;

        /* JADX INFO: renamed from: ﾇ */
        private static int f98316 = 1;

        /* JADX INFO: renamed from: ﾒ */
        private static int f98317;

        /* JADX INFO: renamed from: ｋ */
        private static String m92642(String str, String str2, String str3, char c3, int i3) {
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
                            cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98315) ^ ((long) f98313)) ^ ((long) f98314));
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

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻐ */
        public final String mo92608() {
            char cResolveOpacity;
            int iMyPid;
            int i3 = f98316 + 89;
            f98317 = i3 % 128;
            if (i3 % 2 != 0) {
                cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                iMyPid = (-1619603277) >>> (Process.myPid() * 48);
            } else {
                cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                iMyPid = (-1619603277) - (Process.myPid() >> 22);
            }
            return m92642("\u0000\u0000\u0000\u0000", "\ue2fe\u2e6d鳙시쵈\ue4e8徘\uaaf8ꣃ鱀\ueb3c믪沬⺁㢿\ue102譤\uf096ﱉ렽찛誆剽웎뉂௷䡴翿鲅慸\udb50ཕ덇등豷鉈鋭ᑑᅞ⒥ꭞ㮳慴炯㟑ᗇ緞", "덓盐讟쐠", cResolveOpacity, iMyPid).intern();
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ｋ */
        public final Class mo92610() {
            int i3 = f98317 + 15;
            f98316 = i3 % 128;
            if (i3 % 2 != 0) {
                return VungleApiClient.class;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾒ */
        public final AbstractC13025bb mo92612() {
            C13055ce c13055ce = new C13055ce(m92642("\u0000\u0000\u0000\u0000", "\ue07d諀聞鶡\uf64e⾨", "聸ↄ园身", (char) (43862 - TextUtils.indexOf("", "", 0)), Process.myPid() >> 22).intern());
            f98316 = (f98317 + 91) % 128;
            return c13055ce;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gt$d */
    /* JADX INFO: loaded from: classes9.dex */
    public static class d extends AbstractC13178gt {

        /* JADX INFO: renamed from: ﮐ */
        private static int f98318 = 0;

        /* JADX INFO: renamed from: ﺙ */
        private static int f98319 = 1;

        /* JADX INFO: renamed from: ﻐ */
        private static byte[] f98320 = {Ascii.DLE, -37, -44, 33, 32, -12, 7, 36, -14, 1, 36, -40, 36, 36, -62, -11, Ascii.f52484GS, -44, 46, -35, -52, 55, -108, Ascii.DC4, 36, -40, 36, 36, 34, -107, Ascii.f52483FS, 35, -47, -11, -56, 52, -56, -56, -50};

        /* JADX INFO: renamed from: ﻛ */
        private static int f98321 = 17;

        /* JADX INFO: renamed from: ｋ */
        private static int f98322 = -956168218;

        /* JADX INFO: renamed from: ﾇ */
        private static int f98323 = -1707127487;

        /* JADX INFO: renamed from: ﾒ */
        private static short[] f98324;

        /* JADX INFO: renamed from: ﻐ */
        private static String m92643(int i3, int i4, int i5, short s2, byte b3) {
            String string;
            synchronized (C13271m.f99031) {
                try {
                    StringBuilder sb = new StringBuilder();
                    int i6 = f98321;
                    int i7 = i5 + i6;
                    int i8 = i7 == -1 ? 1 : 0;
                    if (i8 != 0) {
                        byte[] bArr = f98320;
                        i7 = bArr != null ? (byte) (bArr[f98323 + i4] + i6) : (short) (f98324[f98323 + i4] + i6);
                    }
                    if (i7 > 0) {
                        C13271m.f99036 = ((i4 + i7) - 2) + f98323 + i8;
                        C13271m.f99032 = b3;
                        char c3 = (char) (i3 + f98322);
                        C13271m.f99033 = c3;
                        sb.append(c3);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034 = 1;
                        while (C13271m.f99034 < i7) {
                            byte[] bArr2 = f98320;
                            if (bArr2 != null) {
                                int i9 = C13271m.f99036;
                                C13271m.f99036 = i9 - 1;
                                C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                            } else {
                                short[] sArr = f98324;
                                int i10 = C13271m.f99036;
                                C13271m.f99036 = i10 - 1;
                                C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                            }
                            sb.append(C13271m.f99033);
                            C13271m.f99035 = C13271m.f99033;
                            C13271m.f99034++;
                        }
                    }
                    string = sb.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return string;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻐ */
        public final String mo92608() {
            f98318 = (f98319 + InterfaceC13347c3.d.b.f99513d) % 128;
            String strIntern = m92643(TextUtils.indexOf("", "") + 956168317, 1707127488 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), TextUtils.indexOf("", "", 0) - 18, (short) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) ((-35) - ExpandableListView.getPackedPositionGroup(0L))).intern();
            int i3 = f98318 + 59;
            f98319 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 18 / 0;
            }
            return strIntern;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ｋ */
        public final Class mo92610() {
            int i3 = f98319 + 51;
            int i4 = i3 % 128;
            f98318 = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 101;
            f98319 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 15 / 0;
            }
            return com.vungle.warren.VungleApiClient.class;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾒ */
        public final AbstractC13025bb mo92612() {
            C13054cd c13054cd = new C13054cd(m92643(956168335 - MotionEvent.axisFromString(""), 1707127520 - Drawable.resolveOpacity(0, 0), (-18) - Color.argb(0, 0, 0, 0), (short) ((-16777216) - Color.rgb(0, 0, 0)), (byte) (49 - ExpandableListView.getPackedPositionGroup(0L))).intern());
            int i3 = f98318 + 85;
            f98319 = i3 % 128;
            if (i3 % 2 != 0) {
                return c13054cd;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92641(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98308;
                int i4 = f98311;
                if (f98310) {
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
                if (f98309) {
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
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92641(null, null, 127 - View.getDefaultSize(0, 0), "\u0084\u008c\u008b\u0083\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0081\u0084\u0083\u0083\u0082\u0081").intern(), m92641(null, null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\u008f\u008e\u008d").intern());
        int i3 = f98307 + 5;
        f98312 = i3 % 128;
        if (i3 % 2 == 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        int i3 = f98312 + 19;
        f98307 = i3 % 128;
        return m92641(null, null, i3 % 2 == 0 ? ViewConfiguration.getJumpTapTimeout() - 46 : (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "\u0084\u008c\u008b\u0083\u008a\u0089").intern();
    }
}
