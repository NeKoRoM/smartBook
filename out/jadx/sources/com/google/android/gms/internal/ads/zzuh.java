package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzuh implements zzgd {
    private final zzgd zza;
    private final int zzb;
    private final zzug zzc;
    private final byte[] zzd;
    private int zze;

    public zzuh(zzgd zzgdVar, int i3, zzug zzugVar) {
        zzdb.zzd(i3 > 0);
        this.zza = zzgdVar;
        this.zzb = i3;
        this.zzc = zzugVar;
        this.zzd = new byte[1];
        this.zze = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzn
    public final int zza(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.zze;
        if (i5 == 0) {
            int i6 = 0;
            if (this.zza.zza(this.zzd, 0, 1) != -1) {
                int i7 = (this.zzd[0] & 255) << 4;
                if (i7 != 0) {
                    byte[] bArr2 = new byte[i7];
                    int i8 = i7;
                    while (i8 > 0) {
                        int iZza = this.zza.zza(bArr2, i6, i8);
                        if (iZza != -1) {
                            i6 += iZza;
                            i8 -= iZza;
                        }
                    }
                    while (i7 > 0) {
                        int i9 = i7 - 1;
                        if (bArr2[i9] != 0) {
                            break;
                        }
                        i7 = i9;
                    }
                    if (i7 > 0) {
                        this.zzc.zza(new zzed(bArr2, i7));
                    }
                }
                i5 = this.zzb;
                this.zze = i5;
            }
            return -1;
        }
        int iZza2 = this.zza.zza(bArr, i3, Math.min(i5, i4));
        if (iZza2 != -1) {
            this.zze -= iZza2;
        }
        return iZza2;
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final long zzb(zzgi zzgiVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    @Nullable
    public final Uri zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzd() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final Map zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzgd
    public final void zzf(zzhd zzhdVar) {
        zzhdVar.getClass();
        this.zza.zzf(zzhdVar);
    }
}
