package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class zzdnz implements Callable {
    private final com.google.android.gms.ads.internal.zza zza;
    private final Context zzb;
    private final zzdsm zzc;
    private final zzedp zzd;
    private final Executor zze;
    private final zzavc zzf;
    private final VersionInfoParcel zzg;
    private final zzflr zzh;
    private final zzeea zzi;
    private final zzffs zzj;

    public zzdnz(Context context, Executor executor, zzavc zzavcVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzcfx zzcfxVar, zzedp zzedpVar, zzflr zzflrVar, zzdsm zzdsmVar, zzeea zzeeaVar, zzffs zzffsVar) {
        this.zzb = context;
        this.zze = executor;
        this.zzf = zzavcVar;
        this.zzg = versionInfoParcel;
        this.zza = zzaVar;
        this.zzd = zzedpVar;
        this.zzh = zzflrVar;
        this.zzc = zzdsmVar;
        this.zzi = zzeeaVar;
        this.zzj = zzffsVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzdoc zzdocVar = new zzdoc(this);
        zzdocVar.zzk();
        return zzdocVar;
    }
}
