package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8g */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC75898g {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{-74, -72, -85, -84, -59, -71, -86, -79, -59, -87, -89, -87, -82, -85, -35, -33, -46, -45, -20, -32, -47, -40, -20, -38, -50, -37, -50, -44, -46, -47, -20, -48, -50, -48, -43, -46, -54, -56, -54, -49, -52, -28, -31, -12, -27, -33, -13, -27, -12, 33, 52, 44, 37, 46, 33, 47, Ascii.ESC, 37, 42, -40, -61, -50, -41, -57};
    }

    public static String A01(C9236Zr c9236Zr) {
        return AbstractC8279KJ.A00(c9236Zr).getString(A00(0, 14, 37), null);
    }

    public static Map<String, String> A02(C9236Zr c9236Zr) {
        String sdkCache = AbstractC8279KJ.A00(c9236Zr).getString(A00(14, 22, 76), null);
        if (sdkCache == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(sdkCache);
            HashSet hashSet = new HashSet();
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (jSONObject2.getLong(A00(41, 8, 63)) + ((long) (jSONObject2.getInt(A00(49, 10, 123)) * 1000)) < System.currentTimeMillis()) {
                    hashSet.add(next);
                } else {
                    map.put(next, jSONObject2.getString(A00(59, 5, 33)));
                }
            }
            if (!hashSet.isEmpty()) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jSONObject.remove((String) it.next());
                }
                A06(c9236Zr, jSONObject);
            }
            return map;
        } catch (JSONException e3) {
            c9236Zr.A07().AA0(A00(36, 5, 38), AbstractC75628E.A2U, new C75638F(e3));
            return null;
        }
    }

    public static void A04(C9236Zr c9236Zr, String str) {
        AbstractC8279KJ.A00(c9236Zr).edit().putString(A00(0, 14, 37), str).apply();
    }

    public static void A05(C9236Zr c9236Zr, String str) {
        if (str == null) {
            return;
        }
        String sdkCache = AbstractC8279KJ.A00(c9236Zr).getString(A00(14, 22, 76), null);
        try {
            JSONObject jSONObject = sdkCache == null ? new JSONObject() : new JSONObject(sdkCache);
            JSONObject jSONObject2 = new JSONObject(str);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                JSONObject jSONObject3 = jSONObject2.getJSONObject(key);
                jSONObject3.put(A00(41, 8, 63), System.currentTimeMillis());
                jSONObject.put(key, jSONObject3);
            }
            A06(c9236Zr, jSONObject);
        } catch (JSONException e3) {
            c9236Zr.A07().AA0(A00(36, 5, 38), AbstractC75628E.A2V, new C75638F(e3));
        }
    }

    public static void A06(C9236Zr c9236Zr, JSONObject jSONObject) {
        AbstractC8279KJ.A00(c9236Zr).edit().putString(A00(14, 22, 76), jSONObject.toString()).apply();
    }
}
