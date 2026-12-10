package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class zzewz implements zzevz {
    private final Context zza;
    private final ScheduledExecutorService zzb;
    private final Executor zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;
    private final zzbzq zzg;

    zzewz(zzbzq zzbzqVar, Context context, ScheduledExecutorService scheduledExecutorService, Executor executor, int i3, boolean z2, boolean z3) {
        this.zzg = zzbzqVar;
        this.zza = context;
        this.zzb = scheduledExecutorService;
        this.zzc = executor;
        this.zzd = i3;
        this.zze = z2;
        this.zzf = z3;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 40;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbb)).booleanValue()) {
            return zzgei.zzg(new Exception("Did not ad Ad ID into query param."));
        }
        return (zzgdz) zzgei.zze((zzgdz) zzgei.zzo((zzgdz) zzgei.zzm(zzgdz.zzu(this.zzg.zza(this.zza, this.zzd)), new zzfwh() { // from class: com.google.android.gms.internal.ads.zzewx
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return this.zza.zzc((AdvertisingIdClient.Info) obj);
            }
        }, this.zzc), ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzbc)).longValue(), TimeUnit.MILLISECONDS, this.zzb), Throwable.class, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzewy
            @Override // com.google.android.gms.internal.ads.zzfwh
            public final Object apply(Object obj) {
                return this.zza.zzd((Throwable) obj);
            }
        }, this.zzc);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    final /* synthetic */ zzexa zzc(AdvertisingIdClient.Info info) {
        zzfth zzfthVar = new zzfth();
        if (!this.zze) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdi)).booleanValue()) {
                zzftl zzftlVarZzj = zzftl.zzj(this.zza);
                Objects.requireNonNull(info);
                String id = info.getId();
                Objects.requireNonNull(id);
                zzfthVar = zzftlVarZzj.zzi(id, this.zza.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdo)).longValue(), this.zzf);
            } else if (this.zze) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdj)).booleanValue()) {
                    try {
                        zzftl zzftlVarZzj2 = zzftl.zzj(this.zza);
                        Objects.requireNonNull(info);
                        String id2 = info.getId();
                        Objects.requireNonNull(id2);
                        zzfthVar = zzftlVarZzj2.zzi(id2, this.zza.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdo)).longValue(), this.zzf);
                    } catch (IOException | IllegalArgumentException e3) {
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "AdIdInfoSignalSource.getPaidV1");
                        zzfthVar = new zzfth();
                    }
                }
            }
        } else if (this.zze) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdj)).booleanValue()) {
                zzftl zzftlVarZzj3 = zzftl.zzj(this.zza);
                Objects.requireNonNull(info);
                String id3 = info.getId();
                Objects.requireNonNull(id3);
                zzfthVar = zzftlVarZzj3.zzi(id3, this.zza.getPackageName(), ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzdo)).longValue(), this.zzf);
            }
        }
        return new zzexa(info, null, zzfthVar);
    }

    final /* synthetic */ zzexa zzd(Throwable th) {
        com.google.android.gms.ads.internal.client.zzbc.zzb();
        ContentResolver contentResolver = this.zza.getContentResolver();
        return new zzexa(null, contentResolver == null ? null : Settings.Secure.getString(contentResolver, "android_id"), new zzfth());
    }
}
