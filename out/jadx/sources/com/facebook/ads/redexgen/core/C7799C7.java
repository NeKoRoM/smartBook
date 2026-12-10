package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.C7 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7799C7 {
    public static byte[] A02;
    public static String[] A03 = {"L7C8Ga0k7tlVElvjgxBYHiSOPIH52u00", "E", "wOuQWovYJ7l8fayT1FsN6ONBeiko07KJ", "hTP63QBdWB9GH1NbWaWzredEXTghXzRZ", "M9", "4qUlfR9eL8Wvw2EVoaZBQCPcIiUI1e32", "NTaremhH7pfVjZMHsJgugPUye2yAgFMG", "5weDUyigXnOOP"};
    public static final C7799C7 A04;
    public final long A00;
    public final long A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 12);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{59, 55, 103, 120, 100, 126, 99, 126, 120, 121, 42, 66, 109, 112, 116, 124, 76, 106, 36, 0};
    }

    static {
        A01();
        A04 = new C7799C7(0L, 0L);
    }

    public C7799C7(long j3, long j4) {
        this.A01 = j3;
        this.A00 = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7799C7 c7799c7 = (C7799C7) obj;
        if (this.A01 == c7799c7.A01) {
            long j3 = this.A00;
            long j4 = c7799c7.A00;
            String[] strArr = A03;
            if (strArr[2].charAt(24) != strArr[6].charAt(24)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A03;
            strArr2[2] = "3vPfkmkrA1hfyjdWVmobnDMGeBIicVYm";
            strArr2[6] = "ou5H6BmOyErFNkIoNYVTqPhUeuo6kjPn";
            if (j3 == j4) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }

    public final String toString() {
        return A00(11, 8, 21) + this.A01 + A00(0, 11, 27) + this.A00 + A00(19, 1, 81);
    }
}
