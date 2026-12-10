package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes11.dex */
final class zzanj extends zzacc {
    public zzanj(zzek zzekVar, long j3, long j4) {
        super(new zzabx(), new zzanh(zzekVar, null), j3, 0L, j3 + 1, 0L, j4, 188L, 1000);
    }

    static /* bridge */ /* synthetic */ int zzh(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }
}
