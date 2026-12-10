package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class zzvz {
    private final zzed zza = new zzed(32);
    private zzvy zzb;
    private zzvy zzc;
    private zzvy zzd;
    private long zze;
    private final zzys zzf;

    public zzvz(zzys zzysVar) {
        this.zzf = zzysVar;
        zzvy zzvyVar = new zzvy(0L, 65536);
        this.zzb = zzvyVar;
        this.zzc = zzvyVar;
        this.zzd = zzvyVar;
    }

    private final int zzi(int i3) {
        zzvy zzvyVar = this.zzd;
        if (zzvyVar.zzc == null) {
            zzyl zzylVarZzb = this.zzf.zzb();
            zzvy zzvyVar2 = new zzvy(this.zzd.zzb, 65536);
            zzvyVar.zzc = zzylVarZzb;
            zzvyVar.zzd = zzvyVar2;
        }
        return Math.min(i3, (int) (this.zzd.zzb - this.zze));
    }

    private static zzvy zzj(zzvy zzvyVar, long j3) {
        while (j3 >= zzvyVar.zzb) {
            zzvyVar = zzvyVar.zzd;
        }
        return zzvyVar;
    }

    private static zzvy zzk(zzvy zzvyVar, long j3, ByteBuffer byteBuffer, int i3) {
        zzvy zzvyVarZzj = zzj(zzvyVar, j3);
        while (i3 > 0) {
            int iMin = Math.min(i3, (int) (zzvyVarZzj.zzb - j3));
            byteBuffer.put(zzvyVarZzj.zzc.zza, zzvyVarZzj.zza(j3), iMin);
            i3 -= iMin;
            j3 += (long) iMin;
            if (j3 == zzvyVarZzj.zzb) {
                zzvyVarZzj = zzvyVarZzj.zzd;
            }
        }
        return zzvyVarZzj;
    }

    private static zzvy zzl(zzvy zzvyVar, long j3, byte[] bArr, int i3) {
        zzvy zzvyVarZzj = zzj(zzvyVar, j3);
        int i4 = i3;
        while (i4 > 0) {
            int iMin = Math.min(i4, (int) (zzvyVarZzj.zzb - j3));
            System.arraycopy(zzvyVarZzj.zzc.zza, zzvyVarZzj.zza(j3), bArr, i3 - i4, iMin);
            i4 -= iMin;
            j3 += (long) iMin;
            if (j3 == zzvyVarZzj.zzb) {
                zzvyVarZzj = zzvyVarZzj.zzd;
            }
        }
        return zzvyVarZzj;
    }

    private static zzvy zzm(zzvy zzvyVar, zzhm zzhmVar, zzwb zzwbVar, zzed zzedVar) {
        zzvy zzvyVarZzl;
        int iZzq;
        if (zzhmVar.zzl()) {
            long j3 = zzwbVar.zzb;
            zzedVar.zzI(1);
            zzvy zzvyVarZzl2 = zzl(zzvyVar, j3, zzedVar.zzN(), 1);
            long j4 = j3 + 1;
            byte b3 = zzedVar.zzN()[0];
            int i3 = b3 & 128;
            int i4 = b3 & Ascii.DEL;
            zzhj zzhjVar = zzhmVar.zzb;
            byte[] bArr = zzhjVar.zza;
            if (bArr == null) {
                zzhjVar.zza = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            boolean z2 = i3 != 0;
            zzvyVarZzl = zzl(zzvyVarZzl2, j4, zzhjVar.zza, i4);
            long j5 = j4 + ((long) i4);
            if (z2) {
                zzedVar.zzI(2);
                zzvyVarZzl = zzl(zzvyVarZzl, j5, zzedVar.zzN(), 2);
                j5 += 2;
                iZzq = zzedVar.zzq();
            } else {
                iZzq = 1;
            }
            int[] iArr = zzhjVar.zzd;
            if (iArr == null || iArr.length < iZzq) {
                iArr = new int[iZzq];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = zzhjVar.zze;
            if (iArr3 == null || iArr3.length < iZzq) {
                iArr3 = new int[iZzq];
            }
            int[] iArr4 = iArr3;
            if (z2) {
                int i5 = iZzq * 6;
                zzedVar.zzI(i5);
                zzvyVarZzl = zzl(zzvyVarZzl, j5, zzedVar.zzN(), i5);
                j5 += (long) i5;
                zzedVar.zzL(0);
                for (int i6 = 0; i6 < iZzq; i6++) {
                    iArr2[i6] = zzedVar.zzq();
                    iArr4[i6] = zzedVar.zzp();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = zzwbVar.zza - ((int) (j5 - zzwbVar.zzb));
            }
            zzadw zzadwVar = zzwbVar.zzc;
            int i7 = zzen.zza;
            zzhjVar.zzc(iZzq, iArr2, iArr4, zzadwVar.zzb, zzhjVar.zza, zzadwVar.zza, zzadwVar.zzc, zzadwVar.zzd);
            long j6 = zzwbVar.zzb;
            int i8 = (int) (j5 - j6);
            zzwbVar.zzb = j6 + ((long) i8);
            zzwbVar.zza -= i8;
        } else {
            zzvyVarZzl = zzvyVar;
        }
        if (!zzhmVar.zze()) {
            zzhmVar.zzj(zzwbVar.zza);
            return zzk(zzvyVarZzl, zzwbVar.zzb, zzhmVar.zzc, zzwbVar.zza);
        }
        zzedVar.zzI(4);
        zzvy zzvyVarZzl3 = zzl(zzvyVarZzl, zzwbVar.zzb, zzedVar.zzN(), 4);
        int iZzp = zzedVar.zzp();
        zzwbVar.zzb += 4;
        zzwbVar.zza -= 4;
        zzhmVar.zzj(iZzp);
        zzvy zzvyVarZzk = zzk(zzvyVarZzl3, zzwbVar.zzb, zzhmVar.zzc, iZzp);
        zzwbVar.zzb += (long) iZzp;
        int i9 = zzwbVar.zza - iZzp;
        zzwbVar.zza = i9;
        ByteBuffer byteBuffer = zzhmVar.zzf;
        if (byteBuffer == null || byteBuffer.capacity() < i9) {
            zzhmVar.zzf = ByteBuffer.allocate(i9);
        } else {
            zzhmVar.zzf.clear();
        }
        return zzk(zzvyVarZzk, zzwbVar.zzb, zzhmVar.zzf, zzwbVar.zza);
    }

    private final void zzn(int i3) {
        long j3 = this.zze + ((long) i3);
        this.zze = j3;
        zzvy zzvyVar = this.zzd;
        if (j3 == zzvyVar.zzb) {
            this.zzd = zzvyVar.zzd;
        }
    }

    public final int zza(zzn zznVar, int i3, boolean z2) throws IOException {
        int iZzi = zzi(i3);
        zzvy zzvyVar = this.zzd;
        int iZza = zznVar.zza(zzvyVar.zzc.zza, zzvyVar.zza(this.zze), iZzi);
        if (iZza != -1) {
            zzn(iZza);
            return iZza;
        }
        if (z2) {
            return -1;
        }
        throw new EOFException();
    }

    public final long zzb() {
        return this.zze;
    }

    public final void zzc(long j3) {
        zzvy zzvyVar;
        if (j3 != -1) {
            while (true) {
                zzvyVar = this.zzb;
                if (j3 < zzvyVar.zzb) {
                    break;
                }
                this.zzf.zzc(zzvyVar.zzc);
                this.zzb = this.zzb.zzb();
            }
            if (this.zzc.zza < zzvyVar.zza) {
                this.zzc = zzvyVar;
            }
        }
    }

    public final void zzd(zzhm zzhmVar, zzwb zzwbVar) {
        zzm(this.zzc, zzhmVar, zzwbVar, this.zza);
    }

    public final void zze(zzhm zzhmVar, zzwb zzwbVar) {
        this.zzc = zzm(this.zzc, zzhmVar, zzwbVar, this.zza);
    }

    public final void zzf() {
        zzvy zzvyVar = this.zzb;
        if (zzvyVar.zzc != null) {
            this.zzf.zzd(zzvyVar);
            zzvyVar.zzb();
        }
        this.zzb.zze(0L, 65536);
        zzvy zzvyVar2 = this.zzb;
        this.zzc = zzvyVar2;
        this.zzd = zzvyVar2;
        this.zze = 0L;
        this.zzf.zzg();
    }

    public final void zzg() {
        this.zzc = this.zzb;
    }

    public final void zzh(zzed zzedVar, int i3) {
        while (i3 > 0) {
            int iZzi = zzi(i3);
            zzvy zzvyVar = this.zzd;
            zzedVar.zzH(zzvyVar.zzc.zza, zzvyVar.zza(this.zze), iZzi);
            i3 -= iZzi;
            zzn(iZzi);
        }
    }
}
