package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
final class zzst {
    @DoNotInline
    public static void zza(zzsk zzskVar, zzoj zzojVar) {
        LogSessionId logSessionIdZza = zzojVar.zza();
        if (logSessionIdZza.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        zzskVar.zzb.setString("log-session-id", logSessionIdZza.getStringId());
    }
}
