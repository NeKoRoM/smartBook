package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes9.dex */
public final class zzecx implements zzfjs {
    private final zzecl zza;
    private final zzecp zzb;

    zzecx(zzecl zzeclVar, zzecp zzecpVar) {
        this.zza = zzeclVar;
        this.zzb = zzecpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzd(zzfjl zzfjlVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgc)).booleanValue() && zzfjl.RENDERER == zzfjlVar && this.zza.zzc() != 0) {
            this.zza.zzf(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - this.zza.zzc());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzdC(zzfjl zzfjlVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzdD(zzfjl zzfjlVar, String str, Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgc)).booleanValue() && zzfjl.RENDERER == zzfjlVar && this.zza.zzc() != 0) {
            this.zza.zzf(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - this.zza.zzc());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    public final void zzdE(zzfjl zzfjlVar, String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzgc)).booleanValue()) {
            if (zzfjl.RENDERER == zzfjlVar) {
                this.zza.zzg(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime());
                return;
            }
            if (zzfjl.PRELOADED_LOADER == zzfjlVar || zzfjl.SERVER_TRANSACTION == zzfjlVar) {
                this.zza.zzh(com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime());
                final zzecp zzecpVar = this.zzb;
                final long jZzd = this.zza.zzd();
                zzecpVar.zza.zza(new zzfiv() { // from class: com.google.android.gms.internal.ads.zzeco
                    @Override // com.google.android.gms.internal.ads.zzfiv
                    public final Object zza(Object obj) {
                        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                        if (zzecpVar.zzf()) {
                            return null;
                        }
                        long j3 = jZzd;
                        zzbbs.zzaf.zza.C28319zza c28319zzaZzn = zzbbs.zzaf.zza.zzn();
                        c28319zzaZzn.zzP(j3);
                        byte[] bArrZzaV = c28319zzaZzn.zzbr().zzaV();
                        zzecw.zzf(sQLiteDatabase, false, false);
                        zzecw.zzc(sQLiteDatabase, j3, bArrZzaV);
                        return null;
                    }
                });
            }
        }
    }
}
