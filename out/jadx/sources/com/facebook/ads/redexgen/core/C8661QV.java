package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Utf8;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.QV */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8661QV extends FrameLayout {
    public static byte[] A0C;
    public static String[] A0D = {"5vYLtEaU9MAxDoI06TlJjFfWs8tiaGj", "TX23sib3Tj6X7eJy5cgYAILp0vVPLOiW", "Lxz50jZMaNdiu", "yIxUapHBf", "xsW4qvb7U5EMj5cNQbMl14i5qh6u6uOh", "8XLPt3rjq6gnj0Cd96o3z24ZTqMdgzej", "IIODaFrLnzdPntRGftRJpuPC", "ODWlzaCdU1siup4vWOfVQK22DnthNinE"};
    public static final float A0E;
    public static final RelativeLayout.LayoutParams A0F;
    public int A00;
    public long A01;
    public Map<String, String> A02;
    public final AbstractC9379cD A03;
    public final C71681b A04;
    public final C9237Zs A05;
    public final InterfaceC8208J7 A06;
    public final InterfaceC8507O1 A07;
    public final C8928Up A08;
    public final InterfaceC8659QT A09;
    public final AtomicBoolean A0A;
    public final AtomicBoolean A0B;

    public static String A06(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 9);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        String[] strArr = A0D;
        if (strArr[1].charAt(1) != strArr[5].charAt(1)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[7] = "Af0WM9g7Nak7nSkWG18ndsMVC8MahONd";
        strArr2[4] = "VergmF1iO6RBn6aZ7U2vBdquKGl77VZm";
        A0C = new byte[]{54, Ascii.DC2, 32, Ascii.f52483FS, 17, 9, 17, Ascii.DC2, Ascii.f52483FS, Ascii.NAK, 49, Ascii.DC4, 19, 34, 49, 48, 42, 45, 36, 99, 38, 49, 49, 44, 49, 68, 120, 117, 109, 117, 118, 120, 113, 52, 112, 123, 87, 96, 117, 87, 120, 125, 119, Ascii.DEL, 52, 96, 102, 125, 115, 115, 113, 102, 113, 112, 52, 99, 125, 96, 124, 52, 100, 102, 113, 57, 113, 98, 113, 122, 96, 52, 119, 120, 125, 119, Ascii.DEL, 103, 52, 119, 123, 97, 122, 96, 52, 117, 122, 112, 52, 80, 113, 120, 117, 109, Ascii.f52480CR, 49, 60, 36, 60, Utf8.REPLACEMENT_BYTE, 49, 56, Ascii.f52483FS, 57, 46, Ascii.f52493VT, 52, 56, 42, 114, 117, 119, 121, 126, 48, 124, Ascii.DEL, 113, 116, 121, 126, 119, 48, 98, 117, 125, Ascii.DEL, 100, 117, 48, 96, 124, 113, 105, 113, 114, 124, 117, 34, 45, 40, 34, 42, 50, 5, 4, Ascii.f52480CR, 0, Ascii.CAN, 114, 110, 99, 123, 99, 96, 110, 103, 52, 40, 37, 61, 37, 38, 40, 33, Ascii.ESC, 54, 33, 41, 43, 48, 33, 95, 72, 64, 66, 89, 72, 114, 94, 72, 94, 94, 68, 66, 67, 114, 68, 73, 78, 85, 81, 95, 84, 119, 101, 98, 95, 118, 105, 101, 119};
    }

    static {
        A09();
        A0E = (int) (AbstractC8345LP.A02 * 4.0f);
        A0F = new RelativeLayout.LayoutParams(-1, -1);
    }

    public C8661QV(C9237Zs c9237Zs, AbstractC9379cD abstractC9379cD, C71681b c71681b, InterfaceC8208J7 interfaceC8208J7, InterfaceC8659QT interfaceC8659QT, Map<String, String> playableMetricsData) {
        super(c9237Zs);
        this.A0A = new AtomicBoolean(false);
        this.A0B = new AtomicBoolean(false);
        this.A01 = -1L;
        this.A00 = 0;
        this.A07 = new AbstractC8931Us() { // from class: com.facebook.ads.redexgen.X.9Y
            @Override // com.facebook.ads.redexgen.core.InterfaceC8507O1
            public final void ABD() {
            }

            @Override // com.facebook.ads.redexgen.core.AbstractC8931Us, com.facebook.ads.redexgen.core.InterfaceC8507O1
            public final void ABx(int i3, String str) {
                this.A00.A0B.set(true);
                this.A00.A09.ACV();
            }

            @Override // com.facebook.ads.redexgen.core.InterfaceC8507O1
            public final void ACA() {
                if (this.A00.A0B.get() || !this.A00.A0A.compareAndSet(false, true)) {
                    return;
                }
                this.A00.A09.ACA();
            }

            @Override // com.facebook.ads.redexgen.core.InterfaceC8507O1
            public final void AEC() {
                this.A00.A09.AEC();
            }
        };
        this.A05 = c9237Zs;
        this.A03 = abstractC9379cD;
        this.A04 = c71681b;
        this.A06 = interfaceC8208J7;
        this.A09 = interfaceC8659QT;
        this.A02 = playableMetricsData;
        this.A08 = A04();
        if (C8187Im.A1p(this.A05)) {
            this.A05.A0A().AHO(this.A08, this.A03.A1U(), false);
        }
        addView(this.A08, A0F);
    }

    public static /* synthetic */ int A00(C8661QV c8661qv) {
        int i3 = c8661qv.A00;
        c8661qv.A00 = i3 + 1;
        return i3;
    }

    private C8928Up A04() {
        C8928Up c8928Up = new C8928Up(this.A05, (WeakReference<InterfaceC8507O1>) new WeakReference(this.A07), 10, C8187Im.A1y(this.A05));
        c8928Up.setCornerRadius(A0E);
        c8928Up.setLogMultipleImpressions(false);
        c8928Up.setCheckAssetsByJavascriptBridge(false);
        c8928Up.setWebViewTimeoutInMillis(this.A04.A09());
        c8928Up.setRequestId(this.A03.A0l());
        c8928Up.setOnTouchListener(new ViewOnTouchListenerC8660QU(this));
        WebSettings settings = c8928Up.getSettings();
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT > 16) {
            c8928Up.addJavascriptInterface(new C8662QW(this.A05, this, this.A06, this.A02, this.A03.A1U()), A06(0, 12, 121));
        }
        return c8928Up;
    }

    public final void A0A() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.A01;
        C75638F c75638f = new C75638F(A06(25, 67, 29));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A06(136, 6, 72), this.A00);
            jSONObject.put(A06(142, 5, 104), jCurrentTimeMillis);
            jSONObject.put(A06(187, 5, 51), this.A03.A1U());
        } catch (JSONException e3) {
            Log.e(A06(92, 15, 84), A06(12, 13, 74), e3);
        }
        c75638f.A07(jSONObject);
        c75638f.A05(1);
        InterfaceC75618D interfaceC75618DA07 = this.A05.A07();
        int i3 = AbstractC75628E.A2D;
        String strA06 = A06(147, 8, 11);
        interfaceC75618DA07.AA1(strA06, i3, c75638f);
        this.A00 = 0;
        if (!C8187Im.A1k(this.A05)) {
            this.A09.ABe();
            return;
        }
        if (jCurrentTimeMillis <= C8187Im.A0J(this.A05)) {
            InterfaceC8659QT interfaceC8659QT = this.A09;
            String[] strArr = A0D;
            if (strArr[7].charAt(0) == strArr[4].charAt(0)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0D;
            strArr2[1] = "0XAlcIRGce3nNmobAWWNAzxTwWjfpKo1";
            strArr2[5] = "vX4VpuJxASYV4FwrDvVxGQ4QiWthZxUm";
            interfaceC8659QT.ABe();
            return;
        }
        c75638f.A05(0);
        this.A05.A07().AA0(strA06, AbstractC75628E.A2E, c75638f);
    }

    public final void A0B() {
        String strA0F;
        if (this.A04.A0N()) {
            C75638F c75638f = new C75638F(A06(107, 29, 25));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(A06(170, 17, 36), this.A04.A0I());
                jSONObject.put(A06(187, 5, 51), this.A03.A1U());
            } catch (JSONException e3) {
                String strA06 = A06(92, 15, 84);
                String strA07 = A06(12, 13, 74);
                String[] strArr = A0D;
                if (strArr[1].charAt(1) != strArr[5].charAt(1)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0D;
                strArr2[3] = "qKqF8GsLC";
                strArr2[6] = "yUBs4wOBB81EmWZp6CsNCuI0";
                Log.e(strA06, strA07, e3);
            }
            c75638f.A07(jSONObject);
            c75638f.A05(1);
            InterfaceC75618D interfaceC75618DA07 = this.A05.A07();
            int i3 = AbstractC75628E.A2G;
            String strA08 = A06(155, 15, 77);
            interfaceC75618DA07.AA1(strA08, i3, c75638f);
            if (C8187Im.A0o(this.A05) && AbstractC8374Ls.A00(this.A05) == EnumC8373Lr.A07) {
                this.A05.A07().AA1(strA08, AbstractC75628E.A2F, c75638f);
                this.A07.ABx(0, null);
                String[] strArr3 = A0D;
                if (strArr3[1].charAt(1) != strArr3[5].charAt(1)) {
                    String[] strArr4 = A0D;
                    strArr4[7] = "eYeTyqsAvkMxTzxGPJMzaaOJBs1WoRUE";
                    strArr4[4] = "DGSgvEgHkFrTWskIwQomZOyU4ros1fyW";
                    return;
                } else {
                    String[] strArr5 = A0D;
                    strArr5[1] = "QXwUk7ZcYbXDO6xLw92fyo5XHWgn18Du";
                    strArr5[5] = "iXthj0ZXJZZP0QlicLBvNNfJ4d5EWvqr";
                    return;
                }
            }
        }
        try {
            C8928Up c8928Up = this.A08;
            if (!TextUtils.isEmpty(this.A04.A0C())) {
                strA0F = this.A04.A0C();
            } else {
                strA0F = this.A04.A0F();
            }
            c8928Up.loadUrl(strA0F);
        } catch (Exception e4) {
            this.A05.A07().AA0(A06(PsExtractor.AUDIO_STREAM, 8, 9), AbstractC75628E.A2f, new C75638F(e4));
        }
    }

    public final void A0C() {
        if (C8187Im.A1p(this.A05)) {
            this.A05.A0A().AHC(this.A08);
        }
        this.A08.removeJavascriptInterface(A06(0, 12, 121));
        this.A08.destroy();
    }

    public C8377Lv getTouchDataRecorder() {
        return this.A08.getTouchDataRecorder();
    }

    public C8738Rk getViewabilityChecker() {
        return this.A08.getViewabilityChecker();
    }
}
