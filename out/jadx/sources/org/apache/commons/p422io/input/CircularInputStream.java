package org.apache.commons.p422io.input;

import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class CircularInputStream extends InputStream {

    /* JADX INFO: renamed from: b */
    private long f184923b;

    /* JADX INFO: renamed from: c */
    private int f184924c;

    /* JADX INFO: renamed from: d */
    private final byte[] f184925d;

    /* JADX INFO: renamed from: f */
    private final long f184926f;

    @Override // java.io.InputStream
    public int read() {
        long j3 = this.f184926f;
        if (j3 >= 0) {
            long j4 = this.f184923b;
            if (j4 == j3) {
                return -1;
            }
            this.f184923b = j4 + 1;
        }
        int i3 = this.f184924c + 1;
        byte[] bArr = this.f184925d;
        int length = i3 % bArr.length;
        this.f184924c = length;
        return bArr[length] & 255;
    }
}
