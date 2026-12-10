package com.facebook.ads.redexgen.core;

import android.graphics.Color;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1O */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71551O implements Serializable {
    public static byte[] A09 = null;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final long serialVersionUID = 8946536326456653736L;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A09 = new byte[]{110, 125, 126, 125, -126, 125, -111, 121, -118, -72, -118, -68, -117, -116, -77, -55, -64, -55, -60, -55, -13, -113, -46, -94, -46, -93, -46, -91, -128, -61, -61, -111, -115, -107, -115, -61, -61, -64, -62, -62, -60, -51, -45, -66, -62, -50, -53, -50, -47, Ascii.CAN, Ascii.f52484GS, Ascii.NAK, Ascii.f52481EM, 37, 34, 37, 40, Ascii.SYN, 35, Ascii.CAN, 45, 19, Ascii.ETB, 35, 32, 35, 38, Ascii.ESC, 44, Ascii.f52481EM, Ascii.ETB, Ascii.ESC, 39, 36, 39, 42, Ascii.f52490SO, Ascii.f52492US, Ascii.f52482FF, 10, Ascii.f52490SO, Ascii.SUB, Ascii.ETB, Ascii.SUB, Ascii.f52484GS, 10, Ascii.SUB, 33, Ascii.DLE, Ascii.f52484GS, 10, Ascii.CAN, Ascii.DLE, Ascii.f52489SI, Ascii.DC4, Ascii.f52482FF, 17, 34, Ascii.f52489SI, Ascii.f52480CR, 34, 19, 38, 34, Ascii.f52480CR, 17, Ascii.f52484GS, Ascii.SUB, Ascii.f52484GS, 32, -16, 1, -18, -20, 1, -14, 5, 1, -20, -16, -4, -7, -4, -1, -20, -4, 3, -14, -1, -20, -6, -14, -15, -10, -18, 48, 50, Ascii.f52492US, 49, 38, 49, 41, 34, Ascii.f52483FS, 32, 44, 41, 44, 47, Ascii.f52484GS, Ascii.DC2, Ascii.f52484GS, Ascii.NAK, Ascii.f52490SO, 8, Ascii.f52482FF, Ascii.CAN, Ascii.NAK, Ascii.CAN, Ascii.ESC};
    }

    static {
        A03();
        A0A = Color.parseColor(A02(14, 7, 76));
        A0B = Color.parseColor(A02(7, 7, 18));
        A0C = Color.parseColor(A02(21, 7, 40));
        String strA02 = A02(28, 9, 25);
        A0D = Color.parseColor(strA02);
        A0E = Color.parseColor(A02(0, 7, 7));
        A0F = Color.parseColor(strA02);
    }

    public C71551O(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.A00 = i3;
        this.A01 = i4;
        this.A02 = i5;
        this.A03 = i6;
        this.A04 = i7;
        this.A05 = i8;
        this.A06 = i9;
        this.A07 = i10;
        this.A08 = i11;
    }

    public static int A00(JSONObject jSONObject, String str, int i3) {
        if (jSONObject != null && jSONObject.has(str)) {
            return Color.parseColor(jSONObject.optString(str));
        }
        return i3;
    }

    public static C71551O A01(JSONObject jSONObject) {
        return new C71551O(A00(jSONObject, A02(37, 12, 27), A0A), A00(jSONObject, A02(57, 10, InterfaceC13347c3.d.b.f99519j), A0B), A00(jSONObject, A02(TsExtractor.TS_STREAM_TYPE_E_AC3, 14, 121), -16777216), A00(jSONObject, A02(49, 8, IronSourceConstants.FIRST_INSTANCE_RESULT), A0C), A00(jSONObject, A02(67, 9, 116), A0D), A00(jSONObject, A02(76, 20, InterfaceC13347c3.d.b.f99513d), -1), A00(jSONObject, A02(96, 14, 106), -1), A00(jSONObject, A02(InterfaceC13347c3.d.b.f99517h, 25, 73), A0F), A00(jSONObject, A02(149, 11, 101), -16777216));
    }

    public final int A04(boolean z2) {
        if (z2) {
            return -1;
        }
        return this.A00;
    }

    public final int A05(boolean z2) {
        if (z2) {
            return -1;
        }
        return this.A01;
    }

    public final int A06(boolean z2) {
        if (z2) {
            return -1;
        }
        return this.A02;
    }

    public final int A07(boolean z2) {
        return z2 ? A0E : this.A03;
    }

    public final int A08(boolean z2) {
        return z2 ? this.A05 : this.A04;
    }

    public final int A09(boolean z2) {
        return z2 ? this.A07 : this.A06;
    }

    public final int A0A(boolean z2) {
        if (z2) {
            return -1;
        }
        return this.A08;
    }
}
