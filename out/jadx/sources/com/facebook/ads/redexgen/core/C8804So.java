package com.facebook.ads.redexgen.core;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Unexpected interfaces in signature: [com.facebook.ads.internal.util.common.Stateful<android.os.Bundle>] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.So */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8804So {
    public static byte[] A0L;
    public static String[] A0M = {"pLRRT7xfKKmC", "sDjB9WgW1E6gHf8gwZURHsTrfoUrQz1T", "uiJP8xmaVv", "5XKoBHy1xynVgVvyT837PyBbXD1HwArb", "BpJCepaU8WbBulVTB", "9USxYKvyty1bKFarGQoBTCJfC9", "y9X2NkRV2raN2WQBQaXrllWfrJ", "7FHQr1tSmfn5NF7ZWaBxZ9Q6x0"};
    public int A01;
    public int A02;
    public InterfaceC8677Ql A03;
    public boolean A05;
    public boolean A07;
    public boolean A08;
    public boolean A0B;
    public final C9324bK A0C;
    public final C9237Zs A0D;
    public final InterfaceC8208J7 A0E;
    public final InterfaceC8676Qk A0F;
    public final InterfaceC8682Qq A0G;
    public final C8683Qr A0H;
    public final String A0J;
    public final Map<String, String> A0K;
    public final Object A0I = new Object();
    public boolean A06 = false;
    public boolean A09 = false;
    public boolean A0A = false;
    public int A00 = 0;
    public String A04 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 34 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C8804So(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, InterfaceC8676Qk interfaceC8676Qk, String str, boolean z2, int i3, int i4, boolean z3, Bundle bundle, Map<String, String> map, InterfaceC8682Qq interfaceC8682Qq) {
        this.A02 = 0;
        this.A01 = 0;
        this.A05 = false;
        this.A0B = false;
        this.A07 = false;
        this.A0D = c9237Zs;
        this.A0E = interfaceC8208J7;
        this.A0F = interfaceC8676Qk;
        this.A0J = str;
        this.A0K = map;
        this.A08 = z2;
        this.A07 = z3;
        this.A0G = interfaceC8682Qq;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8806Sq(this, 0.5d, -1.0d, 2.0d, true));
        arrayList.add(new C8805Sp(this, 1.0E-7d, -1.0d, 0.001d, false));
        if (bundle != null) {
            this.A0C = new C9324bK(arrayList, bundle.getBundle(A0G(6, 16, 57)), this.A0G);
            this.A02 = bundle.getInt(A0G(97, 18, 74));
            this.A01 = bundle.getInt(A0G(79, 18, 108));
        } else {
            this.A02 = i3;
            this.A01 = i4;
            this.A0C = new C9324bK(arrayList, this.A0G);
        }
        this.A05 = C8187Im.A2K(this.A0D);
        this.A0B = C8187Im.A2O(this.A0D);
        this.A0H = new C8683Qr(new Handler(), this);
    }

    public static String A0G(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0N() {
        A0L = new byte[]{-86, -84, -67, -78, -72, -73, -53, -50, -69, -33, -53, -42, -45, -34, -29, -73, -53, -40, -53, -47, -49, -36, -75, -56, -67, -63, -71, -77, -63, -57, -65, -48, -59, -55, -63, -71, -70, -63, -76, -74, -55, -66, -62, -70, -76, -62, -56, -42, -41, -34, -47, -24, -26, -37, -33, -41, -47, -33, -27, -49, -32, -49, -40, -34, -55, -45, -40, -50, -49, -30, -69, -50, -59, -58, -62, -73, -49, -69, -56, 9, -2, Ascii.DLE, 17, -33, Ascii.f52482FF, Ascii.DC2, Ascii.f52493VT, 1, -2, Ascii.f52489SI, Ascii.SYN, -15, 6, 10, 2, -22, -16, -25, -36, -18, -17, -53, -19, -22, -30, -19, -32, -18, -18, -49, -28, -24, -32, -56, -50, -46, -56, -58, -39, -60, -46, -40, -17, -27, -8, -10, -31, -17, -11, -38, -46, -35, -39, -5, -3, -16, -5, -5, -1, -62, -58, -69, -65, -73, -44, -37, 6, -5, -1, -9, -30, -40, -51, -18, -28, -27, -4, -14, -13, -25, -2, -6, -12, -20, -13, -19, -12, -28, -30, -41, -37, -45, -51, -37, -31, -85, -84, -108, -89, -88, -93, Ascii.f52492US, 32, 10, 19, Ascii.DC4, 10, -70, -69, -79, -91, -68, -63, -77, -72, -82, -71, -63};
    }

    static {
        A0N();
    }

    private final float A0F() {
        return AbstractC8382M0.A00(this.A0D) * this.A0F.getVolume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A0I(EnumC8678Qm enumC8678Qm) {
        int currentPositionInMillis = this.A0F.getCurrentPositionInMillis();
        int i3 = this.A00 + 1;
        this.A00 = i3;
        return A0J(enumC8678Qm, currentPositionInMillis, i3);
    }

    private Map<String, String> A0J(EnumC8678Qm enumC8678Qm, int i3, int i4) {
        HashMap map = new HashMap();
        AbstractC8382M0.A03(map, this.A0F.getVideoStartReason() == EnumC8684Qs.A02, !this.A0F.A9U());
        A0T(map);
        A0R(map);
        A0V(map, i3);
        A0U(map);
        A0S(map);
        A0m(enumC8678Qm, map);
        map.put(A0G(0, 6, 24), String.valueOf(enumC8678Qm.A00));
        map.put(A0G(59, 11, 57), String.valueOf(i4));
        return map;
    }

    private void A0L() {
        if (this.A07 && this.A06) {
            return;
        }
        A0Q(this.A0J, A0I(EnumC8678Qm.A04));
    }

    private void A0M() {
        if (this.A07 && this.A06) {
            return;
        }
        String str = this.A0J;
        String[] strArr = A0M;
        if (strArr[2].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0M[6] = "FJm4aBnN5GbAhpBnCwQDj";
        A0Q(str, A0I(EnumC8678Qm.A0A));
    }

    private final void A0O(int i3, boolean z2, boolean z3) {
        if (i3 <= 0.0d || i3 < this.A02) {
            return;
        }
        if (i3 > this.A02) {
            this.A0C.A06((i3 - this.A02) / 1000.0f, A0F());
            double dA8i = this.A0G.A8i();
            if (dA8i < 0.5d && C8187Im.A1Y(this.A0D)) {
                this.A0D.A0E().AHM(String.valueOf(dA8i));
            }
            this.A02 = i3;
            if (z3 || i3 - this.A01 >= 5000) {
                String str = this.A0J;
                EnumC8678Qm enumC8678Qm = EnumC8678Qm.A09;
                int i4 = this.A00 + 1;
                this.A00 = i4;
                A0Q(str, A0J(enumC8678Qm, i3, i4));
                this.A01 = this.A02;
                this.A0C.A05();
                return;
            }
        }
        if (z2) {
            if (this.A07 && this.A06) {
                return;
            }
            this.A06 = true;
            String str2 = this.A0J;
            EnumC8678Qm enumC8678Qm2 = EnumC8678Qm.A09;
            int i5 = this.A00 + 1;
            this.A00 = i5;
            A0Q(str2, A0J(enumC8678Qm2, i3, i5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0Q(String str, Map<String, String> data) {
        this.A0E.AAb(str, data);
        if (this.A03 != null) {
            this.A03.ACZ();
        }
    }

    private void A0R(Map<String, String> params) {
        C72202R c72202rA03 = this.A0C.A03();
        C72192Q c72192qA00 = c72202rA03.A00();
        params.put(A0G(181, 3, 120), String.valueOf(c72192qA00.A00()));
        params.put(A0G(184, 3, 108), String.valueOf(c72192qA00.A06()));
        params.put(A0G(187, 5, 19), String.valueOf(c72192qA00.A03()));
        params.put(A0G(167, 8, 61), String.valueOf(c72192qA00.A02() * 1000.0d));
        params.put(A0G(47, 12, 65), String.valueOf(c72192qA00.A01() * 1000.0d));
        params.put(A0G(122, 7, 81), String.valueOf(c72192qA00.A04() * 1000.0d));
        if (this.A04 != null) {
            params.put(A0G(175, 6, 4), this.A04);
        }
        C72192Q c72192qA01 = c72202rA03.A01();
        params.put(A0G(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, 3, 59), String.valueOf(c72192qA01.A00()));
        params.put(A0G(153, 3, 71), String.valueOf(c72192qA01.A06()));
        params.put(A0G(156, 5, 85), String.valueOf(c72192qA01.A03()));
        params.put(A0G(22, 8, 35), String.valueOf(c72192qA01.A02() * 1000.0d));
        params.put(A0G(35, 12, 36), String.valueOf(c72192qA01.A01() * 1000.0d));
        params.put(A0G(BuildConfig.API_LEVEL, 7, 52), String.valueOf(c72192qA01.A04() * 1000.0d));
    }

    private void A0S(Map<String, String> params) {
        if (this.A0K != null) {
            params.putAll(this.A0K);
        }
    }

    private void A0T(Map<String, String> map) {
        map.put(A0G(70, 9, 37), String.valueOf(this.A0F.A9R()));
        map.put(A0G(133, 4, 90), Long.toString(this.A0F.getInitialBufferTime()));
    }

    private void A0U(Map<String, String> params) {
        Rect rect = new Rect();
        this.A0F.getGlobalVisibleRect(rect);
        params.put(A0G(137, 2, 90), String.valueOf(rect.top));
        params.put(A0G(131, 2, 60), String.valueOf(rect.left));
        params.put(A0G(TsExtractor.TS_STREAM_TYPE_AC3, 2, 57), String.valueOf(this.A0F.getMeasuredHeight()));
        params.put(A0G(144, 2, 51), String.valueOf(this.A0F.getMeasuredWidth()));
        WindowManager windowManager = (WindowManager) this.A0D.getSystemService(A0G(PsExtractor.AUDIO_STREAM, 6, 25));
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        params.put(A0G(161, 3, 83), String.valueOf(displayMetrics.heightPixels));
        params.put(A0G(164, 3, 76), String.valueOf(displayMetrics.widthPixels));
    }

    private void A0V(Map<String, String> map, int i3) {
        map.put(A0G(30, 5, 43), String.valueOf(System.currentTimeMillis()));
        map.put(A0G(139, 5, 33), String.valueOf(this.A01 / 1000.0f));
        map.put(A0G(146, 4, 97), String.valueOf(i3 / 1000.0f));
    }

    public final int A0a() {
        return this.A02;
    }

    public final Bundle A0b() {
        A0k(A0a(), A0a());
        Bundle bundle = new Bundle();
        bundle.putInt(A0G(97, 18, 74), this.A02);
        bundle.putInt(A0G(79, 18, 108), this.A01);
        bundle.putBundle(A0G(6, 16, 57), this.A0C.A02());
        return bundle;
    }

    public final void A0c() {
        if (this.A07 && this.A06) {
            return;
        }
        A0Q(this.A0J, A0I(EnumC8678Qm.A07));
    }

    public final void A0d() {
        if (this.A07 && this.A06) {
            return;
        }
        A0Q(this.A0J, A0I(EnumC8678Qm.A08));
    }

    public final void A0e() {
        if (A0F() < 0.05d) {
            synchronized (this.A0I) {
                if (this.A08) {
                    A0L();
                    this.A08 = false;
                }
            }
            return;
        }
        synchronized (this.A0I) {
            if (!this.A08) {
                A0M();
                this.A08 = true;
            }
        }
    }

    public final void A0f() {
        this.A0D.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.A0H);
    }

    public final void A0g() {
        this.A0D.getContentResolver().unregisterContentObserver(this.A0H);
    }

    public final void A0h(int i3) {
        if (this.A07 && this.A06) {
            return;
        }
        this.A0C.A04();
        A0Q(this.A0J, A0I(EnumC8678Qm.A05));
        if (this.A05) {
            A0O(i3, false, true);
        } else {
            A0O(i3, false, ((double) i3) < 2000.0d);
        }
        if (this.A0B) {
            this.A0C.A05();
        }
    }

    public final void A0i(int i3) {
        A0O(i3, true, false);
        if (!this.A07) {
            this.A01 = 0;
            this.A02 = 0;
        }
        this.A0C.A05();
        this.A0C.A04();
    }

    public final void A0j(int i3) {
        A0O(i3, false, false);
    }

    public final void A0k(int i3, int i4) {
        A0O(i3, true, false);
        this.A01 = i4;
        this.A02 = i4;
        this.A0C.A05();
        this.A0C.A04();
    }

    public final void A0l(InterfaceC8677Ql interfaceC8677Ql) {
        this.A03 = interfaceC8677Ql;
    }

    public void A0m(EnumC8678Qm enumC8678Qm, Map<String, String> params) {
    }

    public final void A0n(C8804So c8804So) {
        c8804So.A06 = this.A06;
        c8804So.A07 = this.A07;
        c8804So.A0A = this.A0A;
        c8804So.A09 = this.A09;
        c8804So.A02 = this.A02;
        c8804So.A01 = this.A01;
    }
}
