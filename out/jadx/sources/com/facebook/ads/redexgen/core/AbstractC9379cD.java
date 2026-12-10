package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.adapters.datamodels.AdInfo;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cD */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC9379cD extends AbstractC71451E implements Serializable {
    public static JSONObject A0F = null;
    public static byte[] A0G = null;
    public static String[] A0H = {"MTFiGS2hyLPfirnVlCyKu8FL5ydCU71a", "6CtUdYtPnHS0iwt", "3FBcQYGRSJhXKbj7ODsddhFyR1abGnGF", "UQ7LtGE24TX4QkAlsGDlXXS4Vcev", "JcPJu", "s3C", "M3uL5ar3Pz1QrNsTamNzt8iOeyqnSnZC", "bpoJK"};
    public static final LinkedHashMap<String, String> A0I;
    public static final long serialVersionUID = -5352540727250859603L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public C71421B A05;
    public C71601T A06;
    public C71631W A07;
    public C71661Z A08;
    public C71721f A09;
    public String A0A;
    public final List<C71461F> A0D;
    public boolean A0B = false;
    public boolean A0C = false;
    public final Map<String, String> A0E = new HashMap();

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0G, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ InterfaceC13347c3.d.b.f99519j);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A09() {
        A0G = new byte[]{81, 84, 111, 83, 88, 95, 89, 83, 85, 67, 111, 92, 89, 94, 91, 111, 69, 66, 92, 122, 117, 68, 119, 116, 124, 116, 68, 111, 98, 107, 126, Ascii.f52484GS, 9, 8, 19, Ascii.f52492US, Ascii.DLE, Ascii.NAK, Ascii.f52492US, Ascii.ETB, 35, Ascii.f52492US, 19, 9, Ascii.DC2, 8, Ascii.CAN, 19, Ascii.f52493VT, Ascii.DC2, 35, 8, Ascii.NAK, 17, Ascii.f52481EM, 53, 33, 32, 59, 55, 56, 61, 55, Utf8.REPLACEMENT_BYTE, Ascii.f52493VT, 55, 32, 53, Ascii.f52493VT, 32, 61, 57, 49, 76, 88, 89, 66, 78, 65, 68, 78, 70, 114, 75, 65, 76, 91, 66, 95, 85, 87, 85, 94, 83, 105, 87, 69, 69, 83, 66, 69, 45, 47, 60, 33, 59, 61, 43, 34, 59, 48, 57, 49, 54, 7, 57, 60, 43, 7, 62, 42, 61, 41, 45, 61, 54, 59, 33, Ascii.f52489SI, 3, 1, 66, 10, Ascii.f52480CR, Ascii.f52489SI, 9, Ascii.f52490SO, 3, 3, 7, 66, Ascii.f52480CR, 8, Ascii.f52492US, 66, 5, 2, Ascii.CAN, 9, Ascii.f52488RS, Ascii.f52492US, Ascii.CAN, 5, Ascii.CAN, 5, Ascii.f52480CR, 0, 66, 10, 5, 2, 5, Ascii.f52492US, 4, 51, Ascii.f52480CR, Ascii.f52489SI, Ascii.CAN, 5, Ascii.SUB, 5, Ascii.CAN, Ascii.NAK, 6, 17, 91, 76, 83, 96, 94, 79, 79, 96, 93, 80, 74, 81, 91, 96, 74, 77, 83, 76, 36, 32, 118, 35, Ascii.f52484GS, 37, 50, Ascii.f52484GS, 45, 52, 39, 48, 46, 35, 59, Ascii.f52484GS, 49, 39, 33, 55, 48, 39, Ascii.f52484GS, 54, 45, 41, 39, 44, 101, 111, 99, 98, 84, 83, 78, 73, 92, 81, 81, 98, 79, 88, 91, 88, 79, 79, 88, 79, 120, Ascii.DEL, 101, 116, 99, 98, 101, 120, 101, 120, 112, 125, 67, 78, 65, 75, 92, 76, 78, 95, 74, 86, 91, 67, 85, 79, 78, 82, 77, 80, 86, 80, 67, 75, 86, Ascii.f52492US, 8, Ascii.SUB, Ascii.f52482FF, Ascii.f52492US, 9, 8, 9, 50, Ascii.ESC, 4, 9, 8, 2, 68, 95, 88, 66, 91, 83, 104, 91, 88, 80, 104, 86, 89, 78, 104, 94, 86, 85, 104, 84, 91, 94, 84, 92, 104, 88, 89, 84, 82, 126, 99, 126, 102, 111, Ascii.f52480CR, 10, Ascii.DC4};
    }

    static {
        A09();
        A0I = new LinkedHashMap<>(10, 0.75f, false);
    }

    public AbstractC9379cD(List<C71461F> list) {
        this.A0D = list;
    }

    public static String A06(String str) {
        return A0I.get(str);
    }

    private HashMap<String, String> A07(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A05(175, 18, 79));
        HashMap<String, String> map = new HashMap<>();
        if (jSONObjectOptJSONObject == null) {
            return map;
        }
        Iterator<String> nameItr = jSONObjectOptJSONObject.keys();
        while (nameItr.hasNext()) {
            try {
                String next = nameItr.next();
                map.put(next, jSONObjectOptJSONObject.getString(next));
            } catch (JSONException unused) {
            }
        }
        return map;
    }

    public static List<C71461F> A08(JSONObject jSONObject, C9237Zs c9237Zs, InterfaceC71581R interfaceC71581R) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(A05(101, 8, 62));
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            return AbstractC71541N.A01(jSONArrayOptJSONArray, jSONObject, c9237Zs, interfaceC71581R);
        }
        List<AdInfo> adInfoList = new ArrayList<>();
        C71461F c71461fA00 = C71461F.A00(jSONObject);
        interfaceC71581R.A3j(c71461fA00, jSONObject);
        adInfoList.add(c71461fA00);
        return adInfoList;
    }

    private void A0A(int i3) {
        this.A00 = i3;
    }

    private final void A0B(int i3) {
        this.A04 = i3;
    }

    private void A0C(C71421B c71421b) {
        this.A05 = c71421b;
    }

    private final void A0D(C71601T c71601t) {
        this.A06 = c71601t;
    }

    private void A0E(C71631W c71631w) {
        this.A07 = c71631w;
    }

    private final void A0F(C71661Z c71661z) {
        this.A08 = c71661z;
    }

    private void A0G(C71721f c71721f) {
        this.A09 = c71721f;
    }

    private void A0H(String str) {
        this.A0A = str;
    }

    public final int A1J() {
        return this.A00;
    }

    public final int A1K() {
        return this.A01;
    }

    public final int A1L() {
        return this.A02;
    }

    public final int A1M() {
        return this.A03;
    }

    public final int A1N() {
        return this.A04;
    }

    public final C71421B A1O() {
        return this.A05;
    }

    public final C71461F A1P() {
        return this.A0D.get(0);
    }

    public final C71601T A1Q() {
        return this.A06;
    }

    public final C71631W A1R() {
        return this.A07;
    }

    public final C71661Z A1S() {
        return this.A08;
    }

    public final C71721f A1T() {
        return this.A09;
    }

    public final String A1U() {
        return this.A0A;
    }

    public final String A1V(String str) {
        return this.A0E.get(str);
    }

    public final List<C71461F> A1W() {
        return Collections.unmodifiableList(this.A0D);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    public final void A1X(InterfaceC8409MR interfaceC8409MR) {
        byte b3;
        String strA0c = A0c();
        switch (strA0c.hashCode()) {
            case -1364000502:
                if (!strA0c.equals(A05(276, 14, 29))) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 604727084:
                if (!strA0c.equals(A05(241, 12, 97))) {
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
                interfaceC8409MR.A4P(A05(128, 45, 28));
                break;
            case 1:
                break;
            default:
                return;
        }
        interfaceC8409MR.A4P(EnumC8687Qv.A08.A03());
    }

    public final void A1Y(JSONObject jSONObject) {
        String strA05;
        A0D(C71601T.A00(jSONObject.optJSONObject(A05(225, 16, 77))));
        A0F = jSONObject.optJSONObject(A05(89, 12, 70));
        C71651Y c71651yA06 = new C71651Y().A06(jSONObject.optString(A05(319, 5, 122)));
        String strA06 = A05(221, 4, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        if (jSONObject.optJSONObject(strA06) != null) {
            strA05 = jSONObject.optJSONObject(strA06).optString(A05(324, 3, 8));
        } else {
            strA05 = A05(0, 0, 15);
        }
        A0F(c71651yA06.A05(strA05).A04(jSONObject.optString(A05(0, 19, 64))).A07(AbstractC71671a.A03(jSONObject)).A08());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A05(262, 6, 74));
        JSONObject layoutObject = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(A05(268, 8, 82)) : null;
        C71551O c71551oA01 = C71551O.A01(layoutObject);
        String[] strArr = A0H;
        if (strArr[1].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0H;
        strArr2[2] = "MaJS3iOjDVpkOvzQIu4XnTvkYtI43ENf";
        strArr2[6] = "dcadpZfpRdAwhtf1LK3imqQWfZ9Fu8JJ";
        A0C(new C71421B(c71551oA01, C71551O.A01(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(A05(253, 9, 95)) : null)));
        A0G(AbstractC71671a.A01(jSONObject));
        A0E(AbstractC71671a.A00(jSONObject));
        A0A(jSONObject.optInt(A05(19, 12, 107), 0));
        A0B(jSONObject.optInt(A05(InterfaceC13347c3.d.b.f99516g, 19, 40), -1));
        this.A0E.putAll(A07(jSONObject));
        this.A03 = jSONObject.optInt(A05(55, 18, 36), 0);
        this.A01 = jSONObject.optInt(A05(73, 16, 93), 1);
        this.A0C = jSONObject.optBoolean(A05(290, 29, 71), false);
        this.A02 = jSONObject.optInt(A05(31, 24, 12), this.A03);
        String strOptString = jSONObject.optString(A05(173, 2, 21));
        A0H(strOptString);
        A0I.put(strOptString, jSONObject.optString(A05(193, 28, 50)));
        A0w(jSONObject);
    }

    public final void A1Z(boolean z2) {
        this.A0B = z2;
    }

    public final boolean A1a() {
        return this.A0B;
    }

    public final boolean A1b() {
        return this.A0C;
    }
}
