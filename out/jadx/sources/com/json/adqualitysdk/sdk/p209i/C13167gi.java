package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mintegral.msdk.MIntegralSDK;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gi */
/* JADX INFO: loaded from: classes3.dex */
public final class C13167gi {

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gi$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static class b implements InterfaceC13162gd {

        /* JADX INFO: renamed from: ﺙ */
        private static int f98262 = 1;

        /* JADX INFO: renamed from: ﻐ */
        private static char f98263 = 65091;

        /* JADX INFO: renamed from: ﻛ */
        private static int f98264 = 0;

        /* JADX INFO: renamed from: ｋ */
        private static char f98265 = 35155;

        /* JADX INFO: renamed from: ﾇ */
        private static char f98266 = 63775;

        /* JADX INFO: renamed from: ﾒ */
        private static char f98267 = 13473;

        /* JADX INFO: renamed from: ｋ */
        private static String m92629(String str, int i3) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (C13265k.f98996) {
                try {
                    char[] cArr2 = new char[cArr.length];
                    C13265k.f98995 = 0;
                    char[] cArr3 = new char[2];
                    while (true) {
                        int i4 = C13265k.f98995;
                        if (i4 < cArr.length) {
                            cArr3[0] = cArr[i4];
                            cArr3[1] = cArr[i4 + 1];
                            int i5 = 58224;
                            for (int i6 = 0; i6 < 16; i6++) {
                                char c3 = cArr3[1];
                                char c4 = cArr3[0];
                                char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98263)) ^ ((c4 >>> 5) + f98266)));
                                cArr3[1] = c5;
                                cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98267) ^ ((c5 + i5) ^ ((c5 << 4) + f98265))));
                                i5 -= 40503;
                            }
                            int i7 = C13265k.f98995;
                            cArr2[i7] = cArr3[0];
                            cArr2[i7 + 1] = cArr3[1];
                            C13265k.f98995 = i7 + 2;
                        } else {
                            str2 = new String(cArr2, 0, i3);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻐ */
        public final String mo92608() {
            f98264 = (f98262 + 105) % 128;
            String strIntern = m92629("ổ\ue0ca๗熹⽕猍⻞韊槹럗䭵쎍标ꍺ㹻ꊉ择窿꤁妀蒢쑾\ue0dd◭邭皱\ud83d虪㻑ꋕ뾇窳", (-16777185) - Color.rgb(0, 0, 0)).intern();
            int i3 = f98262 + 107;
            f98264 = i3 % 128;
            if (i3 % 2 == 0) {
                return strIntern;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻛ */
        public final C13238iz.b mo92609() {
            C13238iz.b bVar = new C13238iz.b(m92629("ổ\ue0caὛ垇\udf59ᜎ仓ʩᨦ㧦\uddcc\udcf3刹퉴\ue0dd◭邭皱\ud83d虪", 19 - ExpandableListView.getPackedPositionChild(0L)).intern(), m92629("骔⃰夽ꎠ", 3 - Color.red(0)).intern());
            int i3 = f98262 + 65;
            f98264 = i3 % 128;
            if (i3 % 2 == 0) {
                return bVar;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ｋ */
        public final Class mo92610() {
            int i3 = (f98262 + 15) % 128;
            f98264 = i3;
            int i4 = i3 + 23;
            f98262 = i4 % 128;
            if (i4 % 2 != 0) {
                return MIntegralSDK.class;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾇ */
        public final String mo92611() {
            f98262 = (f98264 + 33) % 128;
            String strIntern = m92629("⽕猍⻞韊槹럗䭵쎍竫樬", 9 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
            int i3 = f98262 + 63;
            f98264 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 24 / 0;
            }
            return strIntern;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾒ */
        public final AbstractC13025bb mo92612() {
            AbstractC13045bv.a aVar = new AbstractC13045bv.a(m92629("⽕猍⻞韊槹럗䭵쎍竫樬", 10 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))).intern());
            f98264 = (f98262 + 31) % 128;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gi$e */
    /* JADX INFO: loaded from: classes2.dex */
    public static class e implements InterfaceC13162gd {

        /* JADX INFO: renamed from: ﻛ */
        private static char[] f98268 = {'f', 200, 204, 221, 231, 230, 231, 238, 219, 200, 190, 205, 232, 236, 241, 206, 202, 231, 230, 231, 238, 235, 232, 206, 206, 239, 234, ':', 'l', 'f', 'l', 'i', 'f', 'g', 'i', 'n', 'n', 'i', 'd', 'k', 'q', 'p', 'r', 'Q', 'N', 'k', 'k', 27, '2', '/', 'k', 212, 212, 218, 213, 207, 213, 210, 207};

        /* JADX INFO: renamed from: ｋ */
        private static int f98269 = 0;

        /* JADX INFO: renamed from: ﾒ */
        private static int f98270 = 1;

        /* JADX INFO: renamed from: ﾇ */
        private static String m92630(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
            String str2;
            Object bytes = str;
            if (str != null) {
                bytes = str.getBytes("ISO-8859-1");
            }
            byte[] bArr = (byte[]) bytes;
            synchronized (C13158g.f98230) {
                try {
                    int i3 = iArr[0];
                    int i4 = iArr[1];
                    int i5 = iArr[2];
                    int i6 = iArr[3];
                    char[] cArr = new char[i4];
                    System.arraycopy(f98268, i3, cArr, 0, i4);
                    if (bArr != null) {
                        char[] cArr2 = new char[i4];
                        C13158g.f98229 = 0;
                        char c3 = 0;
                        while (true) {
                            int i7 = C13158g.f98229;
                            if (i7 >= i4) {
                                break;
                            }
                            if (bArr[i7] == 1) {
                                cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                            } else {
                                cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                            }
                            c3 = cArr2[i7];
                            C13158g.f98229 = i7 + 1;
                        }
                        cArr = cArr2;
                    }
                    if (i6 > 0) {
                        char[] cArr3 = new char[i4];
                        System.arraycopy(cArr, 0, cArr3, 0, i4);
                        int i8 = i4 - i6;
                        System.arraycopy(cArr3, 0, cArr, i8, i6);
                        System.arraycopy(cArr3, i6, cArr, 0, i8);
                    }
                    if (z2) {
                        char[] cArr4 = new char[i4];
                        C13158g.f98229 = 0;
                        while (true) {
                            int i9 = C13158g.f98229;
                            if (i9 >= i4) {
                                break;
                            }
                            cArr4[i9] = cArr[(i4 - i9) - 1];
                            C13158g.f98229 = i9 + 1;
                        }
                        cArr = cArr4;
                    }
                    if (i5 > 0) {
                        C13158g.f98229 = 0;
                        while (true) {
                            int i10 = C13158g.f98229;
                            if (i10 >= i4) {
                                break;
                            }
                            cArr[i10] = (char) (cArr[i10] - iArr[2]);
                            C13158g.f98229 = i10 + 1;
                        }
                    }
                    str2 = new String(cArr);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻐ */
        public final String mo92608() {
            int i3 = f98269 + 5;
            f98270 = i3 % 128;
            return (i3 % 2 == 0 ? m92630("\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000", false, new int[]{0, 27, TsExtractor.TS_STREAM_TYPE_AC3, 0}) : m92630("\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000", true, new int[]{0, 27, TsExtractor.TS_STREAM_TYPE_AC3, 0})).intern();
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﻛ */
        public final C13238iz.b mo92609() {
            C13238iz.b bVar = new C13238iz.b(m92630("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001", false, new int[]{27, 20, 0, 6}).intern(), m92630("\u0001\u0001\u0000", false, new int[]{47, 3, 0, 3}).intern());
            f98269 = (f98270 + 33) % 128;
            return bVar;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ｋ */
        public final Class mo92610() {
            int i3 = f98269 + 85;
            int i4 = i3 % 128;
            f98270 = i4;
            if (i3 % 2 == 0) {
                throw null;
            }
            f98269 = (i4 + 125) % 128;
            return MBridgeSDK.class;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾇ */
        public final String mo92611() {
            f98269 = (f98270 + 9) % 128;
            String strIntern = m92630("\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", false, new int[]{50, 9, 105, 0}).intern();
            int i3 = f98270 + 65;
            f98269 = i3 % 128;
            if (i3 % 2 == 0) {
                return strIntern;
            }
            throw null;
        }

        @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
        /* JADX INFO: renamed from: ﾒ */
        public final AbstractC13025bb mo92612() {
            AbstractC13045bv.e eVar = new AbstractC13045bv.e(m92630("\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", false, new int[]{50, 9, 105, 0}).intern());
            f98270 = (f98269 + 97) % 128;
            return eVar;
        }
    }

    public C13167gi() {
    }

    public C13167gi(Context context) {
        context.getApplicationContext();
    }
}
