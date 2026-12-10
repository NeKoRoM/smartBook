package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes11.dex */
public final class zzfkk {
    public static void zza(ListenableFuture listenableFuture, zzfkl zzfklVar, zzfka zzfkaVar) {
        zzg(listenableFuture, zzfklVar, zzfkaVar, false);
    }

    public static void zzb(ListenableFuture listenableFuture, zzfkl zzfklVar, zzfka zzfkaVar) {
        zzg(listenableFuture, zzfklVar, zzfkaVar, true);
    }

    public static void zzc(ListenableFuture listenableFuture, zzfkl zzfklVar, zzfka zzfkaVar) {
        if (((Boolean) zzbeg.zzc.zze()).booleanValue()) {
            zzgei.zzr(zzgdz.zzu(listenableFuture), new zzfkj(zzfklVar, zzfkaVar), zzcaj.zzf);
        }
    }

    public static void zzd(ListenableFuture listenableFuture, zzfka zzfkaVar) {
        if (((Boolean) zzbeg.zzc.zze()).booleanValue()) {
            zzgei.zzr(zzgdz.zzu(listenableFuture), new zzfkh(zzfkaVar), zzcaj.zzf);
        }
    }

    public static boolean zze(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzit), str);
    }

    public static int zzf(zzffo zzffoVar) {
        int iZzf = com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzf(zzffoVar) - 1;
        return (iZzf == 0 || iZzf == 1) ? 7 : 23;
    }

    private static void zzg(ListenableFuture listenableFuture, zzfkl zzfklVar, zzfka zzfkaVar, boolean z2) {
        if (((Boolean) zzbeg.zzc.zze()).booleanValue()) {
            zzgei.zzr(zzgdz.zzu(listenableFuture), new zzfki(zzfklVar, zzfkaVar, z2), zzcaj.zzf);
        }
    }
}
