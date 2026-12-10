package com.google.android.gms.internal.mlkit_common;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: loaded from: classes14.dex */
public final class zzst {
    private static final GmsLogger zza = new GmsLogger("RemoteModelUtils", "");

    @WorkerThread
    public static zznc zza(RemoteModel remoteModel, SharedPrefManager sharedPrefManager, zzsj zzsjVar) {
        zzne zzneVar;
        ModelType modelTypeZzb = zzsjVar.zzb();
        String strM87724a = remoteModel.m87724a();
        zzni zzniVar = new zzni();
        zznd zzndVar = new zznd();
        zzndVar.zzc(remoteModel.mo87726c());
        zzndVar.zzd(zznf.CLOUD);
        zzndVar.zza(zzu.zzb(strM87724a));
        int iOrdinal = modelTypeZzb.ordinal();
        if (iOrdinal == 2) {
            zzneVar = zzne.BASE_TRANSLATE;
        } else if (iOrdinal != 4) {
            zzneVar = iOrdinal != 5 ? zzne.TYPE_UNKNOWN : zzne.BASE_DIGITAL_INK;
        } else {
            zzneVar = zzne.CUSTOM;
        }
        zzndVar.zzb(zzneVar);
        zzniVar.zzb(zzndVar.zzg());
        zznl zznlVarZzc = zzniVar.zzc();
        zzmz zzmzVar = new zzmz();
        zzmzVar.zzd(zzsjVar.zzc());
        zzmzVar.zzc(zzsjVar.zzd());
        zzmzVar.zzb(Long.valueOf(zzsjVar.zza()));
        zzmzVar.zzf(zznlVarZzc);
        if (zzsjVar.zzg()) {
            long jM87784i = sharedPrefManager.m87784i(remoteModel);
            if (jM87784i == 0) {
                zza.m74624w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                long jM87785j = sharedPrefManager.m87785j(remoteModel);
                if (jM87785j == 0) {
                    jM87785j = SystemClock.elapsedRealtime();
                    sharedPrefManager.m87790o(remoteModel, jM87785j);
                }
                zzmzVar.zzg(Long.valueOf(jM87785j - jM87784i));
            }
        }
        if (zzsjVar.zzf()) {
            long jM87784i2 = sharedPrefManager.m87784i(remoteModel);
            if (jM87784i2 == 0) {
                zza.m74624w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                zzmzVar.zze(Long.valueOf(SystemClock.elapsedRealtime() - jM87784i2));
            }
        }
        return zzmzVar.zzi();
    }
}
