package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes10.dex */
public final class zzeuj implements zzevz {

    @Nullable
    private static String zza;
    private final zzges zzb;
    private final Context zzc;
    private final Set zzd;

    public zzeuj(zzges zzgesVar, Context context, Set set) {
        this.zzb = zzgesVar;
        this.zzc = context;
        this.zzd = set;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 27;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzeui
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
    
        if (r0.contains("banner") == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final /* synthetic */ zzeuk zzc() throws Exception {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfb)).booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfm)).booleanValue()) {
                Set set = this.zzd;
                if (!set.contains("rewarded")) {
                    if (!set.contains("interstitial")) {
                        if (!set.contains("native")) {
                        }
                    }
                }
            }
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbe.zzc().zza(zzbcn.zzfn)).booleanValue()) {
                return new zzeuk(com.google.android.gms.ads.internal.zzv.zzB().zzf(this.zzc));
            }
            if (zza == null) {
                zza = com.google.android.gms.ads.internal.zzv.zzB().zzf(this.zzc);
            }
            return new zzeuk(zza);
        }
        return new zzeuk(null);
    }
}
