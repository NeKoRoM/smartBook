package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ZH */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9200ZH implements InterfaceC8206J5 {
    public static byte[] A02;
    public static String[] A03 = {"nSyQhtMfpq2jNqGGNPt5NI90oeOfe1", "vvfyUHTPPgzLU9ZJhsHsRroWK12HyjVH", "qslzdaLavUZ6hWrKlj1Zt3UP1k3mmB4y", "NIvb6IKYOgsNqkR8AWNkoYQGWWwuN", "c4tQ8NQ91n2uUc9nTvHWxfXCnHLpYFgI", "tMmd9elNu7YQkbRY7XCik1QBLE", "7gl4a25pOcE06E3aPI2wtSqogJ", "FAOoLRBR29CEN05oKXcOTgWFdOs"};
    public static final String A04;
    public C9236Zr A00;
    public C9201ZI A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{60, 122, 115, 110, 60, 121, 106, 121, 114, 104, 85, 120, 60, 87, 4, 2, Ascii.DC4, Ascii.DC4, Ascii.DC2, 4, 4, 17, 2, Ascii.ESC, Ascii.ESC, Ascii.f52490SO, 89, Ascii.DC2, 47, Ascii.f52490SO, 7, Ascii.f52490SO, Ascii.f52492US, Ascii.f52490SO, Ascii.f52489SI, 75, Ascii.f52490SO, Ascii.f52484GS, Ascii.f52490SO, 5, Ascii.f52492US, Ascii.CAN, 75, Ascii.f52490SO, 19, 8, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52489SI, Ascii.f52490SO, Ascii.f52489SI, 75, Ascii.f52481EM, Ascii.f52490SO, Ascii.f52492US, Ascii.f52481EM, Ascii.DC2, 75, 7, 2, 6, 2, Ascii.f52492US, 69, 75, 40, 4, Ascii.f52488RS, 5, Ascii.f52492US, 81, 75, 44, Ascii.f52493VT, 3, 6, Ascii.f52489SI, Ascii.f52490SO, 74, Ascii.f52488RS, 5, 74, Ascii.SUB, Ascii.f52493VT, Ascii.CAN, Ascii.f52481EM, Ascii.f52489SI, 74, Ascii.f52493VT, 4, 74, Ascii.f52489SI, Ascii.f52483FS, Ascii.f52489SI, 4, Ascii.f52488RS, 74, 3, 4, 74, Ascii.f52489SI, Ascii.f52483FS, Ascii.f52489SI, 4, Ascii.f52488RS, Ascii.f52481EM, 74, Ascii.f52493VT, Ascii.CAN, Ascii.CAN, Ascii.f52493VT, 19, 74, Ascii.f52482FF, 5, Ascii.CAN, 74, Ascii.f52490SO, 3, Ascii.f52481EM, Ascii.SUB, Ascii.f52493VT, Ascii.f52488RS, 9, 2, 74, Ascii.f52482FF, Ascii.f52493VT, 3, 6, Ascii.f52492US, Ascii.CAN, Ascii.f52489SI, 68, 88, Ascii.DEL, 119, 114, 123, 122, 62, 106, 113, 62, 110, Ascii.DEL, 108, 109, 123, 62, Ascii.DEL, 112, 62, 123, 104, 123, 112, 106, 62, 119, 112, 62, 123, 104, 123, 112, 106, 109, 62, 114, 119, 109, 106, 62, 105, 118, 123, 112, 62, 110, 108, 123, 110, Ascii.DEL, 108, 119, 112, 121, 62, 122, 119, 109, 110, Ascii.DEL, 106, 125, 118, 62, 110, Ascii.DEL, 103, 114, 113, Ascii.DEL, 122, 48, Ascii.SUB, 44, 59, Utf8.REPLACEMENT_BYTE, 44, 59, 105, 57, 59, 38, 42, 44, 58, 58, 44, 45, 105, 44, Utf8.REPLACEMENT_BYTE, 44, 39, 61, 0, 45, 105, Ascii.DC4, 34, 53, 49, 34, 53, 103, 53, 34, 51, 50, 53, 41, 34, 35, 103, 41, 40, 41, 106, 53, 34, 51, 53, 62, 38, 37, 43, 34, 103, 34, 53, 53, 40, 53, 103, 36, 40, 35, 34, 103, 109, 91, 76, 72, 91, 76, Ascii.f52488RS, 76, 91, 74, 75, 76, 80, 91, 90, Ascii.f52488RS, 76, 91, 74, 76, 71, 95, 92, 82, 91, Ascii.f52488RS, 91, 76, 76, 81, 76, Ascii.f52488RS, 93, 81, 90, 91, Ascii.f52488RS, Ascii.f52481EM, 34, 45, 46, 32, 41, 108, 56, 35, 108, 60, 45, 62, Utf8.REPLACEMENT_BYTE, 41, 108, Utf8.REPLACEMENT_BYTE, 41, 62, 58, 41, 62, 108, 62, 41, Utf8.REPLACEMENT_BYTE, 60, 35, 34, Utf8.REPLACEMENT_BYTE, 41, 108, 45, 56, 108, 60, 35, Utf8.REPLACEMENT_BYTE, 37, 56, 37, 35, 34, 108, Ascii.f52484GS, 17, Ascii.SUB, Ascii.ESC, 94, 77, 94, 85, 79, 72, 7, 4, 0, Ascii.NAK, Ascii.DC4, 19, 4, 76, 2, Ascii.f52490SO, Ascii.f52489SI, 7, 8, 6, 76, 4, Ascii.ETB, 4, Ascii.f52489SI, Ascii.NAK, 76, Ascii.f52482FF, 0, 6, 8, 2, 39, 36, 32, 53, 52, 51, 36, Ascii.f52488RS, 34, 46, 47, 39, 40, 38, Ascii.ETB, Ascii.SUB, 116, 99, 101, 105, 116, 98, 89, 98, 103, 114, 103, 100, 103, 117, 99, 73, 82, 86, 88, 83, Ascii.SYN, Ascii.f52480CR, 9, 7, Ascii.f52482FF, 61, Ascii.f52493VT, 6, 74, 81, 85, 91, 80, 77};
    }

    static {
        A01();
        A04 = C9200ZH.class.getSimpleName();
    }

    public C9200ZH(C9236Zr c9236Zr, C9201ZI c9201zi) {
        this.A00 = c9236Zr;
        this.A01 = c9201zi;
    }

    private void A02(Set<String> eventsToRetry, Set<String> eventsToDelete) {
        int iA0B = this.A01.A0B(AbstractC8189Io.A0G(this.A00), eventsToRetry, eventsToDelete);
        if (iA0B > 0) {
            this.A00.A07().AA0(A00(405, 15, 38), AbstractC75628E.A10, new C75638F(A00(28, 44, 75) + iA0B));
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8206J5
    public final JSONObject A4w() {
        int iA08;
        JSONArray jSONArrayA04;
        int iA0F = AbstractC8189Io.A0F(this.A00);
        List<JSONObject> listA0C = this.A01.A0C(iA0F);
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : listA0C) {
            try {
                String strOptString = jSONObject2.optString(A00(420, 5, 29));
                String string = UUID.randomUUID().toString();
                jSONObject.put(string, strOptString);
                jSONObject2.put(A00(425, 8, 66), string);
            } catch (JSONException e3) {
                if (this.A00.A04().A9O()) {
                    Log.e(A04, A00(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 72, 62), e3);
                }
            }
        }
        JSONArray jSONArray = new JSONArray((Collection) listA0C);
        if (AbstractC8189Io.A0P(this.A00) && (jSONArrayA04 = C75648G.A04(this.A00, (iA08 = AbstractC8189Io.A08(this.A00)))) != null) {
            int eventLimit = jSONArrayA04.length();
            if (eventLimit > 0) {
                jSONArray = C9030WU.A02(this.A00, jSONArrayA04, jSONArray, iA0F + iA08);
            }
        }
        JSONObject jSONObject3 = null;
        try {
            int eventLimit2 = jSONArray.length();
            if (eventLimit2 > 0) {
                jSONObject3 = new JSONObject();
                int eventLimit3 = jSONObject.length();
                if (eventLimit3 > 0) {
                    jSONObject3.put(A00(433, 6, 30), jSONObject);
                }
                jSONObject3.put(A00(357, 6, 27), jSONArray);
            }
            return jSONObject3;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8206J5
    public final boolean A9Z() {
        return this.A01.A0A() > 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8206J5
    public final void AB8() {
        C75648G.A0F(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8206J5
    public final void ABj(JSONArray jSONArray) {
        int length = jSONArray.length();
        HashSet hashSet = new HashSet(length);
        for (int i3 = 0; i3 < length; i3++) {
            try {
                JSONObject eventJson = jSONArray.getJSONObject(i3);
                String string = eventJson.getString(A00(403, 2, 94));
                if (C75648G.A0I(string)) {
                    C75648G.A0B(this.A00, string);
                } else {
                    hashSet.add(string);
                }
            } catch (JSONException e3) {
                if (this.A00.A04().A9O()) {
                    String eventId = A04;
                    String strA00 = A00(72, 62, 74);
                    if (A03[2].charAt(27) != 'm') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A03;
                    strArr[6] = "wUavWABsdMwqX86gv8aQq4NsYa";
                    strArr[5] = "TgLwFV200Sew2OuM724xEw99Fl";
                    Log.e(eventId, strA00, e3);
                } else {
                    continue;
                }
            }
        }
        A02(hashSet, new HashSet());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8206J5
    public final boolean ABk(JSONArray jSONArray) {
        String strA00 = A00(27, 1, 28);
        boolean z2 = true;
        boolean zA0P = AbstractC8189Io.A0P(this.A00);
        Set<String> eventsToDelete = new HashSet<>();
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                String string = jSONObject.getString(A00(403, 2, 94));
                if (A00(363, 26, 65).equals(string)) {
                    C8187Im.A0T(this.A00).A2t(jSONObject.getString(A00(389, 14, 97)));
                    this.A00.A03().AAl();
                } else {
                    int i4 = jSONObject.getInt(A00(353, 4, 94));
                    if (i4 == 1) {
                        if (this.A00.A04().A9O()) {
                            String str = A00(InterfaceC13347c3.c.b.INSTANCE_NOT_FOUND_IN_LOAD, 25, 105) + string + A00(13, 14, 87);
                        }
                        if (zA0P) {
                            C75648G.A0D(string);
                        }
                        eventsToDelete.add(string);
                    } else {
                        String strA01 = A00(0, 13, 60);
                        if (i4 >= 1000 && i4 < 2000) {
                            if (this.A00.A04().A9O()) {
                                Log.e(A04, A00(272, 37, 30) + i4 + strA01 + string + strA00);
                            }
                            if (C75648G.A0I(string)) {
                                C75648G.A0B(this.A00, string);
                            } else {
                                hashSet.add(string);
                            }
                            z2 = false;
                        } else if (i4 >= 2000 && i4 < 3000) {
                            if (this.A00.A04().A9O()) {
                                Log.e(A04, A00(231, 41, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS) + i4 + strA01 + string + strA00);
                            }
                            eventsToDelete.add(string);
                            if (zA0P) {
                                C75648G.A0D(string);
                            }
                        }
                    }
                }
            } catch (JSONException e3) {
                if (this.A00.A04().A9O()) {
                    String eventId = A04;
                    Log.e(eventId, A00(309, 44, 108) + i3 + strA00, e3);
                }
                z2 = false;
            }
        }
        A02(hashSet, eventsToDelete);
        return z2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8206J5
    public final void ADH() {
        this.A01.A4f();
        C75648G.A07(this.A00);
    }
}
