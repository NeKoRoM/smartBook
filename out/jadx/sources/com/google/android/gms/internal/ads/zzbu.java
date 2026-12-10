package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Objects;

/* JADX INFO: loaded from: classes11.dex */
public final class zzbu {
    public static final Object zza = new Object();
    private static final zzaw zzp;

    @Nullable
    @Deprecated
    public Object zzc;
    public long zze;
    public long zzf;
    public long zzg;
    public boolean zzh;
    public boolean zzi;

    @Nullable
    public zzaq zzj;
    public boolean zzk;
    public long zzl;
    public long zzm;
    public int zzn;
    public int zzo;
    public Object zzb = zza;
    public zzaw zzd = zzp;

    static {
        zzak zzakVar = new zzak();
        zzakVar.zza("androidx.media3.common.Timeline");
        zzakVar.zzb(Uri.EMPTY);
        zzp = zzakVar.zzc();
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbu.class.equals(obj.getClass())) {
            zzbu zzbuVar = (zzbu) obj;
            if (Objects.equals(this.zzb, zzbuVar.zzb) && Objects.equals(this.zzd, zzbuVar.zzd) && Objects.equals(this.zzj, zzbuVar.zzj) && this.zze == zzbuVar.zze && this.zzf == zzbuVar.zzf && this.zzg == zzbuVar.zzg && this.zzh == zzbuVar.zzh && this.zzi == zzbuVar.zzi && this.zzk == zzbuVar.zzk && this.zzm == zzbuVar.zzm && this.zzn == zzbuVar.zzn && this.zzo == zzbuVar.zzo) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.zzb.hashCode() + 217) * 31) + this.zzd.hashCode();
        zzaq zzaqVar = this.zzj;
        int iHashCode2 = ((iHashCode * 961) + (zzaqVar == null ? 0 : zzaqVar.hashCode())) * 31;
        long j3 = this.zze;
        int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.zzf;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.zzg;
        int i5 = ((((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.zzh ? 1 : 0)) * 31) + (this.zzi ? 1 : 0)) * 31) + (this.zzk ? 1 : 0);
        long j6 = this.zzm;
        return ((((((i5 * 961) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.zzn) * 31) + this.zzo) * 31;
    }

    public final zzbu zza(Object obj, @Nullable zzaw zzawVar, @Nullable Object obj2, long j3, long j4, long j5, boolean z2, boolean z3, @Nullable zzaq zzaqVar, long j6, long j7, int i3, int i4, long j8) {
        this.zzb = obj;
        this.zzd = zzawVar == null ? zzp : zzawVar;
        this.zzc = null;
        this.zze = C16907C.TIME_UNSET;
        this.zzf = C16907C.TIME_UNSET;
        this.zzg = C16907C.TIME_UNSET;
        this.zzh = z2;
        this.zzi = z3;
        this.zzj = zzaqVar;
        this.zzl = 0L;
        this.zzm = j7;
        this.zzn = 0;
        this.zzo = 0;
        this.zzk = false;
        return this;
    }

    public final boolean zzb() {
        return this.zzj != null;
    }
}
