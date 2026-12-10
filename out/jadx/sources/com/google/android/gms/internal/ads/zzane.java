package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public final class zzane {
    public byte[] zza;
    public int zzb;
    private final int zzc;
    private boolean zzd;
    private boolean zze;

    public zzane(int i3, int i4) {
        this.zzc = i3;
        byte[] bArr = new byte[131];
        this.zza = bArr;
        bArr[2] = 1;
    }

    public final void zza(byte[] bArr, int i3, int i4) {
        if (this.zzd) {
            int i5 = i4 - i3;
            byte[] bArr2 = this.zza;
            int length = bArr2.length;
            int i6 = this.zzb + i5;
            if (length < i6) {
                this.zza = Arrays.copyOf(bArr2, i6 + i6);
            }
            System.arraycopy(bArr, i3, this.zza, this.zzb, i5);
            this.zzb += i5;
        }
    }

    public final void zzb() {
        this.zzd = false;
        this.zze = false;
    }

    public final void zzc(int i3) {
        zzdb.zzf(!this.zzd);
        boolean z2 = i3 == this.zzc;
        this.zzd = z2;
        if (z2) {
            this.zzb = 3;
            this.zze = false;
        }
    }

    public final boolean zzd(int i3) {
        if (!this.zzd) {
            return false;
        }
        this.zzb -= i3;
        this.zzd = false;
        this.zze = true;
        return true;
    }

    public final boolean zze() {
        return this.zze;
    }
}
