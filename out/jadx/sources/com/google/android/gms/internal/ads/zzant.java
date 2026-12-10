package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzant {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzek zza = new zzek(0);
    private long zzf = C16907C.TIME_UNSET;
    private long zzg = C16907C.TIME_UNSET;
    private long zzh = C16907C.TIME_UNSET;
    private final zzed zzb = new zzed();

    zzant(int i3) {
    }

    private final int zze(zzacs zzacsVar) {
        byte[] bArr = zzen.zzf;
        int length = bArr.length;
        this.zzb.zzJ(bArr, 0);
        this.zzc = true;
        zzacsVar.zzj();
        return 0;
    }

    public final int zza(zzacs zzacsVar, zzadn zzadnVar, int i3) throws IOException {
        if (i3 <= 0) {
            zze(zzacsVar);
            return 0;
        }
        boolean z2 = this.zze;
        long j3 = C16907C.TIME_UNSET;
        if (!z2) {
            long jZzd = zzacsVar.zzd();
            int iMin = (int) Math.min(112800L, jZzd);
            long j4 = jZzd - ((long) iMin);
            if (zzacsVar.zzf() == j4) {
                this.zzb.zzI(iMin);
                zzacsVar.zzj();
                zzacsVar.zzh(this.zzb.zzN(), 0, iMin);
                zzed zzedVar = this.zzb;
                int iZzd = zzedVar.zzd();
                int iZze = zzedVar.zze();
                for (int i4 = iZze - 188; i4 >= iZzd; i4--) {
                    byte[] bArrZzN = zzedVar.zzN();
                    int i5 = 0;
                    for (int i6 = -4; i6 <= 4; i6++) {
                        int i7 = (i6 * 188) + i4;
                        if (i7 >= iZzd && i7 < iZze && bArrZzN[i7] == 71) {
                            i5++;
                            if (i5 == 5) {
                                long jZzb = zzaoc.zzb(zzedVar, i4, i3);
                                if (jZzb == C16907C.TIME_UNSET) {
                                    break;
                                }
                                j3 = jZzb;
                                break;
                            }
                        } else {
                            i5 = 0;
                        }
                    }
                }
                this.zzg = j3;
                this.zze = true;
                return 0;
            }
            zzadnVar.zza = j4;
        } else {
            if (this.zzg == C16907C.TIME_UNSET) {
                zze(zzacsVar);
                return 0;
            }
            if (this.zzd) {
                long j5 = this.zzf;
                if (j5 == C16907C.TIME_UNSET) {
                    zze(zzacsVar);
                    return 0;
                }
                zzek zzekVar = this.zza;
                this.zzh = zzekVar.zzc(this.zzg) - zzekVar.zzb(j5);
                zze(zzacsVar);
                return 0;
            }
            int iMin2 = (int) Math.min(112800L, zzacsVar.zzd());
            if (zzacsVar.zzf() == 0) {
                this.zzb.zzI(iMin2);
                zzacsVar.zzj();
                zzacsVar.zzh(this.zzb.zzN(), 0, iMin2);
                zzed zzedVar2 = this.zzb;
                int iZze2 = zzedVar2.zze();
                for (int iZzd2 = zzedVar2.zzd(); iZzd2 < iZze2; iZzd2++) {
                    if (zzedVar2.zzN()[iZzd2] == 71) {
                        long jZzb2 = zzaoc.zzb(zzedVar2, iZzd2, i3);
                        if (jZzb2 != C16907C.TIME_UNSET) {
                            j3 = jZzb2;
                            break;
                        }
                    }
                }
                this.zzf = j3;
                this.zzd = true;
                return 0;
            }
            zzadnVar.zza = 0L;
        }
        return 1;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzek zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }
}
