package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final class zzevk implements zzevz {
    private final zzbyv zza;
    private final zzges zzb;
    private final Context zzc;

    public zzevk(zzbyv zzbyvVar, zzges zzgesVar, Context context) {
        this.zza = zzbyvVar;
        this.zzb = zzgesVar;
        this.zzc = context;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 34;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzevj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    final /* synthetic */ zzevl zzc() throws Exception {
        if (!this.zza.zzp(this.zzc)) {
            return new zzevl(null, null, null, null, null);
        }
        String strZzd = this.zza.zzd(this.zzc);
        String str = strZzd == null ? "" : strZzd;
        String strZzb = this.zza.zzb(this.zzc);
        String str2 = strZzb == null ? "" : strZzb;
        String strZza = this.zza.zza(this.zzc);
        String str3 = strZza == null ? "" : strZza;
        Long l2 = null;
        String str4 = true != this.zza.zzp(this.zzc) ? null : "fa";
        if ("TIME_OUT".equals(str2)) {
            l2 = (Long) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzaq);
        }
        return new zzevl(str, str2, str3, str4 == null ? "" : str4, l2);
    }
}
