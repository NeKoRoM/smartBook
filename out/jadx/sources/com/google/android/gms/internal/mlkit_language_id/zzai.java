package com.google.android.gms.internal.mlkit_language_id;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
final class zzai extends OutputStream {
    private long zza = 0;

    zzai() {
    }

    @Override // java.io.OutputStream
    public final void write(int i3) {
        this.zza++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.zza += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i3, int i4) {
        int length;
        int i5;
        if (i3 < 0 || i3 > (length = bArr.length) || i4 < 0 || (i5 = i3 + i4) > length || i5 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.zza += (long) i4;
    }

    final long zza() {
        return this.zza;
    }
}
