package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.Serializable;
import java.util.Arrays;
import java.util.UUID;
import okio.Utf8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1b */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C71681b implements Serializable {
    public static byte[] A0I = null;
    public static final EnumC71691c A0J;
    public static final EnumC8518OC A0K;
    public static final long serialVersionUID = -5352540123250859603L;
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final int A07;
    public final EnumC71691c A08;
    public final EnumC8518OC A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0I, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0I = new byte[]{95, 99, 110, 118, 47, 92, 123, 96, 125, 106, 47, 120, 102, 99, 99, 47, 110, 122, 123, 96, 98, 110, 123, 102, 108, 110, 99, 99, 118, 47, 96, Ascii.DEL, 106, 97, 47, 102, 97, 47, 84, 124, 106, 108, 124, 82, 124, 34, Ascii.f52488RS, 19, Ascii.f52493VT, 19, Ascii.DLE, Ascii.f52488RS, Ascii.ETB, 82, 19, Ascii.SYN, 89, 110, 124, 106, 121, 111, 110, 111, 43, 91, 103, 106, 114, 49, 62, 59, 55, 60, 38, Ascii.f52480CR, 38, 61, 57, 55, 60, Ascii.f52483FS, Ascii.f52493VT, 90, 91, 82, 95, 71, 97, 93, 82, 87, 93, 85, 97, 74, 91, 70, 74, 124, 119, 120, 123, 117, 124, 70, 124, 119, 125, 70, 122, 120, 107, 125, Ascii.DC4, Ascii.f52492US, Ascii.DLE, 19, Ascii.f52484GS, Ascii.DC4, 46, Ascii.CAN, Ascii.f52492US, 5, 3, Ascii.f52488RS, 46, Ascii.DC2, Ascii.DLE, 3, Ascii.NAK, 56, 58, 49, 58, 45, 54, 60, 0, 43, 58, 39, 43, 4, 3, Ascii.f52488RS, Ascii.f52481EM, Ascii.f52482FF, 3, Ascii.f52490SO, 8, 50, 4, 9, Ascii.ETB, Ascii.DLE, 10, Ascii.f52482FF, 17, 33, Ascii.f52484GS, Ascii.f52492US, Ascii.f52482FF, Ascii.SUB, 33, Ascii.ETB, Ascii.f52484GS, 17, Ascii.DLE, 33, Ascii.f52493VT, Ascii.f52482FF, Ascii.DC2, 66, 88, 116, 91, 71, 74, 82, 74, 73, 71, 78, 116, 89, 78, 70, 68, 95, 78, 116, 77, 68, 89, 70, 74, 95, 109, 112, 107, 103, 108, 118, 99, 118, 107, 109, 108, 99, Ascii.DEL, 114, 106, 61, 116, 124, 124, 116, Ascii.DEL, 118, 61, 112, 124, 126, Ascii.f52490SO, Ascii.DC2, Ascii.f52492US, 7, Ascii.f52492US, Ascii.f52483FS, Ascii.DC2, Ascii.ESC, 33, Ascii.SUB, Ascii.f52492US, 10, Ascii.f52492US, 93, 65, 76, 84, 76, 79, 65, 72, 114, 72, 67, 73, 114, 78, 76, 95, 73, 114, 73, 72, 94, 78, 105, 117, 120, 96, 120, 123, 117, 124, 70, 112, 119, 109, 107, 118, 70, 122, 120, 107, 125, 70, 125, 124, 106, 122, 92, 64, 77, 85, 77, 78, 64, 73, 115, 94, 73, 72, 73, 95, 69, 75, 66, 115, 73, 66, 77, 78, 64, 73, 72, 83, 81, 70, 64, 66, 64, 75, 74, 77, 68, 124, 78, 70, 87, 75, 76, 71, 123, 108, 126, 104, 123, 109, 108, 109, 86, 121, 101, 104, 112, 86, 125, 108, 113, 125, Ascii.DC4, Ascii.f52482FF, Ascii.f52490SO, Ascii.ETB, Ascii.ETB, 6, 5, Ascii.f52493VT, 2, 56, Ascii.DC4, 2, 4, 8, 9, 3, Ascii.DC4, 54, 45, 48, 40, 42, 51, 51, 34, 33, 47, 38, Ascii.f52483FS, 48, 38, 32, 44, 45, 39, 48, 47, 40, 51, 49, 46, 35, 34, 40, Ascii.CAN, 43, 34, 38, 35, 46, 41, 32, Ascii.CAN, 55, 43, 38, 62, 38, 37, 43, 34, Ascii.CAN, 34, 41, 38, 37, 43, 34, 35, 32, Utf8.REPLACEMENT_BYTE, 50, 51, 57, 9, 58, 51, 55, 50, Utf8.REPLACEMENT_BYTE, 56, 49, 9, 38, 58, 55, 47, 55, 52, 58, 51, 9, 35, 56, 37, 61, Utf8.REPLACEMENT_BYTE, 38, 38, 55, 52, 58, 51, 9, 34, Utf8.REPLACEMENT_BYTE, 59, 51, 84, 70, 65, 124, 85, 74, 70, 84, 124, 87, 74, 78, 70, 76, 86, 87, 124, 74, 77, 124, 78, 74, 79, 79, 74, 80, 70, 64, 76, 77, 71, 80};
    }

    static {
        A06();
        A0K = EnumC8518OC.A04;
        A0J = EnumC71691c.A03;
    }

    public C71681b(String str, String str2, int i3, String str3, String str4, EnumC8518OC enumC8518OC, int i4, boolean z2, boolean z3, EnumC71691c enumC71691c, boolean z4, String str5, boolean z5, boolean z6, int i5, String str6, String str7) {
        if (z4) {
            this.A0D = UUID.randomUUID().toString();
            this.A0C = AbstractC8325L5.A00(str).buildUpon().appendQueryParameter(A03(143, 11, 90), this.A0D).appendQueryParameter(A03(69, 12, 101), str5).build().toString();
        } else {
            this.A0C = str;
            this.A0D = null;
        }
        this.A0B = str2;
        this.A06 = i3;
        this.A0E = str3;
        this.A0A = str4;
        this.A09 = enumC8518OC;
        this.A07 = i4;
        this.A0G = z2;
        this.A0F = z3;
        this.A08 = enumC71691c;
        this.A0H = z4;
        this.A05 = z5;
        this.A04 = z6;
        this.A00 = i5;
        this.A03 = str6;
        this.A02 = str7;
    }

    public static int A00(JSONObject jSONObject) {
        String strA03 = A03(343, 17, 80);
        if (jSONObject.has(strA03)) {
            return jSONObject.optInt(strA03);
        }
        return jSONObject.optInt(A03(360, 19, 116), 0);
    }

    public static C71681b A01(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(224, 13, 73));
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        EnumC71691c enumC71691cA00 = EnumC71691c.A00(jSONObjectOptJSONObject.optString(A03(308, 17, 20), A0J.name()));
        String precachingMethodStr = A03(382, 30, InterfaceC13347c3.d.b.f99519j);
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean(precachingMethodStr, false);
        String precachingMethodStr2 = A03(379, 3, InterfaceC13347c3.d.b.f99516g);
        String strOptString = jSONObjectOptJSONObject.optString(precachingMethodStr2);
        String precachingMethodStr3 = A03(154, 19, 73);
        String strOptString2 = jSONObjectOptJSONObject.optString(precachingMethodStr3);
        int iA00 = A00(jSONObject);
        String strA05 = A05(jSONObjectOptJSONObject);
        String strA04 = A04(jSONObjectOptJSONObject);
        EnumC8518OC enumC8518OCA02 = A02(jSONObjectOptJSONObject);
        int iOptInt = jSONObjectOptJSONObject.optInt(A03(451, 32, 20), 5000);
        boolean z2 = !zOptBoolean && jSONObjectOptJSONObject.optBoolean(A03(IronSourceConstants.FIRST_INSTANCE_RESULT, 17, 70), true);
        String precachingMethodStr4 = A03(99, 15, 46);
        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean(precachingMethodStr4);
        String precachingMethodStr5 = A03(173, 25, 28);
        boolean zOptBoolean3 = jSONObjectOptJSONObject.optBoolean(precachingMethodStr5);
        String precachingMethodStr6 = A03(81, 2, 72);
        String strOptString3 = jSONObject.optString(precachingMethodStr6);
        String precachingMethodStr7 = A03(283, 25, 27);
        boolean zOptBoolean4 = jSONObjectOptJSONObject.optBoolean(precachingMethodStr7, false);
        String precachingMethodStr8 = A03(TTAdConstant.IMAGE_URL_CODE, 39, 97);
        return new C71681b(strOptString, strOptString2, iA00, strA05, strA04, enumC8518OCA02, iOptInt, z2, zOptBoolean2, enumC71691cA00, zOptBoolean3, strOptString3, zOptBoolean, zOptBoolean4, jSONObjectOptJSONObject.optInt(precachingMethodStr8, 5), jSONObject.optString(A03(259, 24, 46), A03(45, 11, 69)), jSONObject.optString(A03(237, 22, 26), A03(209, 15, 36)));
    }

    public static EnumC8518OC A02(JSONObject jSONObject) {
        int orientation = jSONObject.optInt(A03(198, 11, 53), A0K.A04());
        return EnumC8518OC.A00(orientation);
    }

    public static String A04(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(131, 12, 104));
        String strA03 = A03(0, 45, 56);
        return jSONObjectOptJSONObject == null ? strA03 : jSONObjectOptJSONObject.optString(A03(83, 16, 9), strA03);
    }

    public static String A05(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A03(131, 12, 104));
        String strA03 = A03(56, 13, 60);
        return jSONObjectOptJSONObject == null ? strA03 : jSONObjectOptJSONObject.optString(A03(325, 18, 62), strA03);
    }

    public final int A07() {
        return this.A06;
    }

    public final int A08() {
        return this.A00;
    }

    public final int A09() {
        return this.A07;
    }

    public final EnumC71691c A0A() {
        return this.A08;
    }

    public final EnumC8518OC A0B() {
        return this.A09;
    }

    public final String A0C() {
        return this.A01;
    }

    public final String A0D() {
        return this.A0A;
    }

    public final String A0E() {
        return this.A0B;
    }

    public final String A0F() {
        return this.A0C;
    }

    public final String A0G() {
        return this.A02;
    }

    public final String A0H() {
        return this.A03;
    }

    public final String A0I() {
        return this.A0D;
    }

    public final String A0J() {
        return this.A0E;
    }

    public final void A0K(String str) {
        this.A01 = str;
    }

    public final boolean A0L() {
        return this.A0G;
    }

    public final boolean A0M() {
        return this.A04;
    }

    public final boolean A0N() {
        return this.A0H;
    }

    public final boolean A0O() {
        return this.A05;
    }
}
