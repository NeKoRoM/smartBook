package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
final class zzehg implements zzdgv {
    private final zzfet zza;
    private final zzbrf zzb;
    private final AdFormat zzc;

    @Nullable
    private zzcxe zzd = null;

    zzehg(zzfet zzfetVar, zzbrf zzbrfVar, AdFormat adFormat) {
        this.zza = zzfetVar;
        this.zzb = zzbrfVar;
        this.zzc = adFormat;
    }

    @Override // com.google.android.gms.internal.ads.zzdgv
    public final void zza(boolean z2, Context context, zzcwz zzcwzVar) throws zzdgu {
        boolean zZzs;
        try {
            AdFormat adFormat = AdFormat.BANNER;
            int iOrdinal = this.zzc.ordinal();
            if (iOrdinal == 1) {
                zZzs = this.zzb.zzs(ObjectWrapper.wrap(context));
            } else {
                if (iOrdinal != 2) {
                    if (iOrdinal == 5) {
                        zZzs = this.zzb.zzr(ObjectWrapper.wrap(context));
                    }
                    throw new zzdgu("Adapter failed to show.");
                }
                zZzs = this.zzb.zzt(ObjectWrapper.wrap(context));
            }
            if (zZzs) {
                if (this.zzd == null) {
                    return;
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbC)).booleanValue() || this.zza.zzY != 2) {
                    return;
                }
                this.zzd.zza();
                return;
            }
            throw new zzdgu("Adapter failed to show.");
        } catch (Throwable th) {
            throw new zzdgu(th);
        }
    }

    public final void zzb(zzcxe zzcxeVar) {
        this.zzd = zzcxeVar;
    }
}
