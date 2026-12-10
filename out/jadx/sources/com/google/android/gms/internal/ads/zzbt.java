package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbt {

    @Nullable
    public Object zza;

    @Nullable
    public Object zzb;
    public int zzc;
    public long zzd;
    public long zze;
    public boolean zzf;
    public zzb zzg = zzb.zza;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbt.class.equals(obj.getClass())) {
            zzbt zzbtVar = (zzbt) obj;
            if (Objects.equals(this.zza, zzbtVar.zza) && Objects.equals(this.zzb, zzbtVar.zzb) && this.zzc == zzbtVar.zzc && this.zzd == zzbtVar.zzd && this.zzf == zzbtVar.zzf && Objects.equals(this.zzg, zzbtVar.zzg)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.zza;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.zzb;
        int iHashCode2 = ((((iHashCode + 217) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.zzc;
        long j3 = this.zzd;
        return (((((iHashCode2 * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 961) + (this.zzf ? 1 : 0)) * 31) + this.zzg.hashCode();
    }

    public final int zza(int i3) {
        return this.zzg.zza(i3).zzb;
    }

    public final int zzb() {
        int i3 = this.zzg.zzb;
        return 0;
    }

    public final int zzc(long j3) {
        return -1;
    }

    public final int zzd(long j3) {
        this.zzg.zzb(-1);
        return -1;
    }

    public final int zze(int i3) {
        return this.zzg.zza(i3).zza(-1);
    }

    public final long zzf(int i3, int i4) {
        zza zzaVarZza = this.zzg.zza(i3);
        return zzaVarZza.zzb != -1 ? zzaVarZza.zzf[i4] : C16907C.TIME_UNSET;
    }

    public final long zzg(int i3) {
        long j3 = this.zzg.zza(i3).zza;
        return 0L;
    }

    public final long zzh() {
        long j3 = this.zzg.zzc;
        return 0L;
    }

    public final zzbt zzi(@Nullable Object obj, @Nullable Object obj2, int i3, long j3, long j4, zzb zzbVar, boolean z2) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = i3;
        this.zzd = j3;
        this.zze = 0L;
        this.zzg = zzbVar;
        this.zzf = z2;
        return this;
    }

    public final boolean zzj(int i3) {
        zzb();
        if (i3 != -1) {
            return false;
        }
        this.zzg.zzb(-1);
        return false;
    }

    public final boolean zzk(int i3) {
        boolean z2 = this.zzg.zza(i3).zzh;
        return false;
    }
}
