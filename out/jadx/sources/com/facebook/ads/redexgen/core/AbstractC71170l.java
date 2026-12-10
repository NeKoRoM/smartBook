package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0l */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC71170l {
    public static byte[] A00;
    public static String[] A01 = {"jSoy8XspXCFqO9NWG0uega5zyBcMMpnv", "8I941vkvBihlhZSR3", "E0n4xhy7f55RdYtJKKgnHTy6BEjDvFXE", "Oow628hlFtykEPzM3xMW0Wh", "gjSfO6YGNNbsKn6TLZq3stDSfq2Vbbu6", "XJoMwGgC8l1BSQaiX90ZQnicuTGj509z", "JK4GcCSwzapE3gOVlVNykyUw2lU6lT6d", "8BqJ2MeWpSgEuyxwl"};

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 71);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {86, 115, 55, 126, 100, 55, 126, 121, 97, 118, 123, 126, 115, 118, 99, 114, 115, 55, 96, 126, 99, Ascii.DEL, 120, 98, 99, 55, 99, 120, 124, 114, 121, 57, Ascii.ESC, 10, 19, 117, 116, 101, 116, 114, 101, 120, 126, Ascii.DEL, 78, 98, 101, 99, 120, Ascii.DEL, 118, 98, 39, 32, 56, 47, 34, 39, 42, 47, 58, 39, 33, 32, 17, 44, 43, 38, 47, 56, 39, 33, 60, 45, 60, 47, 46, 52, 51, 58};
        if (A01[6].length() == 14) {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[7] = "4DtSv1ItoT1AnjNkW";
        strArr[1] = "xsdhzuZMhKe1kPAxh";
        A00 = bArr;
    }

    static {
        A05();
    }

    public static EnumC71150j A00(JSONObject jSONObject) {
        return EnumC71150j.A00(jSONObject.optString(A02(52, 21, 9)));
    }

    public static C9415cn A01(C9237Zs c9237Zs, JSONObject jSONObject, String str) {
        return new C9415cn(jSONObject, c9237Zs, str);
    }

    public static Collection<String> A03(C9237Zs c9237Zs, JSONObject jSONObject) {
        JSONArray jSONArray = null;
        try {
            String detectionStringJSON = jSONObject.optString(A02(35, 17, 86));
            if (!TextUtils.isEmpty(detectionStringJSON)) {
                JSONArray detectionStringsArray = new JSONArray(detectionStringJSON);
                jSONArray = detectionStringsArray;
            }
        } catch (JSONException e3) {
            c9237Zs.A07().AA0(A02(73, 7, 26), AbstractC75628E.A2C, new C75638F(e3));
        }
        return A04(jSONArray);
    }

    public static Collection<String> A04(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            hashSet.add(jSONArray.optString(i3));
        }
        return hashSet;
    }

    public static boolean A06(C9237Zs c9237Zs, InterfaceC71160k interfaceC71160k, InterfaceC8208J7 interfaceC8208J7) {
        EnumC71150j enumC71150jA7c = interfaceC71160k.A7c();
        if (enumC71150jA7c != null) {
            EnumC71150j invalidationBehavior = EnumC71150j.A03;
            if (enumC71150jA7c != invalidationBehavior) {
                boolean packageInstalled = false;
                Collection<String> collectionA7B = interfaceC71160k.A7B();
                if (collectionA7B == null || collectionA7B.isEmpty()) {
                    return false;
                }
                Iterator<String> it = collectionA7B.iterator();
                while (it.hasNext()) {
                    if (AbstractC8356La.A04(c9237Zs, it.next())) {
                        packageInstalled = true;
                        break;
                    }
                }
                EnumC71150j invalidationBehavior2 = EnumC71150j.A02;
                if (packageInstalled != (enumC71150jA7c == invalidationBehavior2)) {
                    return false;
                }
                String clientToken = interfaceC71160k.A6r();
                if (!TextUtils.isEmpty(clientToken)) {
                    interfaceC8208J7.AA7(clientToken, null);
                    return true;
                }
                c9237Zs.A07().AA0(A02(32, 3, 61), AbstractC75628E.A0Z, new C75638F(A02(0, 32, 80)));
                return true;
            }
        }
        return false;
    }
}
