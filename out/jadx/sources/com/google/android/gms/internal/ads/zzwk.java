package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes8.dex */
public final class zzwk extends zzbv {
    private static final Object zzb = new Object();
    private final long zzc;
    private final long zzd;
    private final boolean zze;

    @Nullable
    private final zzaw zzf;

    @Nullable
    private final zzaq zzg;

    static {
        zzak zzakVar = new zzak();
        zzakVar.zza("SinglePeriodTimeline");
        zzakVar.zzb(Uri.EMPTY);
        zzakVar.zzc();
    }

    public zzwk(long j3, long j4, long j5, long j6, long j7, long j8, long j9, boolean z2, boolean z3, boolean z4, @Nullable Object obj, zzaw zzawVar, @Nullable zzaq zzaqVar) {
        this.zzc = j6;
        this.zzd = j7;
        this.zze = z2;
        zzawVar.getClass();
        this.zzf = zzawVar;
        this.zzg = zzaqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zza(Object obj) {
        return zzb.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final zzbt zzd(int i3, zzbt zzbtVar, boolean z2) {
        zzdb.zza(i3, 0, 1);
        zzbtVar.zzi(null, z2 ? zzb : null, 0, this.zzc, 0L, zzb.zza, false);
        return zzbtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final zzbu zze(int i3, zzbu zzbuVar, long j3) {
        zzdb.zza(i3, 0, 1);
        Object obj = zzbu.zza;
        zzaw zzawVar = this.zzf;
        long j4 = this.zzd;
        zzbuVar.zza(obj, zzawVar, null, C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET, this.zze, false, this.zzg, 0L, j4, 0, 0, 0L);
        return zzbuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbv
    public final Object zzf(int i3) {
        zzdb.zza(i3, 0, 1);
        return zzb;
    }
}
