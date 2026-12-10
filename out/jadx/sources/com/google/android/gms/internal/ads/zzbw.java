package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes13.dex */
public final class zzbw {
    public final int zza;
    public final String zzb;
    public final int zzc;
    private final zzad[] zzd;
    private int zze;

    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public zzbw(String str, zzad... zzadVarArr) {
        int length = zzadVarArr.length;
        int i3 = 1;
        zzdb.zzd(length > 0);
        this.zzb = str;
        this.zzd = zzadVarArr;
        this.zza = length;
        int iZzb = zzbg.zzb(zzadVarArr[0].zzo);
        this.zzc = iZzb == -1 ? zzbg.zzb(zzadVarArr[0].zzn) : iZzb;
        String strZzc = zzc(zzadVarArr[0].zzd);
        int i4 = zzadVarArr[0].zzf | Http2.INITIAL_MAX_FRAME_SIZE;
        while (true) {
            zzad[] zzadVarArr2 = this.zzd;
            if (i3 >= zzadVarArr2.length) {
                return;
            }
            if (!strZzc.equals(zzc(zzadVarArr2[i3].zzd))) {
                zzad[] zzadVarArr3 = this.zzd;
                zzd("languages", zzadVarArr3[0].zzd, zzadVarArr3[i3].zzd, i3);
                return;
            } else {
                zzad[] zzadVarArr4 = this.zzd;
                if (i4 != (zzadVarArr4[i3].zzf | Http2.INITIAL_MAX_FRAME_SIZE)) {
                    zzd("role flags", Integer.toBinaryString(zzadVarArr4[0].zzf), Integer.toBinaryString(this.zzd[i3].zzf), i3);
                    return;
                }
                i3++;
            }
        }
    }

    private static String zzc(@Nullable String str) {
        return (str == null || str.equals(C16907C.LANGUAGE_UNDETERMINED)) ? "" : str;
    }

    private static void zzd(String str, @Nullable String str2, @Nullable String str3, int i3) {
        zzdt.zzd("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i3 + ")"));
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbw.class == obj.getClass()) {
            zzbw zzbwVar = (zzbw) obj;
            if (this.zzb.equals(zzbwVar.zzb) && Arrays.equals(this.zzd, zzbwVar.zzd)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = this.zze;
        if (i3 != 0) {
            return i3;
        }
        int iHashCode = ((this.zzb.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.zzd);
        this.zze = iHashCode;
        return iHashCode;
    }

    public final int zza(zzad zzadVar) {
        int i3 = 0;
        while (true) {
            zzad[] zzadVarArr = this.zzd;
            if (i3 >= zzadVarArr.length) {
                return -1;
            }
            if (zzadVar == zzadVarArr[i3]) {
                return i3;
            }
            i3++;
        }
    }

    public final zzad zzb(int i3) {
        return this.zzd[i3];
    }
}
