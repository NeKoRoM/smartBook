package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes9.dex */
final class zzftp extends zzgcy {
    Object zza;

    zzftp(Object obj, Runnable runnable) {
        this.zza = obj;
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    public final String zza() {
        Object obj = this.zza;
        return obj == null ? "" : obj.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    protected final void zzb() {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    public final boolean zzc(Object obj) {
        return super.zzc(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgcy
    public final boolean zzd(Throwable th) {
        return super.zzd(th);
    }
}
