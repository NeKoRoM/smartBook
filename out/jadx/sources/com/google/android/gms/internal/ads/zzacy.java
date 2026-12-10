package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
public final class zzacy {
    public static int zza(zzed zzedVar, int i3) {
        switch (i3) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i3 - 2);
            case 6:
                return zzedVar.zzm() + 1;
            case 7:
                return zzedVar.zzq() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i3 - 8);
            default:
                return -1;
        }
    }

    public static long zzb(zzacs zzacsVar, zzadc zzadcVar) throws IOException {
        zzacsVar.zzj();
        zzacsVar.zzg(1);
        byte[] bArr = new byte[1];
        zzacsVar.zzh(bArr, 0, 1);
        int i3 = bArr[0] & 1;
        boolean z2 = 1 == i3;
        zzacsVar.zzg(2);
        int i4 = 1 != i3 ? 6 : 7;
        zzed zzedVar = new zzed(i4);
        zzedVar.zzK(zzacv.zza(zzacsVar, zzedVar.zzN(), 0, i4));
        zzacsVar.zzj();
        zzacx zzacxVar = new zzacx();
        if (zzd(zzedVar, zzadcVar, z2, zzacxVar)) {
            return zzacxVar.zza;
        }
        throw zzbh.zza(null, null);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b0 A[ORIG_RETURN, RETURN] */
    public static boolean zzc(zzed zzedVar, zzadc zzadcVar, int i3, zzacx zzacxVar) {
        int iZza;
        int iZzd = zzedVar.zzd();
        long jZzu = zzedVar.zzu();
        long j3 = jZzu >>> 16;
        if (j3 != i3) {
            return false;
        }
        boolean z2 = (j3 & 1) == 1;
        long j4 = jZzu >> 12;
        long j5 = jZzu >> 8;
        long j6 = jZzu >> 4;
        long j7 = jZzu >> 1;
        long j8 = jZzu & 1;
        int i4 = (int) (j6 & 15);
        if (i4 > 7 ? !(i4 > 10 || zzadcVar.zzg != 2) : i4 == zzadcVar.zzg - 1) {
            int i5 = (int) (j7 & 7);
            if ((i5 == 0 || i5 == zzadcVar.zzi) && j8 != 1 && zzd(zzedVar, zzadcVar, z2, zzacxVar) && (iZza = zza(zzedVar, (int) (j4 & 15))) != -1 && iZza <= zzadcVar.zzb) {
                int i6 = zzadcVar.zze;
                int i7 = (int) (j5 & 15);
                if (i7 != 0) {
                    if (i7 <= 11) {
                        if (i7 == zzadcVar.zzf) {
                            if (zzedVar.zzm() == zzen.zzg(zzedVar.zzN(), iZzd, zzedVar.zzd() - 1, 0)) {
                                return true;
                            }
                        }
                    } else if (i7 == 12) {
                        if (zzedVar.zzm() * 1000 == i6) {
                            if (zzedVar.zzm() == zzen.zzg(zzedVar.zzN(), iZzd, zzedVar.zzd() - 1, 0)) {
                                return true;
                            }
                        }
                    } else if (i7 <= 14) {
                        int iZzq = zzedVar.zzq();
                        if (i7 == 14) {
                            iZzq *= 10;
                        }
                        if (iZzq == i6) {
                            if (zzedVar.zzm() == zzen.zzg(zzedVar.zzN(), iZzd, zzedVar.zzd() - 1, 0)) {
                                return true;
                            }
                        }
                    }
                } else if (zzedVar.zzm() == zzen.zzg(zzedVar.zzN(), iZzd, zzedVar.zzd() - 1, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean zzd(zzed zzedVar, zzadc zzadcVar, boolean z2, zzacx zzacxVar) {
        try {
            long jZzx = zzedVar.zzx();
            if (!z2) {
                jZzx *= (long) zzadcVar.zzb;
            }
            zzacxVar.zza = jZzx;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
