package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzaxk extends zzaxt {
    private final boolean zzh;

    public zzaxk(zzawf zzawfVar, String str, String str2, zzasf zzasfVar, int i3, int i4) {
        super(zzawfVar, "XUlbwsRmHSawbobvdBjnb2xctdVbPfXMEVEnXNMe2hHlLaCP55dgLdHMQ+hYM/7L", "7XeVq1bS2Nfqusn9ZkJuz3JHMvM2X4C8Onql6XjPnDI=", zzasfVar, i3, 61);
        this.zzh = zzawfVar.zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzaxt
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        long jLongValue = ((Long) this.zze.invoke(null, this.zza.zzb(), Boolean.valueOf(this.zzh))).longValue();
        synchronized (this.zzd) {
            this.zzd.zzE(jLongValue);
        }
    }
}
