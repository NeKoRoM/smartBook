package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfat extends zzfab {
    public zzfat(Context context, Executor executor, zzchk zzchkVar, zzfck zzfckVar, zzfar zzfarVar, zzffm zzffmVar, VersionInfoParcel versionInfoParcel) {
        super(context, executor, zzchkVar, zzfckVar, zzfarVar, zzffmVar, versionInfoParcel);
    }

    @Override // com.google.android.gms.internal.ads.zzfab
    protected final /* bridge */ /* synthetic */ zzcvs zze(zzcpa zzcpaVar, zzcvw zzcvwVar, zzdcf zzdcfVar) {
        zzcoq zzcoqVarZzd = this.zza.zzd();
        zzcoqVarZzd.zzd(zzcvwVar);
        zzcoqVarZzd.zzc(zzdcfVar);
        return zzcoqVarZzd;
    }
}
