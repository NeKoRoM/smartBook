package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcil implements zzhfx {
    private final zzhgp zza;
    private final zzhgp zzb;

    public zzcil(zzhgp zzhgpVar, zzhgp zzhgpVar2) {
        this.zza = zzhgpVar;
        this.zzb = zzhgpVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzhgp, com.google.android.gms.internal.ads.zzhgo
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbvr zzb() {
        Context contextZza = ((zzchq) this.zza).zza();
        zzfko zzfkoVar = (zzfko) this.zzb.zzb();
        zzboi zzboiVarZzb = com.google.android.gms.ads.internal.zzv.zzg().zzb(contextZza, VersionInfoParcel.forPackage(), zzfkoVar);
        zzboc zzbocVar = zzbof.zza;
        zzboiVarZzb.zza("google.afma.request.getAdDictionary", zzbocVar, zzbocVar);
        return new zzbvt(contextZza, com.google.android.gms.ads.internal.zzv.zzg().zzb(contextZza, VersionInfoParcel.forPackage(), zzfkoVar).zza("google.afma.sdkConstants.getSdkConstants", zzbocVar, zzbocVar), VersionInfoParcel.forPackage());
    }
}
