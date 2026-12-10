package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class zza {
    public static final /* synthetic */ int zzi = 0;
    public final long zza;
    public final int zzb;

    @Deprecated
    public final Uri[] zzc;
    public final zzaw[] zzd;
    public final int[] zze;
    public final long[] zzf;
    public final long zzg;
    public final boolean zzh;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
    }

    public zza(long j3) {
        this(0L, -1, -1, new int[0], new zzaw[0], new long[0], 0L, false);
    }

    private zza(long j3, int i3, int i4, int[] iArr, zzaw[] zzawVarArr, long[] jArr, long j4, boolean z2) {
        Uri uri;
        int length = iArr.length;
        int length2 = zzawVarArr.length;
        int i5 = 0;
        zzdb.zzd(length == length2);
        this.zza = 0L;
        this.zzb = i3;
        this.zze = iArr;
        this.zzd = zzawVarArr;
        this.zzf = jArr;
        this.zzg = 0L;
        this.zzh = false;
        this.zzc = new Uri[length2];
        while (true) {
            Uri[] uriArr = this.zzc;
            if (i5 >= uriArr.length) {
                return;
            }
            zzaw zzawVar = zzawVarArr[i5];
            if (zzawVar == null) {
                uri = null;
            } else {
                zzar zzarVar = zzawVar.zzb;
                zzarVar.getClass();
                uri = zzarVar.zza;
            }
            uriArr[i5] = uri;
            i5++;
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zza.class == obj.getClass()) {
            zza zzaVar = (zza) obj;
            if (this.zzb == zzaVar.zzb && Arrays.equals(this.zzd, zzaVar.zzd) && Arrays.equals(this.zze, zzaVar.zze) && Arrays.equals(this.zzf, zzaVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.zzb * 31) - 1) * 961) + Arrays.hashCode(this.zzd)) * 31) + Arrays.hashCode(this.zze)) * 31) + Arrays.hashCode(this.zzf)) * 961;
    }

    public final int zza(@IntRange int i3) {
        int i4;
        int i5 = i3 + 1;
        while (true) {
            int[] iArr = this.zze;
            if (i5 >= iArr.length || (i4 = iArr[i5]) == 0 || i4 == 1) {
                break;
            }
            i5++;
        }
        return i5;
    }

    @CheckResult
    public final zza zzb(int i3) {
        int[] iArr = this.zze;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = this.zzf;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, C16907C.TIME_UNSET);
        return new zza(0L, 0, -1, iArrCopyOf, (zzaw[]) Arrays.copyOf(this.zzd, 0), jArrCopyOf, 0L, false);
    }
}
