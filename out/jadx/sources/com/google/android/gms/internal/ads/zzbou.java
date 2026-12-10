package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class zzbou implements zzgdp {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final ListenableFuture zzb;

    zzbou(ListenableFuture listenableFuture, String str, zzbob zzbobVar, zzboa zzboaVar) {
        this.zzb = listenableFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzgdp
    public final ListenableFuture zza(Object obj) throws Exception {
        return zzb(obj);
    }

    public final ListenableFuture zzb(final Object obj) {
        return zzgei.zzn(this.zzb, new zzgdp() { // from class: com.google.android.gms.internal.ads.zzbos
            @Override // com.google.android.gms.internal.ads.zzgdp
            public final ListenableFuture zza(Object obj2) {
                return this.zza.zzc(obj, (zzbnv) obj2);
            }
        }, zzcaj.zzf);
    }

    final /* synthetic */ ListenableFuture zzc(Object obj, zzbnv zzbnvVar) throws Exception {
        zzcao zzcaoVar = new zzcao();
        com.google.android.gms.ads.internal.zzv.zzq();
        String string = UUID.randomUUID().toString();
        zzbjq.zzo.zzc(string, new zzbot(this, zzcaoVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", string);
        jSONObject.put("args", (JSONObject) obj);
        zzbnvVar.zzl(this.zza, jSONObject);
        return zzcaoVar;
    }
}
