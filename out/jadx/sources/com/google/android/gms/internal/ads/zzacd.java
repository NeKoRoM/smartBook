package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes12.dex */
public final class zzacd {
    public static void zza(long j3, zzed zzedVar, zzadx[] zzadxVarArr) {
        int iZzg;
        while (true) {
            if (zzedVar.zzb() <= 1) {
                return;
            }
            int iZzc = zzc(zzedVar);
            int iZzc2 = zzc(zzedVar);
            int iZzd = zzedVar.zzd() + iZzc2;
            if (iZzc2 == -1 || iZzc2 > zzedVar.zzb()) {
                zzdt.zzf("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iZzd = zzedVar.zze();
            } else if (iZzc == 4 && iZzc2 >= 8) {
                int iZzm = zzedVar.zzm();
                int iZzq = zzedVar.zzq();
                if (iZzq == 49) {
                    iZzg = zzedVar.zzg();
                    iZzq = 49;
                } else {
                    iZzg = 0;
                }
                int iZzm2 = zzedVar.zzm();
                if (iZzq == 47) {
                    zzedVar.zzM(1);
                    iZzq = 47;
                }
                boolean z2 = iZzm == 181 && (iZzq == 49 || iZzq == 47) && iZzm2 == 3;
                if (iZzq == 49) {
                    z2 &= iZzg == 1195456820;
                }
                if (z2) {
                    zzb(j3, zzedVar, zzadxVarArr);
                }
            }
            zzedVar.zzL(iZzd);
        }
    }

    public static void zzb(long j3, zzed zzedVar, zzadx[] zzadxVarArr) {
        int iZzm = zzedVar.zzm();
        if ((iZzm & 64) != 0) {
            int i3 = iZzm & 31;
            zzedVar.zzM(1);
            int iZzd = zzedVar.zzd();
            for (zzadx zzadxVar : zzadxVarArr) {
                int i4 = i3 * 3;
                zzedVar.zzL(iZzd);
                zzadxVar.zzq(zzedVar, i4);
                zzdb.zzf(j3 != C16907C.TIME_UNSET);
                zzadxVar.zzs(j3, 1, i4, 0, null);
            }
        }
    }

    private static int zzc(zzed zzedVar) {
        int i3 = 0;
        while (zzedVar.zzb() != 0) {
            int iZzm = zzedVar.zzm();
            i3 += iZzm;
            if (iZzm != 255) {
                return i3;
            }
        }
        return -1;
    }
}
