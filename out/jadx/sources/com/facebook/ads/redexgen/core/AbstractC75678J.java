package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8J */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC75678J {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ InterfaceC13347c3.d.b.f99519j);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{Ascii.ETB, 52, 60, 60, 50, 53, 60, 123, Ascii.NAK, 62, 47, 44, 52, 41, 48, 123, Ascii.f52488RS, 45, 62, 53, 47, 34, 51, 52, 39, 50, 47, 41, 40, 96, 119, 119, 106, 119, 32, 60, 60, 56, Ascii.ETB, 59, 60, 41, 60, 61, 59, Ascii.ETB, 43, 39, 44, 45, 98, 105, 120, 123, 99, 126, 103, 41, 56, 32, 53, 54, 56, 61, 6, 42, 48, 35, 60, 55, 48, 37, 54, 48, Ascii.ESC, 48, 45, 41, 33, 40, 45, 49, 50, 60, 57, 2, 46, 52, 39, 56};
    }

    public static JSONObject A01(C75317j c75317j, long j3, long j4, long j5, long j6, int i3, Exception exc) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put(A00(69, 10, 52), j3);
                try {
                    jSONObject.put(A00(21, 8, 54), j4 / 1000.0d);
                    try {
                        jSONObject.put(A00(57, 12, 41), j5);
                        try {
                            jSONObject.put(A00(79, 11, 45), j6);
                            try {
                                jSONObject.put(A00(34, 16, 56), i3);
                                if (exc != null) {
                                    jSONObject.put(A00(29, 5, 117), exc.getMessage());
                                }
                            } catch (JSONException e3) {
                                e = e3;
                                c75317j.A07().A3y(e);
                            }
                        } catch (JSONException e4) {
                            e = e4;
                        }
                    } catch (JSONException e5) {
                        e = e5;
                    }
                } catch (JSONException e6) {
                    e = e6;
                }
            } catch (JSONException e7) {
                e = e7;
            }
        } catch (JSONException e8) {
            e = e8;
        }
        return jSONObject;
    }

    public static void A03(C75317j c75317j, long j3, long j4, long j5, long j6, int i3, Exception exc) {
        C75638F c75638f = new C75638F(A00(0, 21, 43));
        c75638f.A05(1);
        c75638f.A07(A01(c75317j, j3, j4, j5, j6, i3, exc));
        c75317j.A07().AAa(A00(50, 7, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES), AbstractC75628E.A20, c75638f);
    }
}
