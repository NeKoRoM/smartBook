package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cN */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9389cN implements InterfaceC71160k {
    public static byte[] A08;
    public final EnumC71150j A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final Collection<String> A06;
    public final Map<String, String> A07;

    static {
        A02();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C9389cN A00(C7941Ei c7941Ei, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(A01(33, 6, 120));
        String strOptString2 = jSONObject.optString(A01(0, 18, 118));
        String strOptString3 = jSONObject.optString(A01(47, 10, 52));
        String strA02 = AbstractC8351LV.A02(jSONObject, A01(18, 2, 83));
        EnumC71150j enumC71150jA00 = AbstractC71170l.A00(jSONObject);
        Collection<String> collectionA03 = AbstractC71170l.A03(c7941Ei, jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(A01(39, 8, 66));
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.optString(next));
            }
        }
        return new C9389cN(strOptString, strOptString2, enumC71150jA00, collectionA03, map, strOptString3, strA02, AbstractC8351LV.A02(jSONObject, A01(20, 13, 89)));
    }

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 119);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A08 = new byte[]{78, 80, 97, 86, 99, 78, 97, 86, 92, 91, 76, 80, 92, 90, 90, 78, 91, 81, 45, 62, 53, 62, 51, 66, 73, 64, 68, 53, 52, 47, 51, 64, 61, 92, 80, 97, 90, 100, 95, 38, Ascii.f52488RS, 45, Ascii.SUB, Ascii.f52484GS, Ascii.SUB, 45, Ascii.SUB, Ascii.f52484GS, Ascii.DLE, Ascii.f52483FS, 32, Ascii.DLE, Ascii.f52488RS, Ascii.f52492US, 10, Ascii.DC4, Ascii.f52489SI};
    }

    public C9389cN(String str, String str2, EnumC71150j enumC71150j, Collection<String> detectionStrings, Map<String, String> metadata, String str3, String str4, String str5) {
        this.A04 = str;
        this.A01 = str2;
        this.A00 = enumC71150j;
        this.A06 = detectionStrings;
        this.A07 = metadata;
        this.A05 = str3;
        this.A02 = str4;
        this.A03 = str5;
    }

    public final String A03() {
        return this.A01;
    }

    public final String A04() {
        return this.A04;
    }

    public final String A05() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final String A6r() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final Collection<String> A7B() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC71160k
    public final EnumC71150j A7c() {
        return this.A00;
    }
}
