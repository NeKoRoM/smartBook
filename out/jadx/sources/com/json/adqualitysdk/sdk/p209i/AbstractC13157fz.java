package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.BuildConfig;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fz */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC13157fz implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻛ */
    private static long f98214 = 725558221159602927L;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98215 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98216 = 1;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fz$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static class c extends AbstractC13157fz {

        /* JADX INFO: renamed from: ﱡ */
        private static int f98217 = 1;

        /* JADX INFO: renamed from: ﺙ */
        private static int f98218 = 0;

        /* JADX INFO: renamed from: ﻐ */
        private static int f98219 = 1905358668;

        /* JADX INFO: renamed from: ﻛ */
        private static int f98220 = 885412331;

        /* JADX INFO: renamed from: ｋ */
        private static int f98221 = 86;

        /* JADX INFO: renamed from: ﾇ */
        private static byte[] f98222 = {49, 67, -55, Ascii.NAK, -57, 52, Ascii.DC2, -11, 49, -29, 41, 53, -27, 43, -33, 51, 115, -11, 49, -29, 111, -21, 54, -33, 39, -41, -39, -29, -35, 65, 32, -13, -38, 40, 0};

        /* JADX INFO: renamed from: ﾒ */
        private static short[] f98223;

        /* JADX INFO: renamed from: ｋ */
        private static String m92620(int i3, int i4, int i5, short s2, byte b3) {
            String string;
            synchronized (C13271m.f99031) {
                try {
                    StringBuilder sb = new StringBuilder();
                    int i6 = f98221;
                    int i7 = i5 + i6;
                    int i8 = i7 == -1 ? 1 : 0;
                    if (i8 != 0) {
                        byte[] bArr = f98222;
                        i7 = bArr != null ? (byte) (bArr[f98220 + i4] + i6) : (short) (f98223[f98220 + i4] + i6);
                    }
                    if (i7 > 0) {
                        C13271m.f99036 = ((i4 + i7) - 2) + f98220 + i8;
                        C13271m.f99032 = b3;
                        char c3 = (char) (i3 + f98219);
                        C13271m.f99033 = c3;
                        sb.append(c3);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034 = 1;
                        while (C13271m.f99034 < i7) {
                            byte[] bArr2 = f98222;
                            if (bArr2 != null) {
                                int i9 = C13271m.f99036;
                                C13271m.f99036 = i9 - 1;
                                C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                            } else {
                                short[] sArr = f98223;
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
            f98217 = (f98218 + BuildConfig.API_LEVEL) % 128;
            String strIntern = m92620((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1905358570, (-885412331) - (ViewConfiguration.getFadingEdgeLength() >> 16), (-51) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (short) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) - 7), (byte) (45 - (ViewConfiguration.getScrollBarSize() >> 8))).intern();
            f98218 = (f98217 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
            return strIntern;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ｋ */
        public final Class mo92610() {
            int i3 = f98217 + 51;
            f98218 = i3 % 128;
            if (i3 % 2 == 0) {
                return TTAdSdk.class;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fz$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static class d extends AbstractC13157fz {

        /* JADX INFO: renamed from: ﻐ */
        private static long f98224 = 2020078397705435250L;

        /* JADX INFO: renamed from: ﻛ */
        private static int f98225 = 0;

        /* JADX INFO: renamed from: ｋ */
        private static char f98226 = 0;

        /* JADX INFO: renamed from: ﾇ */
        private static int f98227 = 1;

        /* JADX INFO: renamed from: ﾒ */
        private static int f98228;

        /* JADX INFO: renamed from: ﻐ */
        private static String m92621(String str, String str2, String str3, char c3, int i3) {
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
                            cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98224) ^ ((long) f98228)) ^ ((long) f98226));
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
            f98227 = (f98225 + 71) % 128;
            String strIntern = m92621("㡲醬슙ᰈ", "궼゠쫍\uf769炃滻䭳좨꿯椖♖滰疽䣖\ue3e1㊧傃骗黮௨㋡吇置\u0cd0誜誨㦼≮뉫뿆炗˟\uf489؝䭳귓Ꞥⵍ鸔猿鷳霤뀬", "携肿\uf29f\udbdd", (char) (56818 - TextUtils.getCapsMode("", 0, 0)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1618952349).intern();
            f98227 = (f98225 + 21) % 128;
            return strIntern;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ｋ */
        public final Class mo92610() {
            int i3 = f98225 + 95;
            f98227 = i3 % 128;
            if (i3 % 2 != 0) {
                return PAGSdk.class;
            }
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92619(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98214, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98214));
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92619("\uf011ἱࡢ\u0a11\uf072ֱ㷒媲鯈駹ꦌ뛷✛\ued25ԛ∶덜䅦焕鹴庀횀\ueccf\uf5c9", 1 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern(), m92619("ᐺ龐\ud90dﰪᐍ蕑\uece3", ExpandableListView.getPackedPositionType(0L) + 1).intern());
        int i3 = f98215 + 9;
        f98216 = i3 % 128;
        if (i3 % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98216 = (f98215 + 67) % 128;
        String strIntern = m92619("릚娣쵞ᄑ맸䂵\uf8f4䆹퉂\udce9沪귻溇", 1 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern();
        int i3 = f98216 + 45;
        f98215 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 99 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13032bi c13032bi = new C13032bi(m92619("릚娣쵞ᄑ맸䂵\uf8f4䆹퉂\udce9沪귻溇", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern());
        f98215 = (f98216 + 29) % 128;
        return c13032bi;
    }
}
