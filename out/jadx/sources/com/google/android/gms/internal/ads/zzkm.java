package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
public final class zzkm {
    private long zza;
    private float zzb;
    private long zzc;

    public zzkm() {
        this.zza = C16907C.TIME_UNSET;
        this.zzb = -3.4028235E38f;
        this.zzc = C16907C.TIME_UNSET;
    }

    /* synthetic */ zzkm(zzko zzkoVar, zzkn zzknVar) {
        this.zza = zzkoVar.zza;
        this.zzb = zzkoVar.zzb;
        this.zzc = zzkoVar.zzc;
    }

    public final zzkm zzd(long j3) {
        boolean z2 = true;
        if (j3 < 0) {
            if (j3 == C16907C.TIME_UNSET) {
                j3 = -9223372036854775807L;
            } else {
                z2 = false;
            }
        }
        zzdb.zzd(z2);
        this.zzc = j3;
        return this;
    }

    public final zzkm zze(long j3) {
        this.zza = j3;
        return this;
    }

    public final zzkm zzf(float f3) {
        boolean z2 = true;
        if (f3 <= 0.0f && f3 != -3.4028235E38f) {
            z2 = false;
        }
        zzdb.zzd(z2);
        this.zzb = f3;
        return this;
    }

    public final zzko zzg() {
        return new zzko(this, null);
    }
}
