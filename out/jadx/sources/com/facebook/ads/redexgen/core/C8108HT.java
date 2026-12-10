package com.facebook.ads.redexgen.core;

import java.io.File;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.HT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8108HT implements Comparable<C8108HT> {
    public static String[] A06 = {"YtTqrr36IpTZEk4bgIvsBXk24JcVhmoU", "o2fs6uJN4rTaL", "Db4XzOO9iMDbC", "Saxp3y0", "OLcmUi74zHQznPcwd2HExE6T020fWxqu", "tCQEbNaJVz0PlCRSNnPyqV4UH5k0cfLN", "F2yQzLJFEjO2XmqsM0eh8XOkYGMJUBuc", "2g54UXZJjIjL6gHQKj3sjrDPLMAzDLyJ"};
    public final long A00;
    public final long A01;
    public final long A02;
    public final File A03;
    public final String A04;
    public final boolean A05;

    public C8108HT(String str, long j3, long j4, long j5, File file) {
        this.A04 = str;
        this.A02 = j3;
        this.A01 = j4;
        this.A05 = file != null;
        this.A03 = file;
        this.A00 = j5;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C8108HT c8108ht) {
        if (!this.A04.equals(c8108ht.A04)) {
            String str = this.A04;
            String str2 = c8108ht.A04;
            String[] strArr = A06;
            if (strArr[5].charAt(7) != strArr[7].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A06;
            strArr2[3] = "aYZMBjJ";
            strArr2[6] = "1NklUZMMo7CoWmkhhyfBrWe0DhkXD4Fk";
            return str.compareTo(str2);
        }
        long j3 = this.A02 - c8108ht.A02;
        if (j3 == 0) {
            return 0;
        }
        return j3 < 0 ? -1 : 1;
    }

    public final boolean A01() {
        return !this.A05;
    }

    public final boolean A02() {
        return this.A01 == -1;
    }
}
