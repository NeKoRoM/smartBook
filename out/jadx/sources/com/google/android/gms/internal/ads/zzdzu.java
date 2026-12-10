package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zzdzu {
    private final zzges zza;
    private final zzges zzb;
    private final zzeam zzc;

    zzdzu(zzges zzgesVar, zzges zzgesVar2, zzeam zzeamVar) {
        this.zza = zzgesVar;
        this.zzb = zzgesVar2;
        this.zzc = zzeamVar;
    }

    final /* synthetic */ ListenableFuture zza(zzbuv zzbuvVar) throws Exception {
        return this.zzc.zza(zzbuvVar, ((Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzlj)).longValue());
    }

    public final ListenableFuture zzb(final zzbuv zzbuvVar) {
        String str = zzbuvVar.zzb;
        com.google.android.gms.ads.internal.zzv.zzq();
        return (zzgdz) zzgei.zzn((zzgdz) zzgei.zzf(zzgdz.zzu(com.google.android.gms.ads.internal.util.zzs.zzC(str) ? zzgei.zzg(new zzdyw(1, "Ads signal service force local")) : zzgei.zzf(zzgei.zzk(new zzgdo() { // from class: com.google.android.gms.internal.ads.zzdzq
            @Override // com.google.android.gms.internal.ads.zzgdo
            public final ListenableFuture zza() {
                return this.zza.zza(zzbuvVar);
            }
        }, this.zza), ExecutionException.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdzr
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                Throwable cause = (ExecutionException) obj;
                if (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                return zzgei.zzg(cause);
            }
        }, this.zzb)), zzdyw.class, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdzs
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                return zzgei.zzh(null);
            }
        }, this.zzb), new zzgdp() { // from class: com.google.android.gms.internal.ads.zzdzt
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj) {
                InputStream inputStream = (InputStream) obj;
                JSONObject jSONObject = new JSONObject();
                if (inputStream == null) {
                    return zzgei.zzh(jSONObject);
                }
                try {
                    com.google.android.gms.ads.internal.zzv.zzq();
                    jSONObject = new JSONObject(com.google.android.gms.ads.internal.util.zzs.zzN(new InputStreamReader(inputStream)));
                } catch (IOException | JSONException e3) {
                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "AdsServiceSignalTask.startAdsServiceSignalTask");
                }
                return zzgei.zzh(jSONObject);
            }
        }, this.zzb);
    }
}
