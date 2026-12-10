package com.google.android.gms.internal.mlkit_translate;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: loaded from: classes14.dex */
public final class zzvn {
    private static final GmsLogger zza = new GmsLogger("RemoteModelUtils", "");

    @WorkerThread
    public static zzox zza(RemoteModel remoteModel, SharedPrefManager sharedPrefManager, zzvc zzvcVar) {
        zzoz zzozVar;
        ModelType modelTypeZzb = zzvcVar.zzb();
        String strM87724a = remoteModel.m87724a();
        zzpd zzpdVar = new zzpd();
        zzoy zzoyVar = new zzoy();
        zzoyVar.zzc(remoteModel.mo87726c());
        zzoyVar.zzd(zzpa.CLOUD);
        if (strM87724a == null) {
            strM87724a = "";
        }
        zzoyVar.zza(strM87724a);
        int i3 = zzvm.zza[modelTypeZzb.ordinal()];
        if (i3 == 1) {
            zzozVar = zzoz.BASE_TRANSLATE;
        } else if (i3 != 2) {
            zzozVar = i3 != 3 ? zzoz.TYPE_UNKNOWN : zzoz.CUSTOM;
        } else {
            zzozVar = zzoz.BASE_DIGITAL_INK;
        }
        zzoyVar.zzb(zzozVar);
        zzpdVar.zzb(zzoyVar.zzg());
        zzpg zzpgVarZzc = zzpdVar.zzc();
        zzou zzouVar = new zzou();
        zzouVar.zzd(zzvcVar.zzc());
        zzouVar.zzc(zzvcVar.zzd());
        zzouVar.zzb(Long.valueOf(zzvcVar.zza()));
        zzouVar.zze(zzpgVarZzc);
        if (zzvcVar.zzg()) {
            long jM87784i = sharedPrefManager.m87784i(remoteModel);
            if (jM87784i == 0) {
                zza.m74624w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                long jM87785j = sharedPrefManager.m87785j(remoteModel);
                if (jM87785j == 0) {
                    jM87785j = SystemClock.elapsedRealtime();
                    sharedPrefManager.m87790o(remoteModel, jM87785j);
                }
                zzouVar.zzf(Long.valueOf(jM87785j - jM87784i));
            }
        }
        return zzouVar.zzh();
    }
}
