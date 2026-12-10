package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.C8 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7800C8 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final byte[] A03;

    public C7800C8(int i3, byte[] bArr, int i4, int i5) {
        this.A01 = i3;
        this.A03 = bArr;
        this.A02 = i4;
        this.A00 = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7800C8 c7800c8 = (C7800C8) obj;
        if (this.A01 == c7800c8.A01 && this.A02 == c7800c8.A02 && this.A00 == c7800c8.A00 && Arrays.equals(this.A03, c7800c8.A03)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int result = this.A01;
        int i3 = result * 31;
        int result2 = Arrays.hashCode(this.A03);
        int result3 = (((i3 + result2) * 31) + this.A02) * 31;
        int result4 = this.A00;
        return result3 + result4;
    }
}
