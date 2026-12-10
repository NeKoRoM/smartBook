package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes3.dex */
abstract class zznh {
    zznh() {
    }

    abstract int zzb(int i3, byte[] bArr, int i4, int i5);

    abstract int zzb(CharSequence charSequence, byte[] bArr, int i3, int i4);

    final boolean zze(byte[] bArr, int i3, int i4) {
        return zzb(0, bArr, i3, i4) == 0;
    }

    abstract String zzg(byte[] bArr, int i3, int i4) throws zzkq;
}
