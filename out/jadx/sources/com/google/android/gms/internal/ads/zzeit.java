package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.MobileAds;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class zzeit implements zzgee {
    final /* synthetic */ long zza;
    final /* synthetic */ zzfew zzb;
    final /* synthetic */ zzfet zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzfln zze;
    final /* synthetic */ zzfff zzf;
    final /* synthetic */ zzeiv zzg;

    zzeit(zzeiv zzeivVar, long j3, zzfew zzfewVar, zzfet zzfetVar, String str, zzfln zzflnVar, zzfff zzfffVar) {
        this.zza = j3;
        this.zzb = zzfewVar;
        this.zzc = zzfetVar;
        this.zzd = str;
        this.zze = zzflnVar;
        this.zzf = zzfffVar;
        this.zzg = zzeivVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0072 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:40:0x0086, B:41:0x008e, B:43:0x00a0, B:44:0x00b5, B:46:0x00bd, B:48:0x00bf, B:56:0x00fd, B:57:0x0108, B:51:0x00e2, B:53:0x00e6, B:55:0x00f0), top: B:61:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:40:0x0086, B:41:0x008e, B:43:0x00a0, B:44:0x00b5, B:46:0x00bd, B:48:0x00bf, B:56:0x00fd, B:57:0x0108, B:51:0x00e2, B:53:0x00e6, B:55:0x00f0), top: B:61:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:40:0x0086, B:41:0x008e, B:43:0x00a0, B:44:0x00b5, B:46:0x00bd, B:48:0x00bf, B:56:0x00fd, B:57:0x0108, B:51:0x00e2, B:53:0x00e6, B:55:0x00f0), top: B:61:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd A[Catch: all -> 0x0083, DONT_GENERATE, TryCatch #0 {all -> 0x0083, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:40:0x0086, B:41:0x008e, B:43:0x00a0, B:44:0x00b5, B:46:0x00bd, B:48:0x00bf, B:56:0x00fd, B:57:0x0108, B:51:0x00e2, B:53:0x00e6, B:55:0x00f0), top: B:61:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:32:0x006a, B:34:0x0072, B:36:0x007e, B:40:0x0086, B:41:0x008e, B:43:0x00a0, B:44:0x00b5, B:46:0x00bd, B:48:0x00bf, B:56:0x00fd, B:57:0x0108, B:51:0x00e2, B:53:0x00e6, B:55:0x00f0), top: B:61:0x006a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x006a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        Integer numValueOf;
        int i3;
        com.google.android.gms.ads.internal.client.zze zzeVarZzb;
        zzeiv zzeivVar;
        zzeiv zzeivVar2;
        com.google.android.gms.ads.internal.client.zze zzeVarZza;
        int i4;
        com.google.android.gms.ads.internal.client.zze zzeVar;
        long jElapsedRealtime = this.zzg.zza.elapsedRealtime() - this.zza;
        if (!(th instanceof TimeoutException)) {
            if (th instanceof zzeid) {
                numValueOf = null;
                i3 = 3;
            } else if (th instanceof CancellationException) {
                i3 = 4;
            } else if (th instanceof zzffv) {
                i3 = 5;
            } else {
                if (th instanceof zzdwn) {
                    int i5 = zzfgq.zza(th).zza == 3 ? 1 : 6;
                    numValueOf = (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbI)).booleanValue() && (th instanceof zzeff) && (zzeVarZzb = ((zzeff) th).zzb()) != null) ? Integer.valueOf(zzeVarZzb.zza) : null;
                    i3 = i5;
                } else {
                    numValueOf = null;
                    i3 = 6;
                }
            }
            synchronized (this.zzg) {
                try {
                    zzeivVar = this.zzg;
                    if (zzeivVar.zze) {
                        zzeivVar.zzb.zza(this.zzb, this.zzc, i3, th instanceof zzeff ? (zzeff) th : null, jElapsedRealtime);
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhY)).booleanValue()) {
                        zzflr zzflrVar = this.zzg.zzc;
                        zzfln zzflnVar = this.zze;
                        zzfff zzfffVar = this.zzf;
                        zzfet zzfetVar = this.zzc;
                        zzflrVar.zzd(zzflnVar.zzc(zzfffVar, zzfetVar, zzfetVar.zzn));
                    }
                    zzeivVar2 = this.zzg;
                    if (zzeivVar2.zzg) {
                        return;
                    }
                    LinkedHashMap linkedHashMap = zzeivVar2.zzd;
                    zzfet zzfetVar2 = this.zzc;
                    linkedHashMap.put(zzfetVar2, new zzeiu(this.zzd, zzfetVar2.zzaf, i3, jElapsedRealtime, numValueOf));
                    zzeVarZza = zzfgq.zza(th);
                    i4 = zzeVarZza.zza;
                    if ((i4 != 3 || i4 == 0) && (zzeVar = zzeVarZza.zzd) != null && !zzeVar.zzc.equals(MobileAds.ERROR_DOMAIN)) {
                    }
                    this.zzg.zzf.zzf(this.zzc, jElapsedRealtime, zzeVarZza);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        i3 = 2;
        numValueOf = null;
        synchronized (this.zzg) {
            zzeivVar = this.zzg;
            if (zzeivVar.zze) {
                zzeivVar.zzb.zza(this.zzb, this.zzc, i3, th instanceof zzeff ? (zzeff) th : null, jElapsedRealtime);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzhY)).booleanValue()) {
                zzflr zzflrVar2 = this.zzg.zzc;
                zzfln zzflnVar2 = this.zze;
                zzfff zzfffVar2 = this.zzf;
                zzfet zzfetVar3 = this.zzc;
                zzflrVar2.zzd(zzflnVar2.zzc(zzfffVar2, zzfetVar3, zzfetVar3.zzn));
            }
            zzeivVar2 = this.zzg;
            if (zzeivVar2.zzg) {
                return;
            }
            LinkedHashMap linkedHashMap2 = zzeivVar2.zzd;
            zzfet zzfetVar4 = this.zzc;
            linkedHashMap2.put(zzfetVar4, new zzeiu(this.zzd, zzfetVar4.zzaf, i3, jElapsedRealtime, numValueOf));
            zzeVarZza = zzfgq.zza(th);
            i4 = zzeVarZza.zza;
            zzeVarZza = i4 != 3 ? zzfgq.zza(new zzeff(13, zzeVarZza.zzd)) : zzfgq.zza(new zzeff(13, zzeVarZza.zzd));
            this.zzg.zzf.zzf(this.zzc, jElapsedRealtime, zzeVarZza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zzb(Object obj) {
        long jElapsedRealtime = this.zzg.zza.elapsedRealtime() - this.zza;
        synchronized (this.zzg) {
            try {
                zzeiv zzeivVar = this.zzg;
                if (zzeivVar.zze) {
                    zzeivVar.zzb.zza(this.zzb, this.zzc, 0, null, jElapsedRealtime);
                }
                zzeiv zzeivVar2 = this.zzg;
                if (zzeivVar2.zzg) {
                    return;
                }
                if (zzeivVar2.zzq(this.zzc)) {
                    ((zzeiu) this.zzg.zzd.get(this.zzc)).zzd = jElapsedRealtime;
                } else {
                    LinkedHashMap linkedHashMap = this.zzg.zzd;
                    zzfet zzfetVar = this.zzc;
                    linkedHashMap.put(zzfetVar, new zzeiu(this.zzd, zzfetVar.zzaf, 0, jElapsedRealtime, null));
                }
                this.zzg.zzf.zzg(this.zzc, jElapsedRealtime, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
