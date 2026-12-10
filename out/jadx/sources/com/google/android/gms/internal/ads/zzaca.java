package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
public final class zzaca {
    public static final zzaca zza = new zzaca(-3, C16907C.TIME_UNSET, -1);
    private final int zzb;
    private final long zzc;
    private final long zzd;

    private zzaca(int i3, long j3, long j4) {
        this.zzb = i3;
        this.zzc = j3;
        this.zzd = j4;
    }

    public static zzaca zzd(long j3, long j4) {
        return new zzaca(-1, j3, j4);
    }

    public static zzaca zze(long j3) {
        return new zzaca(0, C16907C.TIME_UNSET, j3);
    }

    public static zzaca zzf(long j3, long j4) {
        return new zzaca(-2, j3, j4);
    }
}
