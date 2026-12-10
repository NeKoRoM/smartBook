package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class zzanw implements zzacr {
    private final int zza;
    private final List zzb;
    private final zzed zzc;
    private final SparseIntArray zzd;
    private final zzanz zze;
    private final zzakg zzf;
    private final SparseArray zzg;
    private final SparseBooleanArray zzh;
    private final SparseBooleanArray zzi;
    private final zzant zzj;
    private zzans zzk;
    private zzacu zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;

    @Deprecated
    public zzanw() {
        this(1, 1, zzakg.zza, new zzek(0L), new zzamj(0), 112800);
    }

    public zzanw(int i3, int i4, zzakg zzakgVar, zzek zzekVar, zzanz zzanzVar, int i5) {
        this.zze = zzanzVar;
        this.zza = i4;
        this.zzf = zzakgVar;
        this.zzb = Collections.singletonList(zzekVar);
        this.zzc = new zzed(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.zzh = sparseBooleanArray;
        this.zzi = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.zzg = sparseArray;
        this.zzd = new SparseIntArray();
        this.zzj = new zzant(112800);
        this.zzl = zzacu.zza;
        this.zzr = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArrayZza = zzanzVar.zza();
        int size = sparseArrayZza.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.zzg.put(sparseArrayZza.keyAt(i6), (zzaob) sparseArrayZza.valueAt(i6));
        }
        this.zzg.put(0, new zzano(new zzanu(this)));
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01bd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        ?? r3;
        long j3;
        boolean z2;
        long jZzd = zzacsVar.zzd();
        if (this.zzn) {
            if (jZzd != -1) {
                zzant zzantVar = this.zzj;
                if (!zzantVar.zzd()) {
                    return zzantVar.zza(zzacsVar, zzadnVar, this.zzr);
                }
            }
            if (this.zzo) {
                j3 = 0;
            } else {
                this.zzo = true;
                zzant zzantVar2 = this.zzj;
                if (zzantVar2.zzb() != C16907C.TIME_UNSET) {
                    j3 = 0;
                    zzans zzansVar = new zzans(zzantVar2.zzc(), zzantVar2.zzb(), jZzd, this.zzr, 112800);
                    this.zzk = zzansVar;
                    this.zzl.zzO(zzansVar.zzb());
                } else {
                    j3 = 0;
                    this.zzl.zzO(new zzadp(zzantVar2.zzb(), 0L));
                }
            }
            if (this.zzp) {
                z2 = false;
                this.zzp = false;
                zzf(j3, j3);
                if (zzacsVar.zzf() != j3) {
                    zzadnVar.zza = j3;
                    return 1;
                }
            } else {
                z2 = false;
            }
            zzans zzansVar2 = this.zzk;
            r3 = z2;
            if (zzansVar2 != null) {
                r3 = z2;
                if (zzansVar2.zze()) {
                    return zzansVar2.zza(zzacsVar, zzadnVar);
                }
            }
        } else {
            r3 = 0;
        }
        zzed zzedVar = this.zzc;
        byte[] bArrZzN = zzedVar.zzN();
        if (9400 - zzedVar.zzd() < 188) {
            int iZzb = zzedVar.zzb();
            if (iZzb > 0) {
                System.arraycopy(bArrZzN, zzedVar.zzd(), bArrZzN, r3, iZzb);
            }
            this.zzc.zzJ(bArrZzN, iZzb);
        }
        while (true) {
            zzed zzedVar2 = this.zzc;
            if (zzedVar2.zzb() >= 188) {
                int iZzd = zzedVar2.zzd();
                int iZze = zzedVar2.zze();
                int iZza = zzaoc.zza(zzedVar2.zzN(), iZzd, iZze);
                this.zzc.zzL(iZza);
                int i3 = iZza + 188;
                if (i3 > iZze) {
                    this.zzq += iZza - iZzd;
                } else {
                    this.zzq = r3;
                }
                zzed zzedVar3 = this.zzc;
                int iZze2 = zzedVar3.zze();
                if (i3 > iZze2) {
                    return r3;
                }
                int iZzg = zzedVar3.zzg();
                if ((8388608 & iZzg) != 0) {
                    this.zzc.zzL(i3);
                    return r3;
                }
                int i4 = (4194304 & iZzg) != 0 ? 1 : 0;
                int i5 = iZzg & 32;
                int i6 = (iZzg >> 8) & 8191;
                zzaob zzaobVar = (iZzg & 16) != 0 ? (zzaob) this.zzg.get(i6) : null;
                if (zzaobVar == null) {
                    this.zzc.zzL(i3);
                    return r3;
                }
                int i7 = iZzg & 15;
                int i8 = this.zzd.get(i6, i7 - 1);
                this.zzd.put(i6, i7);
                if (i8 == i7) {
                    this.zzc.zzL(i3);
                    return r3;
                }
                if (i7 != ((i8 + 1) & 15)) {
                    zzaobVar.zzc();
                }
                if (i5 != 0) {
                    zzed zzedVar4 = this.zzc;
                    int iZzm = zzedVar4.zzm();
                    i4 |= (zzedVar4.zzm() & 64) != 0 ? 2 : 0;
                    this.zzc.zzM(iZzm - 1);
                }
                boolean z3 = this.zzn;
                if (z3 || !this.zzi.get(i6, r3)) {
                    this.zzc.zzK(i3);
                    zzaobVar.zza(this.zzc, i4);
                    this.zzc.zzK(iZze2);
                    if (!z3) {
                        if (this.zzn && jZzd != -1) {
                            this.zzp = true;
                        }
                    }
                } else if (this.zzn) {
                    this.zzp = true;
                }
                this.zzc.zzL(i3);
                return r3;
            }
            int iZze3 = zzedVar2.zze();
            int iZza2 = zzacsVar.zza(bArrZzN, iZze3, 9400 - iZze3);
            if (iZza2 == -1) {
                for (int i9 = 0; i9 < this.zzg.size(); i9++) {
                    zzaob zzaobVar2 = (zzaob) this.zzg.valueAt(i9);
                    if (zzaobVar2 instanceof zzang) {
                        zzang zzangVar = (zzang) zzaobVar2;
                        if (zzangVar.zzd(r3)) {
                            zzangVar.zza(new zzed(), 1);
                        }
                    }
                }
                return -1;
            }
            this.zzc.zzK(iZze3 + iZza2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ zzacr zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ List zzd() {
        return zzfzo.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zze(zzacu zzacuVar) {
        if (this.zza == 0) {
            zzacuVar = new zzakj(zzacuVar, this.zzf);
        }
        this.zzl = zzacuVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        zzans zzansVar;
        int size = this.zzb.size();
        for (int i3 = 0; i3 < size; i3++) {
            zzek zzekVar = (zzek) this.zzb.get(i3);
            if (zzekVar.zzf() != C16907C.TIME_UNSET) {
                long jZzd = zzekVar.zzd();
                if (jZzd != C16907C.TIME_UNSET && jZzd != 0 && jZzd != j4) {
                    zzekVar.zzi(j4);
                }
            } else {
                zzekVar.zzi(j4);
            }
        }
        if (j4 != 0 && (zzansVar = this.zzk) != null) {
            zzansVar.zzd(j4);
        }
        this.zzc.zzI(0);
        this.zzd.clear();
        for (int i4 = 0; i4 < this.zzg.size(); i4++) {
            ((zzaob) this.zzg.valueAt(i4)).zzc();
        }
        this.zzq = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        byte[] bArrZzN = this.zzc.zzN();
        zzacg zzacgVar = (zzacg) zzacsVar;
        zzacgVar.zzm(bArrZzN, 0, 940, false);
        for (int i3 = 0; i3 < 188; i3++) {
            int i4 = 0;
            while (true) {
                if (i4 >= 5) {
                    zzacgVar.zzo(i3, false);
                    return true;
                }
                if (bArrZzN[(i4 * 188) + i3] != 71) {
                    break;
                }
                i4++;
            }
        }
        return false;
    }
}
