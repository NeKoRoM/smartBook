package com.google.firebase.encoders.proto;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
final class LengthCountingOutputStream extends OutputStream {

    /* JADX INFO: renamed from: b */
    private long f90943b = 0;

    LengthCountingOutputStream() {
    }

    /* JADX INFO: renamed from: a */
    long m84997a() {
        return this.f90943b;
    }

    @Override // java.io.OutputStream
    public void write(int i3) {
        this.f90943b++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f90943b += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) {
        int i5;
        if (i3 < 0 || i3 > bArr.length || i4 < 0 || (i5 = i3 + i4) > bArr.length || i5 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f90943b += (long) i4;
    }
}
