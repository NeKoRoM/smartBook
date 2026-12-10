package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzank {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzek zza = new zzek(0);
    private long zzf = C16907C.TIME_UNSET;
    private long zzg = C16907C.TIME_UNSET;
    private long zzh = C16907C.TIME_UNSET;
    private final zzed zzb = new zzed();

    zzank() {
    }

    public static long zzc(zzed zzedVar) {
        int iZzd = zzedVar.zzd();
        if (zzedVar.zzb() < 9) {
            return C16907C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        zzedVar.zzH(bArr, 0, 9);
        zzedVar.zzL(iZzd);
        byte b3 = bArr[0];
        if ((b3 & 196) != 68) {
            return C16907C.TIME_UNSET;
        }
        byte b4 = bArr[2];
        if ((b4 & 4) != 4) {
            return C16907C.TIME_UNSET;
        }
        byte b5 = bArr[4];
        if ((b5 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return C16907C.TIME_UNSET;
        }
        long j3 = b3;
        long j4 = b4;
        long j5 = (248 & j4) >> 3;
        long j6 = (j4 & 3) << 13;
        return j6 | ((bArr[1] & 255) << 20) | ((j3 & 3) << 28) | (((j3 & 56) >> 3) << 30) | (j5 << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b5) & 248) >> 3);
    }

    private final int zzf(zzacs zzacsVar) {
        byte[] bArr = zzen.zzf;
        int length = bArr.length;
        this.zzb.zzJ(bArr, 0);
        this.zzc = true;
        zzacsVar.zzj();
        return 0;
    }

    private static final int zzg(byte[] bArr, int i3) {
        return (bArr[i3 + 3] & 255) | ((bArr[i3] & 255) << 24) | ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3 + 2] & 255) << 8);
    }

    public final int zza(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        boolean z2 = this.zze;
        long j3 = C16907C.TIME_UNSET;
        if (!z2) {
            long jZzd = zzacsVar.zzd();
            int iMin = (int) Math.min(20000L, jZzd);
            long j4 = jZzd - ((long) iMin);
            if (zzacsVar.zzf() != j4) {
                zzadnVar.zza = j4;
                return 1;
            }
            this.zzb.zzI(iMin);
            zzacsVar.zzj();
            zzacsVar.zzh(this.zzb.zzN(), 0, iMin);
            zzed zzedVar = this.zzb;
            int iZzd = zzedVar.zzd();
            for (int iZze = zzedVar.zze() - 4; iZze >= iZzd; iZze--) {
                if (zzg(zzedVar.zzN(), iZze) == 442) {
                    zzedVar.zzL(iZze + 4);
                    long jZzc = zzc(zzedVar);
                    if (jZzc != C16907C.TIME_UNSET) {
                        j3 = jZzc;
                        break;
                    }
                }
            }
            this.zzg = j3;
            this.zze = true;
        } else {
            if (this.zzg == C16907C.TIME_UNSET) {
                zzf(zzacsVar);
                return 0;
            }
            if (this.zzd) {
                long j5 = this.zzf;
                if (j5 == C16907C.TIME_UNSET) {
                    zzf(zzacsVar);
                    return 0;
                }
                zzek zzekVar = this.zza;
                this.zzh = zzekVar.zzc(this.zzg) - zzekVar.zzb(j5);
                zzf(zzacsVar);
                return 0;
            }
            int iMin2 = (int) Math.min(20000L, zzacsVar.zzd());
            if (zzacsVar.zzf() != 0) {
                zzadnVar.zza = 0L;
                return 1;
            }
            this.zzb.zzI(iMin2);
            zzacsVar.zzj();
            zzacsVar.zzh(this.zzb.zzN(), 0, iMin2);
            zzed zzedVar2 = this.zzb;
            int iZze2 = zzedVar2.zze();
            for (int iZzd2 = zzedVar2.zzd(); iZzd2 < iZze2 - 3; iZzd2++) {
                if (zzg(zzedVar2.zzN(), iZzd2) == 442) {
                    zzedVar2.zzL(iZzd2 + 4);
                    long jZzc2 = zzc(zzedVar2);
                    if (jZzc2 != C16907C.TIME_UNSET) {
                        j3 = jZzc2;
                        break;
                    }
                }
            }
            this.zzf = j3;
            this.zzd = true;
        }
        return 0;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzek zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return this.zzc;
    }
}
