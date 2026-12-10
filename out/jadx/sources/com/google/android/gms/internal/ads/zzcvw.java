package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class zzcvw {
    private final Context zza;
    private final zzffo zzb;
    private final Bundle zzc;

    @Nullable
    private final zzffg zzd;

    @Nullable
    private final zzcvo zze;

    @Nullable
    private final zzefg zzf;

    /* synthetic */ zzcvw(zzcvu zzcvuVar, zzcvv zzcvvVar) {
        this.zza = zzcvuVar.zza;
        this.zzb = zzcvuVar.zzb;
        this.zzc = zzcvuVar.zzc;
        this.zzd = zzcvuVar.zzd;
        this.zze = zzcvuVar.zze;
        this.zzf = zzcvuVar.zzf;
    }

    final Context zza(Context context) {
        return this.zza;
    }

    @Nullable
    final Bundle zzb() {
        return this.zzc;
    }

    @Nullable
    final zzcvo zzc() {
        return this.zze;
    }

    final zzcvu zzd() {
        zzcvu zzcvuVar = new zzcvu();
        zzcvuVar.zze(this.zza);
        zzcvuVar.zzi(this.zzb);
        zzcvuVar.zzf(this.zzc);
        zzcvuVar.zzg(this.zze);
        zzcvuVar.zzd(this.zzf);
        return zzcvuVar;
    }

    final zzefg zze(String str) {
        zzefg zzefgVar = this.zzf;
        return zzefgVar != null ? zzefgVar : new zzefg(str);
    }

    @Nullable
    final zzffg zzf() {
        return this.zzd;
    }

    final zzffo zzg() {
        return this.zzb;
    }
}
