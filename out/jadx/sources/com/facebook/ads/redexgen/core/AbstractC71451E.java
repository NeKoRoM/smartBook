package com.facebook.ads.redexgen.core;

import android.os.Build;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.RewardData;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.mediationsdk.logger.IronSourceError;
import io.appmetrica.analytics.BuildConfig;
import java.io.Serializable;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1E */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC71451E implements Serializable {
    public static String A0g = null;
    public static byte[] A0h = null;
    public static final long serialVersionUID = -8352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public RewardData A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public final int A0f;

    static {
        A02();
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0h, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A0h = new byte[]{88, 122, 107, Utf8.REPLACEMENT_BYTE, 102, 112, 106, 109, Utf8.REPLACEMENT_BYTE, 109, 122, 104, 126, 109, 123, 42, Ascii.f52480CR, Ascii.DLE, Ascii.ETB, 2, Ascii.f52489SI, Ascii.f52489SI, 67, 2, 19, 19, 67, 2, Ascii.f52480CR, 7, 67, Ascii.DLE, 8, 10, 19, 67, Ascii.ETB, Ascii.f52493VT, 6, 67, 2, 7, 77, 102, 65, 92, 91, 78, 67, 67, Ascii.f52489SI, 91, 71, 74, Ascii.f52489SI, 78, 95, 95, Ascii.f52482FF, 49, 99, 52, 34, 55, 32, 43, 99, 55, 43, 38, 99, 37, 54, 47, 47, 99, 34, 39, Ascii.f52492US, 39, 37, 60, 108, 56, 36, 41, 108, 45, 40, 108, 46, 53, 108, 40, 35, 59, 34, 32, 35, 45, 40, 37, 34, 43, 108, 56, 36, 41, 108, 45, 60, 60, 108, 45, 34, 40, 108, 37, 34, Utf8.REPLACEMENT_BYTE, 56, 45, 34, 56, 32, 53, 108, 43, 41, 56, 108, 53, 35, 57, 62, 108, 62, 41, 59, 45, 62, 40, 109, Ascii.DEL, 73, 83, 84, 6, 84, 67, 81, 71, 84, 66, 6, 79, 85, 6, 84, 67, 71, 66, 95, 6, 82, 73, 6, 68, 67, 6, 83, 85, 67, 66, 7, 40, 42, 40, Ascii.DC4, 45, 34, 39, Utf8.REPLACEMENT_BYTE, 46, 57, Ascii.DC4, 40, 39, 34, 40, 32, 56, Ascii.DC4, 36, 37, Ascii.DC4, 40, Utf8.REPLACEMENT_BYTE, 42, Ascii.DC4, 46, 37, 42, 41, 39, 46, 47, 96, 98, 110, 115, 98, 106, 100, 109, 106, 103, 62, 116, 102, 97, 92, 98, 118, 119, 108, 92, 113, 102, 103, 106, 113, 102, 96, 119, 35, 98, 96, 119, 106, 108, 109, 62, 98, 109, 103, 113, 108, 106, 103, 45, 106, 109, 119, 102, 109, 119, 45, 98, 96, 119, 106, 108, 109, 45, 85, 74, 70, 84, 35, 115, 98, 96, 104, 98, 100, 102, 62, 96, 108, 110, 45, 98, 109, 103, 113, 108, 106, 103, 45, 117, 102, 109, 103, 106, 109, 100, 35, 106, 109, 119, 102, 109, 119, 57, 44, 44, 115, 111, 98, 122, 45, 100, 108, 108, 100, 111, 102, 45, 96, 108, 110, 44, 112, 119, 108, 113, 102, 107, 105, 122, 103, 125, 123, 109, 100, 79, 68, 77, 69, 66, 115, 92, 77, 94, 77, 65, 95, 7, 8, Ascii.f52480CR, 7, Ascii.f52489SI, 59, 0, 1, 8, 5, Ascii.f52484GS, 59, 8, Ascii.f52493VT, 3, 3, Ascii.f52480CR, 10, 3, 59, 9, Ascii.ETB, 1, Ascii.f52490SO, Ascii.f52493VT, 1, 9, 61, Ascii.f52493VT, 3, 0, 61, 4, Ascii.f52493VT, Ascii.f52490SO, Ascii.SYN, 7, Ascii.DLE, Ascii.f52493VT, Ascii.f52482FF, 5, 61, 7, Ascii.f52482FF, 3, 0, Ascii.f52490SO, 7, 6, 42, 38, 36, 103, 47, 40, 42, 44, 43, 38, 38, 34, 103, 40, 45, 58, 103, 32, 39, 61, 44, 59, 58, 61, 32, 61, 32, 40, 37, 103, 42, 37, 32, 42, 34, 44, 45, 110, Ascii.DEL, 104, 108, 121, 100, 123, 104, 82, 108, 126, 82, 110, 121, 108, 82, 104, 99, 108, 111, 97, 104, 105, 51, 34, 53, 49, 36, 57, 38, 53, Ascii.f52489SI, 49, 35, Ascii.f52489SI, 51, 36, 49, Ascii.f52489SI, 53, 62, 49, 50, 60, 53, 52, Ascii.f52489SI, 62, 49, 36, 57, 38, 53, Ascii.f52489SI, 50, 49, 62, 62, 53, 34, 43, 60, 41, Ascii.ETB, 43, 36, 33, 43, 35, Ascii.ETB, 44, 45, 36, 41, 49, Ascii.ETB, 36, 39, 47, 47, 33, 38, 47, Ascii.ETB, 37, 59, 117, 98, 125, 78, 121, 120, 117, 116, 78, Ascii.DEL, 112, 103, 120, 118, 112, 101, 120, 126, Ascii.DEL, 78, 116, Ascii.DEL, 112, 115, 125, 116, 117, Ascii.DC2, 5, Ascii.SUB, 41, Ascii.f52488RS, 5, 41, 19, Ascii.CAN, Ascii.ETB, Ascii.DC4, Ascii.SUB, 19, Ascii.DC2, 110, 121, 102, 85, 98, 115, 104, 120, 99, 110, 85, 111, 100, 107, 104, 102, 111, 110, 95, 66, 85, 90, 86, 82, 88, 100, 72, 95, 80, 100, 87, 90, 66, 94, 73, 100, 83, 79, 86, 87, 100, 78, 73, 87, 108, 103, 106, 123, 112, 121, 125, 108, 109, 86, 106, 121, 100, 108, 100, 100, 108, 103, 110, 84, 123, 103, 106, 114, 84, 99, 100, 120, Ascii.DEL, 84, 120, Ascii.DEL, 121, 98, 101, 108, 108, 107, 118, 113, 100, 105, 105, 90, 100, 107, 97, 90, 98, 96, 113, 90, 119, 96, 114, 100, 119, 97, 90, 97, 96, 118, 102, 119, 108, 117, 113, 108, 106, 107, 10, Ascii.f52480CR, Ascii.DLE, Ascii.ETB, 2, Ascii.f52489SI, Ascii.f52489SI, 60, 2, Ascii.f52480CR, 7, 60, 4, 6, Ascii.ETB, 60, 17, 6, Ascii.DC4, 2, 17, 7, 60, 6, Ascii.f52480CR, 2, 1, Ascii.f52489SI, 6, 7, 5, 2, Ascii.CAN, 9, Ascii.f52488RS, Ascii.f52489SI, 9, Ascii.f52483FS, Ascii.CAN, 51, Ascii.ESC, 9, Ascii.f52490SO, 51, 5, 2, Ascii.f52492US, Ascii.CAN, Ascii.f52480CR, 0, 0, 51, Ascii.f52490SO, Ascii.f52481EM, Ascii.CAN, Ascii.CAN, 3, 2, Ascii.DC2, Ascii.NAK, Ascii.f52489SI, Ascii.f52488RS, 9, 8, Ascii.f52489SI, Ascii.DC2, Ascii.f52489SI, Ascii.DC2, Ascii.SUB, Ascii.ETB, 98, 123, 87, Ascii.DEL, 109, 106, 87, 97, 102, 123, 124, 105, 100, 100, 87, 106, 125, 124, 124, 103, 102, 58, 53, 32, 61, 34, 49, 17, Ascii.f52480CR, 0, Ascii.CAN, 79, 6, Ascii.f52490SO, Ascii.f52490SO, 6, Ascii.f52480CR, 4, 79, 2, Ascii.f52490SO, Ascii.f52482FF, 33, 35, 52, Ascii.f52490SO, 35, 52, 38, 48, 35, 53, Ascii.f52490SO, 50, 37, 48, Ascii.f52490SO, 51, 36, 37, 37, 62, Utf8.REPLACEMENT_BYTE, Ascii.f52490SO, 37, 52, 41, 37, 47, 45, 58, 0, 45, 58, 40, 62, 45, 59, 0, 59, 58, 44, 60, 45, 54, 47, 43, 54, 48, 49, 95, 93, 74, 112, 93, 74, 88, 78, 93, 75, 112, 74, 65, 78, 77, 67, 74, 75, 33, 35, 52, Ascii.f52490SO, 35, 52, 38, 48, 35, 53, Ascii.f52490SO, 37, 56, 37, 61, 52, 124, 126, 105, 83, 126, 105, 123, 109, 126, 104, 83, 123, 109, 120, 111, 100, 83, 109, 104, 83, 110, 121, 120, 120, 99, 98, 83, 120, 105, 116, 120, 41, 62, 43, 55, 58, 34, 4, 44, 51, 62, 53, 4, 40, 48, 50, 43, 4, 47, 50, 54, 62, 4, 62, 35, 56, 62, 62, Utf8.REPLACEMENT_BYTE, 40, 4, 45, 50, Utf8.REPLACEMENT_BYTE, 62, 52, 4, Utf8.REPLACEMENT_BYTE, 46, 41, 58, 47, 50, 52, 53, 4, 62, 53, 58, 57, 55, 62, Utf8.REPLACEMENT_BYTE, 105, 126, 106, 110, 126, 104, 111, 68, 114, Ascii.DEL, 68, 83, 65, 87, 68, 82, 105, 81, 68, 87, 88, 66, 83, 82, 105, 66, 83, 78, 66, 60, 43, 57, 47, 60, 42, 43, 42, 17, 56, 39, 42, 43, 33, Ascii.CAN, Ascii.f52492US, Ascii.f52481EM, 2, 5, 
        Ascii.f52482FF, 52, Ascii.f52492US, 4, 52, 8, 3, Ascii.f52490SO, 8, 0, 52, Ascii.f52482FF, 4, 4, Ascii.f52482FF, 7, Ascii.f52490SO, 52, Ascii.ESC, 7, 10, Ascii.DC2, 52, 10, Ascii.f52488RS, Ascii.f52492US, 4, 52, Ascii.f52481EM, Ascii.f52490SO, Ascii.f52489SI, 2, Ascii.f52481EM, Ascii.f52490SO, 8, Ascii.f52492US, 101, 122, 118, 100, 114, 113, 122, Ascii.DEL, 122, 103, 106, 76, 112, 123, 118, 112, 120, 76, 122, 125, 122, 103, 122, 114, Ascii.DEL, 76, 119, 118, Ascii.DEL, 114, 106, 80, 79, 67, 81, 71, 68, 79, 74, 79, 82, 95, 121, 69, 78, 67, 69, 77, 121, 79, 72, 82, 67, 84, 80, 71, 74, 113, 103, 114, 101, 110, 89, 103, 104, 98, 89, 111, 104, 117, 114, 103, 106, 106, 89, 101, 114, 103, 89, 100, 115, 114, 114, 105, 104, 89, 99, 104, 103, 100, 106, 99, 98, 83, 69, 80, 71, 76, 123, 69, 74, 64, 123, 77, 74, 87, 80, 69, 72, 72, 123, 65, 74, 69, 70, 72, 65, 64, Ascii.ESC, Ascii.f52480CR, Ascii.CAN, Ascii.f52489SI, 4, 51, Ascii.f52480CR, 2, 8, 51, 5, 2, Ascii.f52492US, Ascii.CAN, Ascii.f52480CR, 0, 0, 51, 10, Ascii.f52488RS, 3, 1, 51, Ascii.f52492US, Ascii.CAN, Ascii.f52480CR, Ascii.f52488RS, Ascii.CAN, 51, 8, 9, 0, Ascii.f52480CR, Ascii.NAK, 118, 96, 117, 98, 105, 94, 96, 111, 101, 94, 104, 111, 114, 117, 96, 109, 109, 94, 110, 111, 94, 104, 111, 114, 117, 96, 111, 117, 94, 102, 96, 108, 100, 114, 94, 100, 111, 96, 99, 109, 100, 101};
    }

    public abstract int A0R();

    public abstract int A0S();

    public AbstractC71451E() {
        String strA01 = A01(0, 0, 51);
        this.A0E = strA01;
        this.A01 = 200;
        this.A0C = strA01;
        this.A0I = strA01;
        this.A0H = strA01;
        this.A0G = strA01;
        this.A0J = strA01;
        this.A0F = strA01;
        this.A0Z = false;
        this.A0N = false;
        this.A0D = strA01;
        this.A0B = A01(772, 15, 73);
        this.A0M = strA01;
    }

    public static AbstractC71451E A00(JSONObject jSONObject, C9237Zs c9237Zs) {
        boolean zHas = jSONObject.has(A01(336, 12, 4));
        boolean z2 = false;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A01(328, 8, 32));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            z2 = true;
        }
        AbstractC71451E abstractC71451EA02 = null;
        if (zHas) {
            try {
                abstractC71451EA02 = C9377cB.A02(jSONObject, c9237Zs);
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        if (abstractC71451EA02 == null) {
            zHas = false;
            abstractC71451EA02 = C8003Fk.A02(jSONObject, c9237Zs);
        }
        abstractC71451EA02.A0x(zHas);
        abstractC71451EA02.A0L(z2);
        return abstractC71451EA02;
    }

    private void A03(int i3) {
        this.A02 = i3;
    }

    private final void A04(long j3) {
        this.A03 = j3;
    }

    private final void A05(long j3) {
        this.A04 = j3;
    }

    private void A06(String str) {
        this.A07 = str;
    }

    private void A07(String str) {
        this.A08 = str;
    }

    private void A08(String str) {
        this.A0K = str;
    }

    private final void A09(String str) {
        this.A0C = str;
    }

    private final void A0A(String str) {
        this.A0F = str;
    }

    private final void A0B(String str) {
        this.A0G = str;
    }

    private final void A0C(String str) {
        this.A0H = str;
    }

    private final void A0D(String str) {
        this.A0I = str;
    }

    private final void A0E(String str) {
        this.A0J = str;
    }

    private void A0F(JSONObject jSONObject) {
        this.A0E = jSONObject.toString();
    }

    private final void A0G(boolean z2) {
        this.A0R = z2;
    }

    private final void A0H(boolean z2) {
        this.A0U = z2;
    }

    private final void A0I(boolean z2) {
        this.A0V = z2;
    }

    private final void A0J(boolean z2) {
        this.A0W = z2;
    }

    private final void A0K(boolean z2) {
        this.A0X = z2;
    }

    private final void A0L(boolean z2) {
        this.A0S = z2;
    }

    private final void A0M(boolean z2) {
        this.A0d = z2;
    }

    private final void A0N(boolean z2) {
        this.A0e = z2;
    }

    public final int A0O() {
        return this.A02;
    }

    public final int A0P() {
        return this.A0f;
    }

    public final int A0Q() {
        return this.A00;
    }

    public final long A0T() {
        return this.A03;
    }

    public final long A0U() {
        return this.A04;
    }

    public final long A0V() {
        return this.A05;
    }

    public final RewardData A0W() {
        return this.A06;
    }

    public final String A0X() {
        return A0g;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    public final String A0Y() {
        byte b3;
        String str = this.A0A;
        switch (str.hashCode()) {
            case -1364000502:
                if (!str.equals(A01(981, 14, 102))) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1052618729:
                if (!str.equals(A01(766, 6, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES))) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 604727084:
                if (!str.equals(A01(733, 12, 83))) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return A01(397, 37, 97);
            case 1:
                return EnumC8687Qv.A04.A03();
            case 2:
                return EnumC8686Qu.A03.A03();
            default:
                return A01(0, 0, 51);
        }
    }

    public final String A0Z() {
        return this.A07;
    }

    public final String A0a() {
        return this.A08;
    }

    public final String A0b() {
        return this.A09;
    }

    public final String A0c() {
        return this.A0A;
    }

    public final String A0d() {
        return this.A0B;
    }

    public final String A0e() {
        return this.A0C;
    }

    public final String A0f() {
        return this.A0D;
    }

    public final String A0g() {
        return this.A0F;
    }

    public final String A0h() {
        return this.A0G;
    }

    public final String A0i() {
        return this.A0H;
    }

    public final String A0j() {
        return this.A0I;
    }

    public final String A0k() {
        return this.A0J;
    }

    public final String A0l() {
        return this.A0K;
    }

    public final String A0m() {
        return this.A0L;
    }

    public final String A0n() {
        return this.A0M;
    }

    public final JSONObject A0o() {
        try {
            return new JSONObject(this.A0E);
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public final void A0p(int i3) {
        this.A01 = i3;
    }

    public final void A0q(long j3) {
        this.A05 = j3;
    }

    public final void A0r(RewardData rewardData) {
        this.A06 = rewardData;
    }

    public final void A0s(String str) {
        A0g = str;
    }

    public final void A0t(String str) {
        this.A09 = str;
    }

    public final void A0u(String str) {
        this.A0A = str;
    }

    public final void A0v(String str) {
        this.A0L = str;
    }

    public final void A0w(JSONObject jSONObject) {
        String strA01 = A01(952, 10, 51);
        String strA02 = A01(0, 0, 51);
        A08(jSONObject.optString(strA01, strA02));
        A07(jSONObject.optString(A01(IronSourceError.ERROR_BN_LOAD_EXCEPTION, 13, 33)));
        A0F(jSONObject);
        A03(jSONObject.optInt(A01(IronSourceError.ERROR_IS_SHOW_CALLED_DURING_SHOW, 31, 59), 0));
        A0p(jSONObject.optInt(A01(1067, 26, 14), 1000));
        A06(jSONObject.optString(A01(579, 26, 19), strA02));
        A0I(jSONObject.optBoolean(A01(434, 23, 37), false));
        A0J(jSONObject.optBoolean(A01(457, 37, 120), false));
        A0G(jSONObject.optBoolean(A01(175, 32, 99), false));
        A0H(jSONObject.optBoolean(A01(370, 27, 74), false));
        A0N(jSONObject.optBoolean(A01(900, 52, BuildConfig.API_LEVEL), false));
        A0K(jSONObject.optBoolean(A01(675, 30, 75), false));
        A09(jSONObject.optString(A01(641, 34, 45), A01(78, 65, 100)));
        A0M(jSONObject.optBoolean(A01(835, 18, 7), false));
        A0D(jSONObject.optString(A01(853, 16, 121), A01(0, 15, 55)));
        A0B(jSONObject.optString(A01(787, 26, 121), A01(43, 15, 7)));
        A0E(jSONObject.optString(A01(869, 31, 36), A01(58, 20, 107)));
        A0C(jSONObject.optString(A01(813, 22, 119), A01(15, 28, 75)));
        A0A(jSONObject.optString(A01(962, 19, 30), A01(143, 32, 14)));
        this.A0P = jSONObject.optBoolean(A01(547, 14, 94));
        this.A0Q = jSONObject.optBoolean(A01(561, 18, 34));
        this.A0O = jSONObject.optBoolean(A01(IronSourceError.ERROR_NO_INTERNET_CONNECTION, 27, 57), true);
        this.A0b = jSONObject.optBoolean(A01(1129, 25, 12), false);
        this.A00 = jSONObject.optInt(A01(1154, 34, 68), -1);
        this.A0c = jSONObject.optBoolean(A01(1188, 42, 41), false);
        this.A0a = jSONObject.optBoolean(A01(1093, 36, 46), false);
        this.A0Y = jSONObject.optBoolean(A01(IronSourceError.ERROR_NT_LOAD_EXCEPTION, 28, 68), false);
        this.A0D = jSONObject.optString(A01(745, 21, 32), strA02);
        A05(jSONObject.optLong(A01(348, 22, 76), -1L));
        A04(jSONObject.optLong(A01(494, 26, 96), -1L));
        if (TextUtils.isEmpty(this.A0D)) {
            this.A0D = C8545Od.A00();
        }
        this.A0M = jSONObject.optString(A01(995, 41, 67), A01(207, 121, 43));
        this.A0B = jSONObject.optString(A01(618, 23, 35), A01(772, 15, 73));
    }

    public final void A0x(boolean z2) {
        this.A0T = z2;
    }

    public final void A0y(boolean z2) {
        this.A0Z = z2;
    }

    public final void A0z(boolean z2) {
        this.A0N = z2;
    }

    public final boolean A10() {
        return this.A0P;
    }

    public final boolean A11() {
        return this.A0Q;
    }

    public final boolean A12() {
        return this.A0O;
    }

    public final boolean A13() {
        return this.A0R;
    }

    public final boolean A14() {
        return this.A0S;
    }

    public final boolean A15() {
        return this.A0T;
    }

    public final boolean A16() {
        return this.A0U;
    }

    public final boolean A17() {
        return this.A0V;
    }

    public final boolean A18() {
        return this.A0W;
    }

    public final boolean A19() {
        return Build.VERSION.SDK_INT >= 21 && !TextUtils.isEmpty(A0Z());
    }

    public final boolean A1A() {
        return this.A0X;
    }

    public final boolean A1B() {
        return this.A0Y;
    }

    public final boolean A1C() {
        return this.A0d;
    }

    public final boolean A1D() {
        return this.A0Z;
    }

    public final boolean A1E() {
        return this.A0e;
    }

    public final boolean A1F() {
        return this.A0N;
    }

    public final boolean A1G() {
        return this.A0a;
    }

    public final boolean A1H() {
        return this.A0b;
    }

    public final boolean A1I() {
        return this.A0c;
    }
}
