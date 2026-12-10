package com.facebook.ads.redexgen.core;

import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wg */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C9042Wg implements InterfaceC8771SH {
    public static byte[] A02;
    public static String[] A03 = {"11yowYa9SjobATSyd4jbcYQKUh4edG44", "bHv0W2DtzV8d9jrYb9gmoc8MmzdN0fpB", "oW", "tKoi6cKGljbVocPn31APtwXZRyGd7igq", "ywmFCSl3Vn78B2eGXobUvwrScWlSo3bc", "aFROHHWcme9RokkBpAaOqFeveGyJeM2s", "QLtd5uCJprXFRqzwd31bhpzpUHhxzcVz", "aKhknuldK0UVZxwEW2ZbTGmFeUx0ymlu"};
    public final /* synthetic */ C9236Zr A00;
    public final /* synthetic */ InterfaceC8769SF A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 80);
            if (A03[0].charAt(21) == 'R') {
                throw new RuntimeException();
            }
            A03[0] = "rnyHoYqJfuEUpW7gm8XbWdjDtWL8fGmk";
            bArrCopyOfRange[i6] = b3;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{101, 102, 98, 119, 118, 113, 102, 92, 96, 108, 109, 101, 106, 100};
    }

    static {
        A01();
    }

    public C9042Wg(InterfaceC8769SF interfaceC8769SF, C9236Zr c9236Zr) {
        this.A01 = interfaceC8769SF;
        this.A00 = c9236Zr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8771SH
    public final void A4R() {
        try {
            C8187Im.A0T(this.A00).A2u(this.A01.A75().optJSONObject(A00(0, 14, 83)));
        } catch (JSONException e3) {
            this.A00.A07().A3y(e3);
        }
    }
}
