package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cB */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9377cB extends AbstractC71451E implements Serializable {
    public static byte[] A0B = null;
    public static final long serialVersionUID = 3751287062553772011L;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final List<AbstractC9379cD> A0A;
    public final ArrayList<Integer> A09 = new ArrayList<>();
    public boolean A07 = false;
    public boolean A06 = false;
    public boolean A05 = false;
    public String A04 = A04(190, 2, 71);
    public final String A08 = UUID.randomUUID().toString();

    static {
        A05();
    }

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 37);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A0B = new byte[]{93, 88, 79, 117, 126, 119, Ascii.DEL, 120, 73, 102, 119, 100, 119, 123, 101, 17, Ascii.SUB, 19, Ascii.ESC, Ascii.f52483FS, Ascii.ETB, Ascii.SYN, 45, 19, Ascii.SYN, 1, 45, 17, Ascii.f52484GS, 7, Ascii.f52483FS, 6, 54, 61, 52, 60, 59, 48, 49, 10, 52, 49, 38, 10, 56, 52, 45, 10, 49, 32, 39, 52, 33, 60, 58, 59, 73, 66, 75, 67, 68, 79, 78, 117, 75, 78, 89, 117, 92, 75, 88, 67, 79, 68, 94, 74, 65, 72, 64, 71, 64, 71, 78, 118, 79, 70, 91, 74, 76, 118, 95, 64, 76, 94, 118, 93, 64, 68, 76, 90, 110, 101, 111, 84, 104, 106, 121, 111, 84, 106, 126, Ascii.DEL, 100, 84, 104, 103, 100, 120, 110, 84, Ascii.DEL, 98, 102, 110, 109, 122, 111, 112, 109, 107, 64, 121, 118, 109, 108, 107, 64, 122, 124, 111, 114, 64, 112, 113, 115, 102, 65, 86, 67, 92, 65, 71, 108, 85, 90, 65, 64, 71, 108, 90, 94, 67, 65, 86, 64, 64, 90, 92, 93, 108, 92, 93, 95, 74, Ascii.f52480CR, Ascii.f52490SO, Ascii.DC2, Ascii.ETB, 10, 33, Ascii.CAN, 17, Ascii.f52482FF, Ascii.f52484GS, Ascii.ESC, 33, 8, Ascii.ETB, Ascii.ESC, 9, Ascii.f52481EM, Ascii.f52492US};
    }

    public C9377cB(List<AbstractC9379cD> list) {
        this.A0A = list;
    }

    public static C9377cB A02(JSONObject jSONObject, C9237Zs c9237Zs) throws JSONException {
        return A03(jSONObject, c9237Zs, false);
    }

    public static C9377cB A03(JSONObject jSONObject, C9237Zs c9237Zs, boolean z2) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray(A04(0, 3, 25));
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            if (z2) {
                arrayList.add(C8005Fm.A02(jSONArray.getJSONObject(i3), c9237Zs));
            } else {
                arrayList.add(C8003Fk.A02(jSONArray.getJSONObject(i3), c9237Zs));
            }
        }
        C9377cB c9377cB = new C9377cB(arrayList);
        JSONObject chainingParams = jSONObject.getJSONObject(A04(3, 12, 51));
        c9377cB.A04 = chainingParams.toString();
        c9377cB.A01 = chainingParams.optInt(A04(15, 17, 87), arrayList.size());
        c9377cB.A03 = chainingParams.optInt(A04(32, 24, InterfaceC13347c3.d.b.f99519j), 0);
        c9377cB.A02 = chainingParams.optInt(A04(100, 24, 46), 0);
        c9377cB.A00 = chainingParams.optInt(A04(56, 19, 15), 2);
        c9377cB.A0w(chainingParams);
        c9377cB.A07 = chainingParams.optBoolean(A04(174, 16, 91), false);
        c9377cB.A06 = chainingParams.optBoolean(A04(146, 28, 22), false);
        c9377cB.A05 = chainingParams.optBoolean(A04(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, 22, 58), false);
        JSONArray jSONArrayOptJSONArray = chainingParams.optJSONArray(A04(75, 25, 12));
        if (jSONArrayOptJSONArray != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                c9377cB.A09.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i4, 0)));
            }
        }
        return c9377cB;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71451E
    public final int A0R() {
        return 2;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71451E
    public final int A0S() {
        return this.A03 + this.A02;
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

    public final AbstractC9379cD A1M() {
        if (!this.A0A.isEmpty()) {
            return this.A0A.get(0);
        }
        return null;
    }

    public final AbstractC9379cD A1N(int i3) {
        return this.A0A.get(i3);
    }

    public final String A1O() {
        return this.A08;
    }

    public final String A1P() {
        return this.A04;
    }

    public final String A1Q() {
        AbstractC9379cD firstAdDataBundle = A1M();
        if (firstAdDataBundle != null) {
            return firstAdDataBundle.A1U();
        }
        return null;
    }

    public final ArrayList<Integer> A1R() {
        return this.A09;
    }

    public final void A1S(int i3) {
        this.A0A.remove(i3);
        this.A01--;
    }

    public final boolean A1T() {
        return this.A00 == 0;
    }

    public final boolean A1U() {
        return this.A05;
    }

    public final boolean A1V() {
        return this.A06;
    }

    public final boolean A1W() {
        return this.A07;
    }
}
