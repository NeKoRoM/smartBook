package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzbv {
    public static final zzbv zza = new zzbs();

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    protected zzbv() {
    }

    public final boolean equals(@Nullable Object obj) {
        int iZzh;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzbv)) {
            return false;
        }
        zzbv zzbvVar = (zzbv) obj;
        if (zzbvVar.zzc() == zzc() && zzbvVar.zzb() == zzb()) {
            zzbu zzbuVar = new zzbu();
            zzbt zzbtVar = new zzbt();
            zzbu zzbuVar2 = new zzbu();
            zzbt zzbtVar2 = new zzbt();
            for (int i3 = 0; i3 < zzc(); i3++) {
                if (!zze(i3, zzbuVar, 0L).equals(zzbvVar.zze(i3, zzbuVar2, 0L))) {
                    return false;
                }
            }
            for (int i4 = 0; i4 < zzb(); i4++) {
                if (!zzd(i4, zzbtVar, true).equals(zzbvVar.zzd(i4, zzbtVar2, true))) {
                    return false;
                }
            }
            int iZzg = zzg(true);
            if (iZzg == zzbvVar.zzg(true) && (iZzh = zzh(true)) == zzbvVar.zzh(true)) {
                while (iZzg != iZzh) {
                    int iZzj = zzj(iZzg, 0, true);
                    if (iZzj != zzbvVar.zzj(iZzg, 0, true)) {
                        return false;
                    }
                    iZzg = iZzj;
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        zzbu zzbuVar = new zzbu();
        zzbt zzbtVar = new zzbt();
        int iZzc = zzc() + 217;
        int i4 = 0;
        while (true) {
            i3 = iZzc * 31;
            if (i4 >= zzc()) {
                break;
            }
            iZzc = i3 + zze(i4, zzbuVar, 0L).hashCode();
            i4++;
        }
        int iZzb = i3 + zzb();
        for (int i5 = 0; i5 < zzb(); i5++) {
            iZzb = (iZzb * 31) + zzd(i5, zzbtVar, true).hashCode();
        }
        int iZzg = zzg(true);
        while (iZzg != -1) {
            iZzb = (iZzb * 31) + iZzg;
            iZzg = zzj(iZzg, 0, true);
        }
        return iZzb;
    }

    public abstract int zza(Object obj);

    public abstract int zzb();

    public abstract int zzc();

    public abstract zzbt zzd(int i3, zzbt zzbtVar, boolean z2);

    public abstract zzbu zze(int i3, zzbu zzbuVar, long j3);

    public abstract Object zzf(int i3);

    public int zzg(boolean z2) {
        return zzo() ? -1 : 0;
    }

    public int zzh(boolean z2) {
        if (zzo()) {
            return -1;
        }
        return zzc() - 1;
    }

    public final int zzi(int i3, zzbt zzbtVar, zzbu zzbuVar, int i4, boolean z2) {
        int i5 = zzd(i3, zzbtVar, false).zzc;
        if (zze(i5, zzbuVar, 0L).zzo != i3) {
            return i3 + 1;
        }
        int iZzj = zzj(i5, i4, z2);
        if (iZzj == -1) {
            return -1;
        }
        return zze(iZzj, zzbuVar, 0L).zzn;
    }

    public int zzj(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == zzh(z2)) {
                return -1;
            }
            return i3 + 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == zzh(z2) ? zzg(z2) : i3 + 1;
        }
        throw new IllegalStateException();
    }

    public int zzk(int i3, int i4, boolean z2) {
        if (i3 == zzg(false)) {
            return -1;
        }
        return i3 - 1;
    }

    public final Pair zzl(zzbu zzbuVar, zzbt zzbtVar, int i3, long j3) {
        Pair pairZzm = zzm(zzbuVar, zzbtVar, i3, j3, 0L);
        pairZzm.getClass();
        return pairZzm;
    }

    @Nullable
    public final Pair zzm(zzbu zzbuVar, zzbt zzbtVar, int i3, long j3, long j4) {
        zzdb.zza(i3, 0, zzc());
        zze(i3, zzbuVar, j4);
        if (j3 == C16907C.TIME_UNSET) {
            long j5 = zzbuVar.zzl;
            j3 = 0;
        }
        int i4 = zzbuVar.zzn;
        zzd(i4, zzbtVar, false);
        while (i4 < zzbuVar.zzo) {
            long j6 = zzbtVar.zze;
            if (j3 == 0) {
                break;
            }
            int i5 = i4 + 1;
            long j7 = zzd(i5, zzbtVar, false).zze;
            if (j3 < 0) {
                break;
            }
            i4 = i5;
        }
        zzd(i4, zzbtVar, true);
        long j8 = zzbtVar.zze;
        long j9 = zzbtVar.zzd;
        if (j9 != C16907C.TIME_UNSET) {
            j3 = Math.min(j3, j9 - 1);
        }
        long jMax = Math.max(0L, j3);
        Object obj = zzbtVar.zzb;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public zzbt zzn(Object obj, zzbt zzbtVar) {
        return zzd(zza(obj), zzbtVar, true);
    }

    public final boolean zzo() {
        return zzc() == 0;
    }
}
