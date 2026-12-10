package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes12.dex */
final class zzgww extends FilterInputStream {
    private int zza;

    zzgww(InputStream inputStream, int i3) {
        super(inputStream);
        this.zza = i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        return Math.min(super.available(), this.zza);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.zza <= 0) {
            return -1;
        }
        int i3 = super.read();
        if (i3 >= 0) {
            this.zza--;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.zza;
        if (i5 <= 0) {
            return -1;
        }
        int i6 = super.read(bArr, i3, Math.min(i4, i5));
        if (i6 >= 0) {
            this.zza -= i6;
        }
        return i6;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j3) throws IOException {
        int iSkip = (int) super.skip(Math.min(j3, this.zza));
        if (iSkip >= 0) {
            this.zza -= iSkip;
        }
        return iSkip;
    }
}
