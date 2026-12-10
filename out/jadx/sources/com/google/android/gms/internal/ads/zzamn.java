package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
final class zzamn {
    private static final byte[] zzd = {0, 0, 1};
    public int zza;
    public int zzb;
    public byte[] zzc = new byte[128];
    private boolean zze;

    public zzamn(int i3) {
    }

    public final void zza(byte[] bArr, int i3, int i4) {
        if (this.zze) {
            int i5 = i4 - i3;
            byte[] bArr2 = this.zzc;
            int length = bArr2.length;
            int i6 = this.zza + i5;
            if (length < i6) {
                this.zzc = Arrays.copyOf(bArr2, i6 + i6);
            }
            System.arraycopy(bArr, i3, this.zzc, this.zza, i5);
            this.zza += i5;
        }
    }

    public final void zzb() {
        this.zze = false;
        this.zza = 0;
        this.zzb = 0;
    }

    public final boolean zzc(int i3, int i4) {
        if (this.zze) {
            int i5 = this.zza - i4;
            this.zza = i5;
            if (this.zzb != 0 || i3 != 181) {
                this.zze = false;
                return true;
            }
            this.zzb = i5;
        } else if (i3 == 179) {
            this.zze = true;
        }
        zza(zzd, 0, 3);
        return false;
    }
}
