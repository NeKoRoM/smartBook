package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes12.dex */
public final class zzblo implements zzapi {
    private volatile zzblb zza;
    private final Context zzb;

    public zzblo(Context context) {
        this.zzb = context;
    }

    static /* bridge */ /* synthetic */ void zzc(zzblo zzbloVar) {
        if (zzbloVar.zza == null) {
            return;
        }
        zzbloVar.zza.disconnect();
        Binder.flushPendingCommands();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzapi
    @Nullable
    public final zzapl zza(zzapp zzappVar) throws zzapy {
        Parcelable.Creator<zzblc> creator = zzblc.CREATOR;
        Map mapZzl = zzappVar.zzl();
        int size = mapZzl.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i3 = 0;
        int i4 = 0;
        for (Map.Entry entry : mapZzl.entrySet()) {
            strArr[i4] = (String) entry.getKey();
            strArr2[i4] = (String) entry.getValue();
            i4++;
        }
        zzblc zzblcVar = new zzblc(zzappVar.zzk(), strArr, strArr2);
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime();
        try {
            zzcao zzcaoVar = new zzcao();
            this.zza = new zzblb(this.zzb, com.google.android.gms.ads.internal.zzv.zzu().zzb(), new zzblm(this, zzcaoVar), new zzbln(this, zzcaoVar));
            this.zza.checkAvailabilityAndConnect();
            zzblk zzblkVar = new zzblk(this, zzblcVar);
            zzges zzgesVar = zzcaj.zza;
            ListenableFuture listenableFutureZzo = zzgei.zzo(zzgei.zzn(zzcaoVar, zzblkVar, zzgesVar), ((Integer) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzex)).intValue(), TimeUnit.MILLISECONDS, zzcaj.zzd);
            listenableFutureZzo.addListener(new zzbll(this), zzgesVar);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) listenableFutureZzo.get();
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime) + "ms");
            zzble zzbleVar = (zzble) new zzbvv(parcelFileDescriptor).zza(zzble.CREATOR);
            if (zzbleVar == null) {
                return null;
            }
            if (zzbleVar.zza) {
                throw new zzapy(zzbleVar.zzb);
            }
            if (zzbleVar.zze.length != zzbleVar.zzf.length) {
                return null;
            }
            HashMap map = new HashMap();
            while (true) {
                String[] strArr3 = zzbleVar.zze;
                if (i3 >= strArr3.length) {
                    return new zzapl(zzbleVar.zzc, zzbleVar.zzd, map, zzbleVar.zzg, zzbleVar.zzh);
                }
                map.put(strArr3[i3], zzbleVar.zzf[i3]);
                i3++;
            }
        } catch (InterruptedException | ExecutionException unused) {
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime) + "ms");
            return null;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.util.zze.zza("Http assets remote cache took " + (com.google.android.gms.ads.internal.zzv.zzC().elapsedRealtime() - jElapsedRealtime) + "ms");
            throw th;
        }
    }
}
