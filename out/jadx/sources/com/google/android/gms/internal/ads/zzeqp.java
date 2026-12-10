package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;
import com.json.C12918ad;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class zzeqp implements zzevz {
    private final AtomicReference zza = new AtomicReference();
    private final AtomicReference zzb = new AtomicReference(Boolean.FALSE);
    private final Clock zzc;
    private final Executor zzd;
    private final zzevz zze;
    private final long zzf;
    private final zzdsm zzg;

    public zzeqp(zzevz zzevzVar, long j3, Clock clock, Executor executor, zzdsm zzdsmVar) {
        this.zzc = clock;
        this.zze = zzevzVar;
        this.zzf = j3;
        this.zzd = executor;
        this.zzg = zzdsmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return this.zze.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        zzeqo zzeqoVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlw)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlv)).booleanValue() && !((Boolean) this.zzb.getAndSet(Boolean.TRUE)).booleanValue()) {
                ScheduledExecutorService scheduledExecutorService = zzcaj.zzd;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzeqm
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzeqp zzeqpVar = this.zza;
                        zzeqpVar.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeqn
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzeqpVar.zzd();
                            }
                        });
                    }
                };
                long j3 = this.zzf;
                scheduledExecutorService.scheduleWithFixedDelay(runnable, j3, j3, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    zzeqoVar = (zzeqo) this.zza.get();
                    if (zzeqoVar == null) {
                        zzeqo zzeqoVar2 = new zzeqo(this.zze.zzb(), this.zzf, this.zzc);
                        this.zza.set(zzeqoVar2);
                        return zzeqoVar2.zza;
                    }
                    if (!((Boolean) this.zzb.get()).booleanValue() && zzeqoVar.zza()) {
                        ListenableFuture listenableFuture = zzeqoVar.zza;
                        zzevz zzevzVar = this.zze;
                        zzeqo zzeqoVar3 = new zzeqo(zzevzVar.zzb(), this.zzf, this.zzc);
                        this.zza.set(zzeqoVar3);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlx)).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzly)).booleanValue()) {
                                zzdsl zzdslVarZza = this.zzg.zza();
                                zzdslVarZza.zzb("action", "scs");
                                zzdslVarZza.zzb(C12918ad.f95408L0, String.valueOf(this.zze.zza()));
                                zzdslVarZza.zzf();
                            }
                            return listenableFuture;
                        }
                        zzeqoVar = zzeqoVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            zzeqoVar = (zzeqo) this.zza.get();
            if (zzeqoVar == null || zzeqoVar.zza()) {
                zzevz zzevzVar2 = this.zze;
                zzeqo zzeqoVar4 = new zzeqo(zzevzVar2.zzb(), this.zzf, this.zzc);
                this.zza.set(zzeqoVar4);
                zzeqoVar = zzeqoVar4;
            }
        }
        return zzeqoVar.zza;
    }

    final /* synthetic */ void zzd() {
        this.zza.set(new zzeqo(this.zze.zzb(), this.zzf, this.zzc));
    }
}
