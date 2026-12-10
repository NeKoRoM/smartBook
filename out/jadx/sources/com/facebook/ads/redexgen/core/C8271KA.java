package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KA */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8271KA {
    public static C8271KA A00;
    public static byte[] A01;
    public static String[] A02 = {"1xbaBrS", "A5o8L0K", "NCBBTtQ91bL4qNkC9", "VOiFjhrLKrSiOl", "IzdWV2mN1IZOPy8q", "dzpcam", "yMP3JjbsUfzn40YA", "FhpQzKItQmfQ6pj5K9dUgRwf2x"};

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 36);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A01 = new byte[]{118, 115, 72, 101, 114, 103, 120, 101, 99, 126, 121, 112, 72, 116, 120, 121, 113, 126, 112, 77, 72, 77, 92, 88, 73, 94, Ascii.CAN, Ascii.f52484GS, 10, 100, 107, 90, 115, 100, 105, 108, 97, 100, 113, 108, 106, 107, 90, 112, 112, 108, 97, 44, 46, 44, 39, 42, 105, 98, 107, 99, 100, 85, 122, 107, 120, 107, 103, 121, 39, 43, 32, 33, 122, Ascii.DEL, 106, Ascii.DEL, Ascii.DLE, Ascii.NAK, 0, Ascii.NAK, 59, Ascii.SYN, Ascii.f52488RS, 17, Ascii.ETB, 0, 84, Ascii.f52484GS, 7, 84, Ascii.SUB, 1, Ascii.CAN, Ascii.CAN, 108, 105, 124, 105, 87, 101, 103, 108, 109, 100, 87, 124, 113, 120, 109, 120, 121, 122, 117, 114, 117, 104, 117, 115, 114, Ascii.ESC, Ascii.f52482FF, Ascii.f52482FF, 17, Ascii.f52482FF, Ascii.ESC, Ascii.CAN, Ascii.f52483FS, 9, 8, Ascii.f52489SI, Ascii.CAN, 34, Ascii.f52488RS, Ascii.DC2, 19, Ascii.ESC, Ascii.DC4, Ascii.SUB, 75, 65, 76, 94, 69, 114, 78, 66, 67, 75, 68, 74, 89, 81, 71, 71, 85, 83, 81, 50, 46, 35, 33, 39, 47, 39, 44, 54, 49, 71, 80, 95, 107, 87, 85, 87, 92, 81, 125, 123, 104, 106, 98, 108, 123, 122, 116, 121, 112, 101};
    }

    static {
        A05();
        A00 = new C8271KA();
    }

    public static synchronized C8271KA A00() {
        return A00;
    }

    private C8994Vu A01(C9237Zs c9237Zs, JSONObject ad, long j3) throws JSONException {
        JSONArray placements = ad.getJSONArray(A04(153, 10, 102));
        JSONObject jSONObject = placements.getJSONObject(0);
        C75818X c75818xA00 = C75818X.A00(jSONObject.getJSONObject(A04(105, 10, 56)));
        String adReportingConfig = jSONObject.optString(A04(120, 14, 89));
        String strA04 = A04(47, 5, 107);
        String str = null;
        String flashConfig = jSONObject.has(strA04) ? jSONObject.optString(strA04) : null;
        String strA05 = A04(163, 9, 16);
        String strOptString = jSONObject.has(strA05) ? jSONObject.optString(strA05) : null;
        String strOptString2 = jSONObject.optString(A04(0, 19, 51));
        String strA06 = A04(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 12, 9);
        String cache = jSONObject.has(strA06) ? jSONObject.optString(strA06) : null;
        C75808W c75808w = new C75808W(c75818xA00, adReportingConfig, strOptString2, cache, flashConfig, strOptString);
        String strA07 = A04(26, 3, 93);
        if (jSONObject.has(strA07)) {
            JSONArray jSONArray = jSONObject.getJSONArray(strA07);
            int i3 = 0;
            while (i3 < jSONArray.length()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                AbstractC8218JH.A06(c9237Zs, jSONObject2, j3, str);
                String strOptString3 = jSONObject2.optString(A04(19, 7, 8));
                String strOptString4 = jSONObject2.optString(A04(90, 15, 44));
                JSONObject ad2 = jSONObject2.optJSONObject(A04(68, 4, 58));
                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray(A04(172, 8, 45));
                if (ad2 != null) {
                    c75808w.A0F(new C75788U(strOptString3, strOptString4, ad2, jSONArrayOptJSONArray));
                } else {
                    InterfaceC70980S interfaceC70980SA0E = c9237Zs.A0E();
                    int errorCode = AdErrorType.UNKNOWN_ERROR.getErrorCode();
                    String[] strArr = A02;
                    if (strArr[0].length() != strArr[1].length()) {
                        throw new RuntimeException();
                    }
                    A02[7] = "vhqatTRLHh1uNEmkPYajEb8nOj";
                    interfaceC70980SA0E.A5F(errorCode, A04(72, 18, 80));
                }
                i3++;
                str = null;
            }
        }
        String strA08 = A04(52, 12, 46);
        if (jSONObject.has(strA08)) {
            c75808w.A0G(jSONObject.getJSONObject(strA08));
        }
        String anValidationUuid = ad.optString(A04(29, 18, 33));
        return new C8994Vu(c75808w, anValidationUuid);
    }

    private C8993Vt A02(JSONObject jSONObject) {
        return new C8993Vt(jSONObject.optString(A04(146, 7, 16), A04(0, 0, 92)), jSONObject.optInt(A04(64, 4, 96), 0), null);
    }

    private C8993Vt A03(JSONObject jSONObject) {
        String strA04 = A04(163, 9, 16);
        String strA05 = A04(47, 5, 107);
        try {
            JSONObject placement = jSONObject.getJSONArray(A04(153, 10, 102)).getJSONObject(0);
            C75818X placementDefinition = C75818X.A00(placement.getJSONObject(A04(105, 10, 56)));
            String featureConfig = placement.optString(A04(120, 14, 89));
            String cache = placement.has(strA05) ? placement.optString(strA05) : null;
            String sdkManagedCache = placement.has(strA04) ? placement.optString(strA04) : null;
            String adReportingConfig = placement.optString(A04(0, 19, 51));
            return new C8993Vt(jSONObject.optString(A04(146, 7, 16), A04(0, 0, 92)), jSONObject.optInt(A04(64, 4, 96), 0), new C75808W(placementDefinition, featureConfig, adReportingConfig, null, cache, sdkManagedCache));
        } catch (JSONException unused) {
            return A02(jSONObject);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x0028  */
    public final C8273KC A06(C9237Zs c9237Zs, String str, long j3) throws JSONException {
        byte b3;
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(A04(180, 4, 36));
            int iHashCode = strOptString.hashCode();
            String strA04 = A04(BuildConfig.API_LEVEL, 5, 90);
            switch (iHashCode) {
                case 96432:
                    if (!strOptString.equals(A04(26, 3, 93))) {
                        b3 = -1;
                    } else {
                        b3 = 0;
                    }
                    break;
                case 96784904:
                    if (!strOptString.equals(strA04)) {
                        b3 = -1;
                    } else {
                        b3 = 1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            switch (b3) {
                case 0:
                    return A01(c9237Zs, jSONObject, j3);
                case 1:
                    return A03(jSONObject);
                default:
                    JSONObject jsonResponse = jSONObject.optJSONObject(strA04);
                    if (jsonResponse != null) {
                        return A02(jsonResponse);
                    }
                    break;
            }
        }
        return new C8273KC(EnumC8272KB.A04);
    }
}
