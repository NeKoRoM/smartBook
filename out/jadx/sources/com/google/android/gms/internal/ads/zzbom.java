package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes11.dex */
@ParametersAreNonnullByDefault
public final class zzbom implements zzbny {
    private final zzboa zza;
    private final zzbob zzb;
    private final zzbnu zzc;
    private final String zzd;

    zzbom(zzbnu zzbnuVar, String str, zzbob zzbobVar, zzboa zzboaVar) {
        this.zzc = zzbnuVar;
        this.zzd = str;
        this.zzb = zzbobVar;
        this.zza = zzboaVar;
    }

    static /* bridge */ /* synthetic */ void zzd(zzbom zzbomVar, zzbno zzbnoVar, zzbnv zzbnvVar, Object obj, zzcao zzcaoVar) {
        try {
            com.google.android.gms.ads.internal.zzv.zzq();
            String string = UUID.randomUUID().toString();
            zzbjq.zzo.zzc(string, new zzbol(zzbomVar, zzbnoVar, zzcaoVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", string);
            jSONObject.put("args", zzbomVar.zzb.zzb(obj));
            zzbnvVar.zzl(zzbomVar.zzd, jSONObject);
        } catch (Exception e3) {
            try {
                zzcaoVar.zzd(e3);
                com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to invokeJavascript", e3);
            } finally {
                zzbnoVar.zzb();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgdp
    public final ListenableFuture zza(@Nullable Object obj) throws Exception {
        return zzb(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzbny
    public final ListenableFuture zzb(Object obj) {
        zzcao zzcaoVar = new zzcao();
        zzbno zzbnoVarZzb = this.zzc.zzb(null);
        com.google.android.gms.ads.internal.util.zze.zza("callJs > getEngine: Promise created");
        zzbnoVarZzb.zzj(new zzboj(this, zzbnoVarZzb, obj, zzcaoVar), new zzbok(this, zzcaoVar, zzbnoVarZzb));
        return zzcaoVar;
    }
}
