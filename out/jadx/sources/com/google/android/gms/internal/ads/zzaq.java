package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
public final class zzaq {
    public final long zza = C16907C.TIME_UNSET;
    public final long zzb = C16907C.TIME_UNSET;
    public final long zzc = C16907C.TIME_UNSET;
    public final float zzd = -3.4028235E38f;
    public final float zze = -3.4028235E38f;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    /* synthetic */ zzaq(zzap zzapVar, zzav zzavVar) {
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaq)) {
            return false;
        }
        long j3 = ((zzaq) obj).zza;
        return true;
    }

    public final int hashCode() {
        int i3 = (int) (-9223372034707292159L);
        return (((((((i3 * 31) + i3) * 31) + i3) * 31) + Float.floatToIntBits(-3.4028235E38f)) * 31) + Float.floatToIntBits(-3.4028235E38f);
    }
}
