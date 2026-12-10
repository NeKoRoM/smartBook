package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1N */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC71541N {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ascii.CAN, Ascii.SUB, 9, Ascii.DC4, Ascii.f52490SO, 8, Ascii.f52488RS, Ascii.ETB, 100, 117, 102, 103, 125, 122, 115, 85, 74, 71, 70, 76, 124, 86, 81, 79};
    }

    public static List<C71461F> A01(JSONArray jSONArray, JSONObject jSONObject, C9237Zs c9237Zs, InterfaceC71581R interfaceC71581R) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                if (i3 == 0) {
                    A03(jSONObject2, jSONObject);
                }
                C71461F c71461fA00 = C71461F.A00(jSONObject2);
                interfaceC71581R.A3j(c71461fA00, jSONObject2);
                arrayList.add(c71461fA00);
            } catch (JSONException e3) {
                c9237Zs.A07().AA0(A00(8, 7, 90), AbstractC75628E.A2B, new C75638F(e3));
            }
        }
        return arrayList;
    }

    public static void A03(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!next.equals(A00(15, 9, InterfaceC13347c3.d.b.f99516g)) && !next.equals(A00(0, 8, 53)) && !jSONObject.has(next)) {
                jSONObject.put(next, jSONObject2.opt(next));
            }
        }
    }
}
