package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes13.dex */
final class zzekm implements zzcxv {
    boolean zza = false;
    final /* synthetic */ zzefe zzb;
    final /* synthetic */ zzcao zzc;

    zzekm(zzekn zzeknVar, zzefe zzefeVar, zzcao zzcaoVar) {
        this.zzb = zzefeVar;
        this.zzc = zzcaoVar;
    }

    private final synchronized void zze(com.google.android.gms.ads.internal.client.zze zzeVar) {
        int i3 = 1;
        if (true == ((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzft)).booleanValue()) {
            i3 = 3;
        }
        this.zzc.zzd(new zzeff(i3, zzeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcxv
    public final synchronized void zza(int i3) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        zze(new com.google.android.gms.ads.internal.client.zze(i3, zzekn.zze(this.zzb.zza, i3), "undefined", null, null));
    }

    @Override // com.google.android.gms.internal.ads.zzcxv
    public final synchronized void zzb(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (this.zza) {
            return;
        }
        this.zza = true;
        zze(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcxv
    public final synchronized void zzc(int i3, @Nullable String str) {
        try {
            if (this.zza) {
                return;
            }
            this.zza = true;
            if (str == null) {
                str = zzekn.zze(this.zzb.zza, i3);
            }
            zze(new com.google.android.gms.ads.internal.client.zze(i3, str, "undefined", null, null));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcxv
    public final synchronized void zzd() {
        this.zzc.zzc(null);
    }
}
