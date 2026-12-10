package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveFile;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public final class zzwf implements zzadx {
    private boolean zzA;

    @Nullable
    private zzrq zzB;
    private final zzvz zza;

    @Nullable
    private final zzrp zzd;

    @Nullable
    private final zzrk zze;

    @Nullable
    private zzwd zzf;

    @Nullable
    private zzad zzg;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private boolean zzv;

    @Nullable
    private zzad zzy;
    private final zzwb zzb = new zzwb();
    private int zzh = 1000;
    private long[] zzi = new long[1000];
    private long[] zzj = new long[1000];
    private long[] zzm = new long[1000];
    private int[] zzl = new int[1000];
    private int[] zzk = new int[1000];
    private zzadw[] zzn = new zzadw[1000];
    private final zzwm zzc = new zzwm(new zzdg() { // from class: com.google.android.gms.internal.ads.zzwa
        @Override // com.google.android.gms.internal.ads.zzdg
        public final void zza(Object obj) {
            zzro zzroVar = ((zzwc) obj).zzb;
        }
    });
    private long zzs = Long.MIN_VALUE;
    private long zzt = Long.MIN_VALUE;
    private long zzu = Long.MIN_VALUE;
    private boolean zzx = true;
    private boolean zzw = true;
    private boolean zzz = true;

    protected zzwf(zzys zzysVar, @Nullable zzrp zzrpVar, @Nullable zzrk zzrkVar) {
        this.zzd = zzrpVar;
        this.zze = zzrkVar;
        this.zza = new zzvz(zzysVar);
    }

    private final int zzA(int i3, int i4, long j3, boolean z2) {
        int i5 = -1;
        for (int i6 = 0; i6 < i4; i6++) {
            long j4 = this.zzm[i3];
            if (j4 > j3) {
                break;
            }
            if (!z2 || (this.zzl[i3] & 1) != 0) {
                i5 = i6;
                if (j4 == j3) {
                    break;
                }
            }
            i3++;
            if (i3 == this.zzh) {
                i3 = 0;
            }
        }
        return i5;
    }

    private final int zzB(int i3) {
        int i4 = this.zzq + i3;
        int i5 = this.zzh;
        return i4 < i5 ? i4 : i4 - i5;
    }

    private final synchronized int zzC(zzkj zzkjVar, zzhm zzhmVar, boolean z2, boolean z3, zzwb zzwbVar) {
        try {
            zzhmVar.zzd = false;
            if (!zzK()) {
                if (!z3 && !this.zzv) {
                    zzad zzadVar = this.zzy;
                    if (zzadVar == null || (!z2 && zzadVar == this.zzg)) {
                        return -3;
                    }
                    zzH(zzadVar, zzkjVar);
                    return -5;
                }
                zzhmVar.zzc(4);
                zzhmVar.zze = Long.MIN_VALUE;
                return -4;
            }
            zzad zzadVar2 = ((zzwc) this.zzc.zza(this.zzp + this.zzr)).zza;
            if (!z2 && zzadVar2 == this.zzg) {
                int iZzB = zzB(this.zzr);
                if (!zzL(iZzB)) {
                    zzhmVar.zzd = true;
                    return -3;
                }
                zzhmVar.zzc(this.zzl[iZzB]);
                if (this.zzr == this.zzo - 1 && (z3 || this.zzv)) {
                    zzhmVar.zza(DriveFile.MODE_WRITE_ONLY);
                }
                zzhmVar.zze = this.zzm[iZzB];
                zzwbVar.zza = this.zzk[iZzB];
                zzwbVar.zzb = this.zzj[iZzB];
                zzwbVar.zzc = this.zzn[iZzB];
                return -4;
            }
            zzH(zzadVar2, zzkjVar);
            return -5;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized long zzD(long j3, boolean z2, boolean z3) {
        int i3;
        try {
            int i4 = this.zzo;
            if (i4 != 0) {
                long[] jArr = this.zzm;
                int i5 = this.zzq;
                if (j3 >= jArr[i5]) {
                    if (z3 && (i3 = this.zzr) != i4) {
                        i4 = i3 + 1;
                    }
                    int iZzA = zzA(i5, i4, j3, false);
                    if (iZzA != -1) {
                        return zzF(iZzA);
                    }
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized long zzE() {
        int i3 = this.zzo;
        if (i3 == 0) {
            return -1L;
        }
        return zzF(i3);
    }

    @GuardedBy
    private final long zzF(int i3) {
        long j3 = this.zzt;
        long jMax = Long.MIN_VALUE;
        if (i3 != 0) {
            int iZzB = zzB(i3 - 1);
            for (int i4 = 0; i4 < i3; i4++) {
                jMax = Math.max(jMax, this.zzm[iZzB]);
                if ((this.zzl[iZzB] & 1) != 0) {
                    break;
                }
                iZzB--;
                if (iZzB == -1) {
                    iZzB = this.zzh - 1;
                }
            }
        }
        this.zzt = Math.max(j3, jMax);
        this.zzo -= i3;
        int i5 = this.zzp + i3;
        this.zzp = i5;
        int i6 = this.zzq + i3;
        this.zzq = i6;
        int i7 = this.zzh;
        if (i6 >= i7) {
            this.zzq = i6 - i7;
        }
        int i8 = this.zzr - i3;
        this.zzr = i8;
        if (i8 < 0) {
            this.zzr = 0;
        }
        this.zzc.zze(i5);
        if (this.zzo != 0) {
            return this.zzj[this.zzq];
        }
        int i9 = this.zzq;
        if (i9 == 0) {
            i9 = this.zzh;
        }
        int i10 = i9 - 1;
        return this.zzj[i10] + ((long) this.zzk[i10]);
    }

    private final synchronized void zzG(long j3, int i3, long j4, int i4, @Nullable zzadw zzadwVar) {
        try {
            int i5 = this.zzo;
            if (i5 > 0) {
                int iZzB = zzB(i5 - 1);
                zzdb.zzd(this.zzj[iZzB] + ((long) this.zzk[iZzB]) <= j4);
            }
            this.zzv = (536870912 & i3) != 0;
            this.zzu = Math.max(this.zzu, j3);
            int iZzB2 = zzB(this.zzo);
            this.zzm[iZzB2] = j3;
            this.zzj[iZzB2] = j4;
            this.zzk[iZzB2] = i4;
            this.zzl[iZzB2] = i3;
            this.zzn[iZzB2] = zzadwVar;
            this.zzi[iZzB2] = 0;
            if (this.zzc.zzf() || !((zzwc) this.zzc.zzb()).zza.equals(this.zzy)) {
                zzad zzadVar = this.zzy;
                if (zzadVar == null) {
                    throw null;
                }
                this.zzc.zzc(this.zzp + this.zzo, new zzwc(zzadVar, this.zzd.zzb(this.zze, zzadVar), null));
            }
            int i6 = this.zzo + 1;
            this.zzo = i6;
            int i7 = this.zzh;
            if (i6 == i7) {
                int i8 = i7 + 1000;
                long[] jArr = new long[i8];
                long[] jArr2 = new long[i8];
                long[] jArr3 = new long[i8];
                int[] iArr = new int[i8];
                int[] iArr2 = new int[i8];
                zzadw[] zzadwVarArr = new zzadw[i8];
                int i9 = this.zzq;
                int i10 = i7 - i9;
                System.arraycopy(this.zzj, i9, jArr2, 0, i10);
                System.arraycopy(this.zzm, this.zzq, jArr3, 0, i10);
                System.arraycopy(this.zzl, this.zzq, iArr, 0, i10);
                System.arraycopy(this.zzk, this.zzq, iArr2, 0, i10);
                System.arraycopy(this.zzn, this.zzq, zzadwVarArr, 0, i10);
                System.arraycopy(this.zzi, this.zzq, jArr, 0, i10);
                int i11 = this.zzq;
                System.arraycopy(this.zzj, 0, jArr2, i10, i11);
                System.arraycopy(this.zzm, 0, jArr3, i10, i11);
                System.arraycopy(this.zzl, 0, iArr, i10, i11);
                System.arraycopy(this.zzk, 0, iArr2, i10, i11);
                System.arraycopy(this.zzn, 0, zzadwVarArr, i10, i11);
                System.arraycopy(this.zzi, 0, jArr, i10, i11);
                this.zzj = jArr2;
                this.zzm = jArr3;
                this.zzl = iArr;
                this.zzk = iArr2;
                this.zzn = zzadwVarArr;
                this.zzi = jArr;
                this.zzq = 0;
                this.zzh = i8;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void zzH(zzad zzadVar, zzkj zzkjVar) {
        zzad zzadVar2 = this.zzg;
        zzw zzwVar = zzadVar2 == null ? null : zzadVar2.zzs;
        this.zzg = zzadVar;
        zzw zzwVar2 = zzadVar.zzs;
        zzkjVar.zza = zzadVar.zzc(this.zzd.zza(zzadVar));
        zzkjVar.zzb = this.zzB;
        if (zzadVar2 == null || !Objects.equals(zzwVar, zzwVar2)) {
            zzrq zzrqVarZzc = this.zzd.zzc(this.zze, zzadVar);
            this.zzB = zzrqVarZzc;
            zzkjVar.zzb = zzrqVarZzc;
        }
    }

    private final void zzI() {
        if (this.zzB != null) {
            this.zzB = null;
            this.zzg = null;
        }
    }

    private final synchronized void zzJ() {
        this.zzr = 0;
        this.zza.zzg();
    }

    private final boolean zzK() {
        return this.zzr != this.zzo;
    }

    private final boolean zzL(int i3) {
        if (this.zzB != null) {
            return (this.zzl[i3] & 1073741824) != 0 ? false : false;
        }
        return true;
    }

    private final synchronized boolean zzM(zzad zzadVar) {
        try {
            this.zzx = false;
            if (Objects.equals(zzadVar, this.zzy)) {
                return false;
            }
            if (this.zzc.zzf() || !((zzwc) this.zzc.zzb()).zza.equals(zzadVar)) {
                this.zzy = zzadVar;
            } else {
                this.zzy = ((zzwc) this.zzc.zzb()).zza;
            }
            boolean z2 = this.zzz;
            zzad zzadVar2 = this.zzy;
            this.zzz = z2 & zzbg.zzf(zzadVar2.zzo, zzadVar2.zzk);
            this.zzA = false;
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int zza() {
        return this.zzp;
    }

    public final int zzb() {
        return this.zzp + this.zzr;
    }

    public final synchronized int zzc(long j3, boolean z2) {
        int i3 = this.zzr;
        int iZzB = zzB(i3);
        if (zzK() && j3 >= this.zzm[iZzB]) {
            if (j3 > this.zzu && z2) {
                return this.zzo - i3;
            }
            int iZzA = zzA(iZzB, this.zzo - i3, j3, true);
            if (iZzA == -1) {
                return 0;
            }
            return iZzA;
        }
        return 0;
    }

    public final int zzd() {
        return this.zzp + this.zzo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        if (r9 != 0) goto L14;
     */
    @CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zze(zzkj zzkjVar, zzhm zzhmVar, int i3, boolean z2) {
        int iZzC = zzC(zzkjVar, zzhmVar, (i3 & 2) != 0, z2, this.zzb);
        if (iZzC != -4) {
            return iZzC;
        }
        if (!zzhmVar.zzf()) {
            int i4 = i3 & 1;
            if ((i3 & 4) == 0) {
                if (i4 == 0) {
                    this.zza.zze(zzhmVar, this.zzb);
                    this.zzr++;
                    return -4;
                }
                this.zza.zzd(zzhmVar, this.zzb);
            }
        }
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final /* synthetic */ int zzf(zzn zznVar, int i3, boolean z2) {
        return zzadv.zza(this, zznVar, i3, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final int zzg(zzn zznVar, int i3, boolean z2, int i4) throws IOException {
        return this.zza.zza(zznVar, i3, z2);
    }

    public final synchronized long zzh() {
        return this.zzu;
    }

    @Nullable
    public final synchronized zzad zzi() {
        if (this.zzx) {
            return null;
        }
        return this.zzy;
    }

    public final void zzj(long j3, boolean z2, boolean z3) {
        this.zza.zzc(zzD(j3, false, z3));
    }

    public final void zzk() {
        this.zza.zzc(zzE());
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzl(zzad zzadVar) {
        boolean zZzM = zzM(zzadVar);
        zzwd zzwdVar = this.zzf;
        if (zzwdVar == null || !zZzM) {
            return;
        }
        zzwdVar.zzM(zzadVar);
    }

    @CallSuper
    public final void zzm() throws IOException {
        zzrq zzrqVar = this.zzB;
        if (zzrqVar != null) {
            throw zzrqVar.zza();
        }
    }

    @CallSuper
    public final void zzn() {
        zzk();
        zzI();
    }

    @CallSuper
    public final void zzo() {
        zzp(true);
        zzI();
    }

    @CallSuper
    public final void zzp(boolean z2) {
        this.zza.zzf();
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzw = true;
        this.zzs = Long.MIN_VALUE;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzv = false;
        this.zzc.zzd();
        if (z2) {
            this.zzy = null;
            this.zzx = true;
            this.zzz = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final /* synthetic */ void zzq(zzed zzedVar, int i3) {
        zzadv.zzb(this, zzedVar, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzr(zzed zzedVar, int i3, int i4) {
        this.zza.zzh(zzedVar, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzs(long j3, int i3, int i4, int i5, @Nullable zzadw zzadwVar) {
        if (this.zzw) {
            if ((i3 & 1) == 0) {
                return;
            } else {
                this.zzw = false;
            }
        }
        if (this.zzz) {
            if (j3 < this.zzs) {
                return;
            }
            if ((i3 & 1) == 0) {
                if (!this.zzA) {
                    zzdt.zzf("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.zzy)));
                    this.zzA = true;
                }
                i3 |= 1;
            }
        }
        int i6 = i3;
        zzG(j3, i6, (this.zza.zzb() - ((long) i4)) - ((long) i5), i4, zzadwVar);
    }

    public final void zzt(long j3) {
        this.zzs = j3;
    }

    public final void zzu(@Nullable zzwd zzwdVar) {
        this.zzf = zzwdVar;
    }

    public final synchronized void zzv(int i3) {
        boolean z2 = false;
        if (i3 >= 0) {
            try {
                if (this.zzr + i3 <= this.zzo) {
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zzdb.zzd(z2);
        this.zzr += i3;
    }

    public final synchronized boolean zzw() {
        return this.zzv;
    }

    @CallSuper
    public final synchronized boolean zzx(boolean z2) {
        boolean z3 = true;
        if (zzK()) {
            if (((zzwc) this.zzc.zza(this.zzp + this.zzr)).zza != this.zzg) {
                return true;
            }
            return zzL(zzB(this.zzr));
        }
        if (!z2 && !this.zzv) {
            zzad zzadVar = this.zzy;
            if (zzadVar == null) {
                z3 = false;
            } else if (zzadVar == this.zzg) {
                return false;
            }
        }
        return z3;
    }

    public final synchronized boolean zzy(int i3) {
        zzJ();
        int i4 = this.zzp;
        if (i3 >= i4 && i3 <= this.zzo + i4) {
            this.zzs = Long.MIN_VALUE;
            this.zzr = i3 - i4;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x002e A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0036 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046 A[EDGE_INSN: B:25:0x0046->B:28:0x0054 BREAK  A[LOOP:0: B:14:0x002c->B:20:0x003d]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047 A[EDGE_INSN: B:26:0x0047->B:28:0x0054 BREAK  A[LOOP:0: B:14:0x002c->B:20:0x003d]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0049 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:3:0x0001, B:5:0x0011, B:7:0x0019, B:11:0x0023, B:13:0x0028, B:15:0x002e, B:17:0x0036, B:20:0x003d, B:30:0x0057, B:27:0x0049), top: B:37:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x003d A[SYNTHETIC] */
    public final synchronized boolean zzz(long j3, boolean z2) {
        int iZzA;
        int i3;
        try {
            zzJ();
            int i4 = this.zzr;
            int iZzB = zzB(i4);
            if (zzK() && j3 >= this.zzm[iZzB]) {
                if (j3 <= this.zzu) {
                    if (this.zzz) {
                        iZzA = this.zzo - i4;
                        i3 = 0;
                        while (true) {
                            if (i3 < iZzA) {
                                if (z2) {
                                    iZzA = -1;
                                    break;
                                }
                                break;
                            }
                            if (this.zzm[iZzB] < j3) {
                                iZzA = i3;
                                break;
                            }
                            iZzB++;
                            if (iZzB == this.zzh) {
                                iZzB = 0;
                            }
                            i3++;
                        }
                    } else {
                        iZzA = zzA(iZzB, this.zzo - i4, j3, true);
                    }
                    if (iZzA == -1) {
                        this.zzs = j3;
                        this.zzr += iZzA;
                        return true;
                    }
                } else if (z2) {
                    z2 = true;
                    if (this.zzz) {
                        iZzA = this.zzo - i4;
                        i3 = 0;
                        while (true) {
                            if (i3 < iZzA) {
                                if (z2) {
                                    iZzA = -1;
                                    break;
                                }
                                break;
                                break;
                            }
                            if (this.zzm[iZzB] < j3) {
                                iZzA = i3;
                                break;
                            }
                            iZzB++;
                            if (iZzB == this.zzh) {
                                iZzB = 0;
                            }
                            i3++;
                        }
                    } else {
                        iZzA = zzA(iZzB, this.zzo - i4, j3, true);
                    }
                    if (iZzA == -1) {
                        this.zzs = j3;
                        this.zzr += iZzA;
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }
}
