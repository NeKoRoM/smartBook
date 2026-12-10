package com.google.android.gms.internal.ads;

import android.content.Context;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
final class zzzu implements zzbq {
    private final zzcf zza;

    public zzzu(zzcf zzcfVar) {
        this.zza = zzcfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbq
    public final zzbr zza(Context context, zzm zzmVar, zzp zzpVar, zzch zzchVar, Executor executor, List list, long j3) throws zzce {
        try {
            try {
                return ((zzbq) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(zzcf.class).newInstance(this.zza)).zza(context, zzmVar, zzpVar, zzchVar, executor, list, 0L);
            } catch (Exception e3) {
                e = e3;
                if (e instanceof zzce) {
                    throw ((zzce) e);
                }
                throw new zzce(e, C16907C.TIME_UNSET);
            }
        } catch (Exception e4) {
            e = e4;
        }
    }
}
