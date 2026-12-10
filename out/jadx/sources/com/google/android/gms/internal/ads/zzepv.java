package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes14.dex */
public final class zzepv implements zzevz {
    private final zzges zza;
    private final VersionInfoParcel zzb;

    zzepv(VersionInfoParcel versionInfoParcel, zzges zzgesVar) {
        this.zzb = versionInfoParcel;
        this.zza = zzgesVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final int zza() {
        return 54;
    }

    @Override // com.google.android.gms.internal.ads.zzevz
    public final ListenableFuture zzb() {
        return this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzepu
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc();
            }
        });
    }

    final /* synthetic */ zzepw zzc() throws Exception {
        return zzepw.zzb(this.zzb);
    }
}
