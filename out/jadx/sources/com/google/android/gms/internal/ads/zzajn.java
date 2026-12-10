package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes.dex */
final class zzajn extends zzajw {

    @Nullable
    private zzadc zza;

    @Nullable
    private zzajm zzb;

    zzajn() {
    }

    private static boolean zzd(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final long zza(zzed zzedVar) {
        if (!zzd(zzedVar.zzN())) {
            return -1L;
        }
        int i3 = (zzedVar.zzN()[2] & 255) >> 4;
        if (i3 == 6) {
            zzedVar.zzM(4);
            zzedVar.zzx();
        } else if (i3 == 7) {
            i3 = 7;
            zzedVar.zzM(4);
            zzedVar.zzx();
        }
        int iZza = zzacy.zza(zzedVar, i3);
        zzedVar.zzL(0);
        return iZza;
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    protected final void zzb(boolean z2) {
        super.zzb(z2);
        if (z2) {
            this.zza = null;
            this.zzb = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzajw
    @EnsuresNonNullIf
    protected final boolean zzc(zzed zzedVar, long j3, zzajt zzajtVar) {
        byte[] bArrZzN = zzedVar.zzN();
        zzadc zzadcVar = this.zza;
        if (zzadcVar == null) {
            zzadc zzadcVar2 = new zzadc(bArrZzN, 17);
            this.zza = zzadcVar2;
            zzajtVar.zza = zzadcVar2.zzc(Arrays.copyOfRange(bArrZzN, 9, zzedVar.zze()), null);
            return true;
        }
        if ((bArrZzN[0] & Ascii.DEL) == 3) {
            zzadb zzadbVarZzb = zzacz.zzb(zzedVar);
            zzadc zzadcVarZzf = zzadcVar.zzf(zzadbVarZzb);
            this.zza = zzadcVarZzf;
            this.zzb = new zzajm(zzadcVarZzf, zzadbVarZzb);
            return true;
        }
        if (!zzd(bArrZzN)) {
            return true;
        }
        zzajm zzajmVar = this.zzb;
        if (zzajmVar != null) {
            zzajmVar.zza(j3);
            zzajtVar.zzb = this.zzb;
        }
        zzajtVar.zza.getClass();
        return false;
    }
}
