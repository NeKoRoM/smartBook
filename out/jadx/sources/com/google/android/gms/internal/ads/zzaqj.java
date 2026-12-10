package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzaqj extends FilterInputStream {
    private final long zza;
    private long zzb;

    zzaqj(InputStream inputStream, long j3) {
        super(inputStream);
        this.zza = j3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i3 = super.read();
        if (i3 != -1) {
            this.zzb++;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = super.read(bArr, i3, i4);
        if (i5 != -1) {
            this.zzb += (long) i5;
        }
        return i5;
    }

    final long zza() {
        return this.zza - this.zzb;
    }
}
