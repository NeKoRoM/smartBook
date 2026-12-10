package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import okio.Utf8;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.L9 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public enum EnumC8329L9 {
    A07(0),
    A0G(1),
    A08(2),
    A0H(3),
    A09(4),
    A06(5),
    A0E(6),
    A0F(7),
    A0K(8),
    A0D(9),
    A0A(10),
    A0I(11),
    A0J(16),
    A0C(17),
    A0B(18);

    public static byte[] A01;
    public static String[] A02 = {"GbuBsSM1xhQoS8Y9reObCc9WG4REEdk3", "3inGwPOv", "kEgr1UstPMrvCW01nPyEnw", "sDtxFhHTxnkounG", "sPUJsFRJw3lzzMTWDdjyjiVEH8hW8JO7", "B8rHcVyybdzy0uHTSoedXLBdMJjc3Dyy", "NVuWY3VIAgTMV2CQJlZL2IdcLJ4", "cMObfoRVVv9ZpGW59yOoyGmNv0XOfBEh"};
    public static final EnumC8329L9[] A03;
    public static final String A04;
    public final int A00;

    public static String A02(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {88, 93, 70, 90, 81, 86, 80, 90, 92, 74, 122, 107, 107, 100, 122, Ascii.DEL, 43, 58, 58, 53, 43, 46, 53, 60, 88, 110, Ascii.DEL, Ascii.DEL, 112, 106, 97, 104, 110, 104, 106, 98, 106, 97, 123, 112, 110, 107, 71, 68, 75, 75, 64, 87, 90, 81, 74, 90, 76, 75, 81, 64, 87, 86, 81, 76, 81, 76, 68, 73, 52, 32, 55, 35, 39, 55, 60, 49, 43, 45, 49, 51, 34, 34, 59, 60, 53, 43, 55, 55, 51, 60, 47, 42, 45, 40, 48, 8, Ascii.f52489SI, Ascii.f52480CR, 8, Ascii.f52489SI, 4, Ascii.f52488RS, Ascii.ETB, 8, 5, 4, Ascii.f52490SO, Ascii.f52488RS, 0, 5, 93, 68, 72, 67, 69, 94, 80, 80, 82, 69, Ascii.NAK, Ascii.f52482FF, 0, Ascii.f52493VT, Ascii.f52480CR, Ascii.SYN, Ascii.CAN, Ascii.CAN, Ascii.SUB, Ascii.f52480CR, 0, 17, Ascii.DLE, 0, Ascii.f52488RS, 10, Ascii.f52493VT, Ascii.DLE, 0, Ascii.SYN, Ascii.DC2, Ascii.f52489SI, 0, 19, Ascii.DLE, Ascii.CAN, Ascii.CAN, Ascii.SYN, 17, Ascii.CAN, 103, 98, 101, 96, 116, 106, 111, 77, 72, 79, 74, 94, 64, 69, 94, 87, 51, 3, Ascii.f52482FF, Ascii.f52481EM, 4, Ascii.ESC, 8, Ascii.DC2, Ascii.f52490SO, 1, 2, Ascii.f52488RS, 8, Ascii.DC2, Ascii.f52489SI, Ascii.CAN, Ascii.f52481EM, Ascii.f52481EM, 2, 3, 47, 52, 51, 60, 51, Utf8.REPLACEMENT_BYTE, 62, 37, 54, 53, 61, 61, 51, 52, 61, 57, 38, 43, 42, 32, 48, 46, 43};
        if (A02[5].charAt(26) != 'j') {
            throw new RuntimeException();
        }
        A02[5] = "gBI5PCJLXGTma8ivl9EUy8DAEVjXdNbR";
        A01 = bArr;
    }

    static {
        A03();
        A03 = new EnumC8329L9[]{A0H, A09, A06, A0F, A0I, A0J, A0C, A0B};
        JSONArray jSONArray = new JSONArray();
        for (EnumC8329L9 supportedCapability : A03) {
            jSONArray.put(supportedCapability.A00());
        }
        A04 = jSONArray.toString();
    }

    EnumC8329L9(int i3) {
        this.A00 = i3;
    }

    private final int A00() {
        return this.A00;
    }

    public static String A01() {
        return A04;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return String.valueOf(this.A00);
    }
}
