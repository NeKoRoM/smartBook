package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7813CL {
    public static String[] A02 = {"pydgZ7SJAfyaf8gDpqIGl6ZfsH76sIMS", "5luhpr11k9JiTq5lHCbJLbX6g9usHom3", "zWS4lVjyDY90UUPX5QEGbfg3CKzj1elF", "iaMCaj", "s01WbZNA", "Zbkc6ME", "kGRhHwEsk4pJ0bE6xku5dbDmcKAoqEqT", "TYsxHc2nx7Tf2I7b9tH4dxpJxGdmpH7B"};
    public int A00;
    public final C8145I4 A01 = new C8145I4(8);

    private long A00(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        interfaceC7790By.AEO(this.A01.A00, 0, 1);
        int i3 = this.A01.A00[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int mask = 128;
        int length = 0;
        while (value == 0) {
            mask >>= 1;
            length++;
        }
        int value = mask ^ (-1);
        int i4 = i3 & value;
        interfaceC7790By.AEO(this.A01.A00, 1, length);
        for (int i5 = 0; i5 < length; i5++) {
            int value2 = i5 + 1;
            i4 = (i4 << 8) + (this.A01.A00[value2] & 255);
        }
        int mask2 = this.A00;
        int value3 = length + 1;
        this.A00 = mask2 + value3;
        return i4;
    }

    public final boolean A01(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        long jA7g = interfaceC7790By.A7g();
        long j3 = 1024;
        if (jA7g != -1 && jA7g <= 1024) {
            j3 = jA7g;
        }
        int i3 = (int) j3;
        boolean z2 = false;
        interfaceC7790By.AEO(this.A01.A00, 0, 4);
        long tag = this.A01.A0M();
        this.A00 = 4;
        while (tag != 440786851) {
            int i4 = this.A00 + 1;
            this.A00 = i4;
            if (i4 == i3) {
                return false;
            }
            interfaceC7790By.AEO(this.A01.A00, 0, 1);
            tag = ((tag << 8) & (-256)) | ((long) (this.A01.A00[0] & 255));
        }
        long jA00 = A00(interfaceC7790By);
        long j4 = this.A00;
        if (jA00 == Long.MIN_VALUE) {
            return false;
        }
        String[] strArr = A02;
        if (strArr[7].charAt(4) != strArr[6].charAt(4)) {
            throw new RuntimeException();
        }
        A02[1] = "SlkU6fYzRv5zr5BYbE0B2bmc0S5WyyME";
        if (jA7g != -1 && j4 + jA00 >= jA7g) {
            return false;
        }
        while (this.A00 < tag) {
            if (A00(interfaceC7790By) == Long.MIN_VALUE) {
                return z2;
            }
            long jA01 = A00(interfaceC7790By);
            if (jA01 < 0 || jA01 > 2147483647L) {
                return false;
            }
            if (jA01 != 0) {
                int i5 = (int) jA01;
                interfaceC7790By.A3s(i5);
                this.A00 += i5;
            }
            z2 = false;
        }
        return ((long) this.A00) == j4 + jA00;
    }
}
