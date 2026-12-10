package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class zzdzj {
    private final zzges zza;
    private final zzdyn zzb;
    private final zzhfr zzc;
    private final zzfko zzd;
    private final Context zze;
    private final VersionInfoParcel zzf;

    public zzdzj(zzges zzgesVar, zzdyn zzdynVar, zzhfr zzhfrVar, zzfko zzfkoVar, Context context, VersionInfoParcel versionInfoParcel) {
        this.zza = zzgesVar;
        this.zzb = zzdynVar;
        this.zzc = zzhfrVar;
        this.zzd = zzfkoVar;
        this.zze = context;
        this.zzf = versionInfoParcel;
    }

    private final ListenableFuture zzh(final zzbvx zzbvxVar, zzdzi zzdziVar, final zzdzi zzdziVar2, final zzgdp zzgdpVar) {
        String str = zzbvxVar.zzd;
        com.google.android.gms.ads.internal.zzv.zzq();
        return (zzgdz) zzgei.zzf((zzgdz) zzgei.zzn((zzgdz) zzgei.zzn(zzgdz.zzu(com.google.android.gms.ads.internal.util.zzs.zzC(str) ? zzgei.zzg(new zzdyw(1)) : zzgei.zzf(zzdziVar.zza(zzbvxVar), ExecutionException.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdzh
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                Throwable cause = (ExecutionException) obj;
                if (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                return zzgei.zzg(cause);
            }
        }, this.zza)), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdzf
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzh(((zzdyx) obj).zzb());
            }
        }, this.zza), zzgdpVar, this.zza), zzdyw.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdzg
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return this.zza.zzc(zzdziVar2, zzbvxVar, zzgdpVar, (zzdyw) obj);
            }
        }, this.zza);
    }

    public final ListenableFuture zza(final zzbvx zzbvxVar) {
        zzgdp zzgdpVar = new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdzc
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                String str = new String(zzgce.zzb((InputStream) obj), StandardCharsets.UTF_8);
                zzbvx zzbvxVar2 = zzbvxVar;
                zzbvxVar2.zzj = str;
                return zzgei.zzh(zzbvxVar2);
            }
        };
        final zzdyn zzdynVar = this.zzb;
        Objects.requireNonNull(zzdynVar);
        return zzh(zzbvxVar, new zzdzi() { // from class: com.google.android.gms.internal.ads.zzdzd
            @Override // com.google.android.gms.internal.ads.zzdzi
            public final ListenableFuture zza(zzbvx zzbvxVar2) {
                return zzdynVar.zza(zzbvxVar2);
            }
        }, new zzdzi() { // from class: com.google.android.gms.internal.ads.zzdze
            @Override // com.google.android.gms.internal.ads.zzdzi
            public final ListenableFuture zza(zzbvx zzbvxVar2) {
                return this.zza.zzd(zzbvxVar2);
            }
        }, zzgdpVar);
    }

    public final ListenableFuture zzb(JSONObject jSONObject) {
        return (zzgdz) zzgei.zzn(zzgdz.zzu(zzgei.zzh(jSONObject)), com.google.android.gms.ads.internal.zzv.zzg().zza(this.zze, this.zzf, this.zzd).zza("AFMA_getAdDictionary", zzbof.zza, new zzboa() { // from class: com.google.android.gms.internal.ads.zzdyy
            @Override // com.google.android.gms.internal.ads.zzboa
            public final Object zza(JSONObject jSONObject2) {
                return new zzbvz(jSONObject2);
            }
        }), this.zza);
    }

    final /* synthetic */ ListenableFuture zzc(zzdzi zzdziVar, zzbvx zzbvxVar, zzgdp zzgdpVar, zzdyw zzdywVar) throws Exception {
        return zzgei.zzn(zzdziVar.zza(zzbvxVar), zzgdpVar, this.zza);
    }

    final /* synthetic */ ListenableFuture zzd(zzbvx zzbvxVar) {
        return ((zzebg) this.zzc.zzb()).zzb(zzbvxVar, Binder.getCallingUid());
    }

    final /* synthetic */ ListenableFuture zze(zzbvx zzbvxVar) {
        return this.zzb.zzd(zzbvxVar.zzh);
    }

    final /* synthetic */ ListenableFuture zzf(zzbvx zzbvxVar) {
        return ((zzebg) this.zzc.zzb()).zzj(zzbvxVar.zzh);
    }

    public final ListenableFuture zzg(zzbvx zzbvxVar) {
        return zzh(zzbvxVar, new zzdzi() { // from class: com.google.android.gms.internal.ads.zzdza
            @Override // com.google.android.gms.internal.ads.zzdzi
            public final ListenableFuture zza(zzbvx zzbvxVar2) {
                return this.zza.zze(zzbvxVar2);
            }
        }, new zzdzi() { // from class: com.google.android.gms.internal.ads.zzdzb
            @Override // com.google.android.gms.internal.ads.zzdzi
            public final ListenableFuture zza(zzbvx zzbvxVar2) {
                return this.zza.zzf(zzbvxVar2);
            }
        }, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdyz
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzh(null);
            }
        });
    }
}
