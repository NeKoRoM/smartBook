package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzatr {
    private final byte[] zza = new byte[256];
    private int zzb;
    private int zzc;

    public zzatr(byte[] bArr) {
        for (int i3 = 0; i3 < 256; i3++) {
            this.zza[i3] = (byte) i3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < 256; i5++) {
            byte[] bArr2 = this.zza;
            byte b3 = bArr2[i5];
            i4 = (i4 + b3 + bArr[i5 % bArr.length]) & 255;
            bArr2[i5] = bArr2[i4];
            bArr2[i4] = b3;
        }
        this.zzb = 0;
        this.zzc = 0;
    }

    public final void zza(byte[] bArr) {
        int i3 = this.zzb;
        int i4 = this.zzc;
        for (int i5 = 0; i5 < 256; i5++) {
            byte[] bArr2 = this.zza;
            i3 = (i3 + 1) & 255;
            byte b3 = bArr2[i3];
            i4 = (i4 + b3) & 255;
            bArr2[i3] = bArr2[i4];
            bArr2[i4] = b3;
            bArr[i5] = (byte) (bArr2[(bArr2[i3] + b3) & 255] ^ bArr[i5]);
        }
        this.zzb = i3;
        this.zzc = i4;
    }
}
