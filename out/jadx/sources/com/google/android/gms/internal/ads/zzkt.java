package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
final class zzkt {
    private final zzlw zzc;
    private final zzdm zzd;
    private long zze;
    private int zzf;
    private boolean zzg;

    @Nullable
    private zzkq zzh;

    @Nullable
    private zzkq zzi;

    @Nullable
    private zzkq zzj;
    private int zzk;

    @Nullable
    private Object zzl;
    private long zzm;
    private zziq zzn;
    private final zzjz zzp;
    private final zzbt zza = new zzbt();
    private final zzbu zzb = new zzbu();
    private List zzo = new ArrayList();

    public zzkt(zzlw zzlwVar, zzdm zzdmVar, zzjz zzjzVar, zziq zziqVar) {
        this.zzc = zzlwVar;
        this.zzd = zzdmVar;
        this.zzp = zzjzVar;
        this.zzn = zziqVar;
    }

    private final zzkr zzA(zzbv zzbvVar, Object obj, long j3, long j4, long j5) {
        long j6;
        long j7;
        long j8;
        long jMax = j3;
        zzbvVar.zzn(obj, this.zza);
        int iZzc = this.zza.zzc(jMax);
        if (iZzc != -1) {
            this.zza.zzj(iZzc);
        }
        if (iZzc == -1) {
            this.zza.zzb();
        } else {
            this.zza.zzk(iZzc);
        }
        zzur zzurVar = new zzur(obj, j5, iZzc);
        boolean zZzG = zzG(zzurVar);
        boolean zZzE = zzE(zzbvVar, zzurVar);
        boolean zZzD = zzD(zzbvVar, zzurVar, zZzG);
        if (iZzc != -1) {
            this.zza.zzk(iZzc);
        }
        if (iZzc != -1) {
            this.zza.zzg(iZzc);
            j6 = 0;
        } else {
            j6 = -9223372036854775807L;
        }
        if (j6 != C16907C.TIME_UNSET) {
            j7 = 0;
            j8 = 0;
        } else {
            j7 = j6;
            j8 = this.zza.zzd;
        }
        if (j8 != C16907C.TIME_UNSET && jMax >= j8) {
            jMax = Math.max(0L, j8 - 1);
        }
        return new zzkr(zzurVar, jMax, j4, j7, j8, false, zZzG, zZzE, zZzD);
    }

    private static zzur zzB(zzbv zzbvVar, Object obj, long j3, long j4, zzbu zzbuVar, zzbt zzbtVar) {
        zzbvVar.zzn(obj, zzbtVar);
        zzbvVar.zze(zzbtVar.zzc, zzbuVar, 0L);
        zzbvVar.zza(obj);
        zzbtVar.zzb();
        zzbvVar.zzn(obj, zzbtVar);
        int iZzd = zzbtVar.zzd(j3);
        return iZzd == -1 ? new zzur(obj, j4, zzbtVar.zzc(j3)) : new zzur(obj, iZzd, zzbtVar.zze(iZzd), j4);
    }

    private final void zzC() {
        final zzfzl zzfzlVar = new zzfzl();
        for (zzkq zzkqVarZzg = this.zzh; zzkqVarZzg != null; zzkqVarZzg = zzkqVarZzg.zzg()) {
            zzfzlVar.zzf(zzkqVarZzg.zzf.zza);
        }
        zzkq zzkqVar = this.zzi;
        final zzur zzurVar = zzkqVar == null ? null : zzkqVar.zzf.zza;
        this.zzd.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzks
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzk(zzfzlVar, zzurVar);
            }
        });
    }

    private final boolean zzD(zzbv zzbvVar, zzur zzurVar, boolean z2) {
        int iZza = zzbvVar.zza(zzurVar.zza);
        return !zzbvVar.zze(zzbvVar.zzd(iZza, this.zza, false).zzc, this.zzb, 0L).zzi && zzbvVar.zzi(iZza, this.zza, this.zzb, this.zzf, this.zzg) == -1 && z2;
    }

    private final boolean zzE(zzbv zzbvVar, zzur zzurVar) {
        if (zzG(zzurVar)) {
            return zzbvVar.zze(zzbvVar.zzn(zzurVar.zza, this.zza).zzc, this.zzb, 0L).zzo == zzbvVar.zza(zzurVar.zza);
        }
        return false;
    }

    private final boolean zzF(zzbv zzbvVar) {
        zzkq zzkqVarZzg = this.zzh;
        if (zzkqVarZzg == null) {
            return true;
        }
        int iZza = zzbvVar.zza(zzkqVarZzg.zzb);
        while (true) {
            iZza = zzbvVar.zzi(iZza, this.zza, this.zzb, this.zzf, this.zzg);
            while (true) {
                zzkqVarZzg.getClass();
                if (zzkqVarZzg.zzg() == null || zzkqVarZzg.zzf.zzg) {
                    break;
                }
                zzkqVarZzg = zzkqVarZzg.zzg();
            }
            zzkq zzkqVarZzg2 = zzkqVarZzg.zzg();
            if (iZza == -1 || zzkqVarZzg2 == null || zzbvVar.zza(zzkqVarZzg2.zzb) != iZza) {
                break;
            }
            zzkqVarZzg = zzkqVarZzg2;
        }
        boolean zZzq = zzq(zzkqVarZzg);
        zzkqVarZzg.zzf = zzh(zzbvVar, zzkqVarZzg.zzf);
        return !zZzq;
    }

    private static final boolean zzG(zzur zzurVar) {
        return !zzurVar.zzb() && zzurVar.zze == -1;
    }

    static boolean zzo(long j3, long j4) {
        return j3 == C16907C.TIME_UNSET || j3 == j4;
    }

    private final long zzv(zzbv zzbvVar, Object obj, int i3) {
        zzbvVar.zzn(obj, this.zza);
        this.zza.zzg(i3);
        long j3 = this.zza.zzg.zza(i3).zzg;
        return 0L;
    }

    private final long zzw(Object obj) {
        for (int i3 = 0; i3 < this.zzo.size(); i3++) {
            zzkq zzkqVar = (zzkq) this.zzo.get(i3);
            if (zzkqVar.zzb.equals(obj)) {
                return zzkqVar.zzf.zza.zzd;
            }
        }
        return -1L;
    }

    @Nullable
    private final zzkr zzx(zzbv zzbvVar, zzkq zzkqVar, long j3) {
        long j4;
        zzkr zzkrVar = zzkqVar.zzf;
        long jZze = (zzkqVar.zze() + zzkrVar.zze) - j3;
        if (zzkrVar.zzg) {
            long j5 = 0;
            int iZzi = zzbvVar.zzi(zzbvVar.zza(zzkrVar.zza.zza), this.zza, this.zzb, this.zzf, this.zzg);
            if (iZzi != -1) {
                int i3 = zzbvVar.zzd(iZzi, this.zza, true).zzc;
                Object obj = this.zza.zzb;
                obj.getClass();
                long jZzw = zzkrVar.zza.zzd;
                if (zzbvVar.zze(i3, this.zzb, 0L).zzn == iZzi) {
                    Pair pairZzm = zzbvVar.zzm(this.zzb, this.zza, i3, C16907C.TIME_UNSET, Math.max(0L, jZze));
                    if (pairZzm != null) {
                        obj = pairZzm.first;
                        long jLongValue = ((Long) pairZzm.second).longValue();
                        zzkq zzkqVarZzg = zzkqVar.zzg();
                        if (zzkqVarZzg == null || !zzkqVarZzg.zzb.equals(obj)) {
                            jZzw = zzw(obj);
                            if (jZzw == -1) {
                                jZzw = this.zze;
                                this.zze = 1 + jZzw;
                            }
                        } else {
                            jZzw = zzkqVarZzg.zzf.zza.zzd;
                        }
                        j4 = jLongValue;
                        j5 = C16907C.TIME_UNSET;
                    }
                } else {
                    j4 = 0;
                }
                zzur zzurVarZzB = zzB(zzbvVar, obj, j4, jZzw, this.zzb, this.zza);
                if (j5 != C16907C.TIME_UNSET && zzkrVar.zzc != C16907C.TIME_UNSET) {
                    zzbvVar.zzn(zzkrVar.zza.zza, this.zza).zzb();
                    int i4 = this.zza.zzg.zzd;
                }
                return zzy(zzbvVar, zzurVarZzB, j5, j4);
            }
        } else {
            zzur zzurVar = zzkrVar.zza;
            zzbvVar.zzn(zzurVar.zza, this.zza);
            if (!zzurVar.zzb()) {
                int i5 = zzurVar.zze;
                if (i5 != -1) {
                    this.zza.zzj(i5);
                }
                zzbt zzbtVar = this.zza;
                int i6 = zzurVar.zze;
                int iZze = zzbtVar.zze(i6);
                zzbtVar.zzk(i6);
                if (iZze != this.zza.zza(zzurVar.zze)) {
                    return zzz(zzbvVar, zzurVar.zza, zzurVar.zze, iZze, zzkrVar.zze, zzurVar.zzd);
                }
                zzv(zzbvVar, zzurVar.zza, zzurVar.zze);
                return zzA(zzbvVar, zzurVar.zza, 0L, zzkrVar.zze, zzurVar.zzd);
            }
            int i7 = zzurVar.zzb;
            if (this.zza.zza(i7) != -1) {
                int iZza = this.zza.zzg.zza(i7).zza(zzurVar.zzc);
                if (iZza < 0) {
                    return zzz(zzbvVar, zzurVar.zza, i7, iZza, zzkrVar.zzc, zzurVar.zzd);
                }
                long jLongValue2 = zzkrVar.zzc;
                if (jLongValue2 == C16907C.TIME_UNSET) {
                    zzbu zzbuVar = this.zzb;
                    zzbt zzbtVar2 = this.zza;
                    Pair pairZzm2 = zzbvVar.zzm(zzbuVar, zzbtVar2, zzbtVar2.zzc, C16907C.TIME_UNSET, Math.max(0L, jZze));
                    if (pairZzm2 != null) {
                        jLongValue2 = ((Long) pairZzm2.second).longValue();
                    }
                }
                zzv(zzbvVar, zzurVar.zza, zzurVar.zzb);
                return zzA(zzbvVar, zzurVar.zza, Math.max(0L, jLongValue2), zzkrVar.zzc, zzurVar.zzd);
            }
        }
        return null;
    }

    private final zzkr zzy(zzbv zzbvVar, zzur zzurVar, long j3, long j4) {
        zzbvVar.zzn(zzurVar.zza, this.zza);
        return zzurVar.zzb() ? zzz(zzbvVar, zzurVar.zza, zzurVar.zzb, zzurVar.zzc, j3, zzurVar.zzd) : zzA(zzbvVar, zzurVar.zza, j4, j3, zzurVar.zzd);
    }

    private final zzkr zzz(zzbv zzbvVar, Object obj, int i3, int i4, long j3, long j4) {
        zzur zzurVar = new zzur(obj, i3, i4, j4);
        Object obj2 = zzurVar.zza;
        long jZzf = zzbvVar.zzn(obj2, this.zza).zzf(zzurVar.zzb, zzurVar.zzc);
        if (i4 == this.zza.zze(i3)) {
            this.zza.zzh();
        }
        this.zza.zzk(zzurVar.zzb);
        long jMax = 0;
        if (jZzf != C16907C.TIME_UNSET && jZzf <= 0) {
            jMax = Math.max(0L, (-1) + jZzf);
        }
        return new zzkr(zzurVar, jMax, j3, C16907C.TIME_UNSET, jZzf, false, false, false, false);
    }

    @Nullable
    public final zzkq zza() {
        zzkq zzkqVar = this.zzh;
        if (zzkqVar == null) {
            return null;
        }
        if (zzkqVar == this.zzi) {
            this.zzi = zzkqVar.zzg();
        }
        zzkqVar.zzn();
        int i3 = this.zzk - 1;
        this.zzk = i3;
        if (i3 == 0) {
            this.zzj = null;
            zzkq zzkqVar2 = this.zzh;
            this.zzl = zzkqVar2.zzb;
            this.zzm = zzkqVar2.zzf.zza.zzd;
        }
        this.zzh = this.zzh.zzg();
        zzC();
        return this.zzh;
    }

    public final zzkq zzb() {
        zzkq zzkqVar = this.zzi;
        zzdb.zzb(zzkqVar);
        this.zzi = zzkqVar.zzg();
        zzC();
        zzkq zzkqVar2 = this.zzi;
        zzdb.zzb(zzkqVar2);
        return zzkqVar2;
    }

    public final zzkq zzc(zzkr zzkrVar) {
        zzkq zzkqVarZzd;
        zzkq zzkqVar = this.zzj;
        long jZze = zzkqVar == null ? 1000000000000L : (zzkqVar.zze() + zzkqVar.zzf.zze) - zzkrVar.zzb;
        int i3 = 0;
        while (true) {
            if (i3 >= this.zzo.size()) {
                zzkqVarZzd = null;
                break;
            }
            zzkr zzkrVar2 = ((zzkq) this.zzo.get(i3)).zzf;
            if (zzo(zzkrVar2.zze, zzkrVar.zze) && zzkrVar2.zzb == zzkrVar.zzb && zzkrVar2.zza.equals(zzkrVar.zza)) {
                zzkqVarZzd = (zzkq) this.zzo.remove(i3);
                break;
            }
            i3++;
        }
        if (zzkqVarZzd == null) {
            zzkqVarZzd = zzkh.zzd(this.zzp.zza, zzkrVar, jZze);
        } else {
            zzkqVarZzd.zzf = zzkrVar;
            zzkqVarZzd.zzp(jZze);
        }
        zzkq zzkqVar2 = this.zzj;
        if (zzkqVar2 != null) {
            zzkqVar2.zzo(zzkqVarZzd);
        } else {
            this.zzh = zzkqVarZzd;
            this.zzi = zzkqVarZzd;
        }
        this.zzl = null;
        this.zzj = zzkqVarZzd;
        this.zzk++;
        zzC();
        return zzkqVarZzd;
    }

    @Nullable
    public final zzkq zzd() {
        return this.zzj;
    }

    @Nullable
    public final zzkq zze() {
        return this.zzh;
    }

    @Nullable
    public final zzkq zzf() {
        return this.zzi;
    }

    @Nullable
    public final zzkr zzg(long j3, zzlg zzlgVar) {
        zzkq zzkqVar = this.zzj;
        return zzkqVar == null ? zzy(zzlgVar.zza, zzlgVar.zzb, zzlgVar.zzc, zzlgVar.zzs) : zzx(zzlgVar.zza, zzkqVar, j3);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    public final zzkr zzh(zzbv zzbvVar, zzkr zzkrVar) {
        long j3;
        long jZzf;
        long j4;
        long j5;
        int i3;
        int i4;
        zzur zzurVar = zzkrVar.zza;
        boolean zZzG = zzG(zzurVar);
        boolean zZzE = zzE(zzbvVar, zzurVar);
        boolean zZzD = zzD(zzbvVar, zzurVar, zZzG);
        zzbvVar.zzn(zzkrVar.zza.zza, this.zza);
        if (zzurVar.zzb() || (i4 = zzurVar.zze) == -1) {
            j3 = -9223372036854775807L;
        } else {
            this.zza.zzg(i4);
            j3 = 0;
        }
        if (!zzurVar.zzb()) {
            if (j3 != C16907C.TIME_UNSET) {
                j4 = 0;
                j5 = 0;
            } else {
                jZzf = this.zza.zzd;
            }
            if (zzurVar.zzb()) {
                this.zza.zzk(zzurVar.zzb);
            } else {
                i3 = zzurVar.zze;
                if (i3 != -1) {
                    this.zza.zzk(i3);
                }
            }
            return new zzkr(zzurVar, zzkrVar.zzb, zzkrVar.zzc, j4, j5, false, zZzG, zZzE, zZzD);
        }
        jZzf = this.zza.zzf(zzurVar.zzb, zzurVar.zzc);
        j4 = j3;
        j5 = jZzf;
        if (zzurVar.zzb()) {
            this.zza.zzk(zzurVar.zzb);
        } else {
            i3 = zzurVar.zze;
            if (i3 != -1) {
                this.zza.zzk(i3);
            }
        }
        return new zzkr(zzurVar, zzkrVar.zzb, zzkrVar.zzc, j4, j5, false, zZzG, zZzE, zZzD);
    }

    public final zzur zzi(zzbv zzbvVar, Object obj, long j3) {
        long jZzw;
        int iZza;
        int i3 = zzbvVar.zzn(obj, this.zza).zzc;
        Object obj2 = this.zzl;
        if (obj2 == null || (iZza = zzbvVar.zza(obj2)) == -1 || zzbvVar.zzd(iZza, this.zza, false).zzc != i3) {
            zzkq zzkqVarZzg = this.zzh;
            while (true) {
                if (zzkqVarZzg == null) {
                    zzkq zzkqVarZzg2 = this.zzh;
                    while (true) {
                        if (zzkqVarZzg2 != null) {
                            int iZza2 = zzbvVar.zza(zzkqVarZzg2.zzb);
                            if (iZza2 != -1 && zzbvVar.zzd(iZza2, this.zza, false).zzc == i3) {
                                jZzw = zzkqVarZzg2.zzf.zza.zzd;
                                break;
                            }
                            zzkqVarZzg2 = zzkqVarZzg2.zzg();
                        } else {
                            jZzw = zzw(obj);
                            if (jZzw != -1) {
                                break;
                            }
                            jZzw = this.zze;
                            this.zze = 1 + jZzw;
                            if (this.zzh != null) {
                                break;
                            }
                            this.zzl = obj;
                            this.zzm = jZzw;
                            break;
                        }
                    }
                } else {
                    if (zzkqVarZzg.zzb.equals(obj)) {
                        jZzw = zzkqVarZzg.zzf.zza.zzd;
                        break;
                    }
                    zzkqVarZzg = zzkqVarZzg.zzg();
                }
            }
        } else {
            jZzw = this.zzm;
        }
        long j4 = jZzw;
        zzbvVar.zzn(obj, this.zza);
        zzbvVar.zze(this.zza.zzc, this.zzb, 0L);
        int iZza3 = zzbvVar.zza(obj);
        Object obj3 = obj;
        while (true) {
            zzbu zzbuVar = this.zzb;
            if (iZza3 < zzbuVar.zzn) {
                return zzB(zzbvVar, obj3, j3, j4, zzbuVar, this.zza);
            }
            zzbvVar.zzd(iZza3, this.zza, true);
            this.zza.zzb();
            zzbt zzbtVar = this.zza;
            if (zzbtVar.zzd(zzbtVar.zzd) != -1) {
                obj3 = this.zza.zzb;
                obj3.getClass();
            }
            iZza3--;
        }
    }

    public final void zzj() {
        if (this.zzk == 0) {
            return;
        }
        zzkq zzkqVarZzg = this.zzh;
        zzdb.zzb(zzkqVarZzg);
        this.zzl = zzkqVarZzg.zzb;
        this.zzm = zzkqVarZzg.zzf.zza.zzd;
        while (zzkqVarZzg != null) {
            zzkqVarZzg.zzn();
            zzkqVarZzg = zzkqVarZzg.zzg();
        }
        this.zzh = null;
        this.zzj = null;
        this.zzi = null;
        this.zzk = 0;
        zzC();
    }

    final /* synthetic */ void zzk(zzfzl zzfzlVar, zzur zzurVar) {
        this.zzc.zzT(zzfzlVar.zzi(), zzurVar);
    }

    public final void zzl(long j3) {
        zzkq zzkqVar = this.zzj;
        if (zzkqVar != null) {
            zzkqVar.zzm(j3);
        }
    }

    public final void zzm() {
        if (this.zzo.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < this.zzo.size(); i3++) {
            ((zzkq) this.zzo.get(i3)).zzn();
        }
        this.zzo = arrayList;
    }

    public final void zzn(zzbv zzbvVar, zziq zziqVar) {
        this.zzn = zziqVar;
        long j3 = zziqVar.zzb;
        zzm();
    }

    public final boolean zzp(zzup zzupVar) {
        zzkq zzkqVar = this.zzj;
        return zzkqVar != null && zzkqVar.zza == zzupVar;
    }

    public final boolean zzq(zzkq zzkqVar) {
        zzdb.zzb(zzkqVar);
        boolean z2 = false;
        if (zzkqVar.equals(this.zzj)) {
            return false;
        }
        this.zzj = zzkqVar;
        while (zzkqVar.zzg() != null) {
            zzkqVar = zzkqVar.zzg();
            zzkqVar.getClass();
            if (zzkqVar == this.zzi) {
                this.zzi = this.zzh;
                z2 = true;
            }
            zzkqVar.zzn();
            this.zzk--;
        }
        zzkq zzkqVar2 = this.zzj;
        zzkqVar2.getClass();
        zzkqVar2.zzo(null);
        zzC();
        return z2;
    }

    public final boolean zzr() {
        zzkq zzkqVar = this.zzj;
        if (zzkqVar != null) {
            return !zzkqVar.zzf.zzi && zzkqVar.zzr() && this.zzj.zzf.zze != C16907C.TIME_UNSET && this.zzk < 100;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    public final boolean zzs(zzbv zzbvVar, long j3, long j4) {
        zzkr zzkrVarZzh;
        boolean z2;
        zzkq zzkqVar = null;
        for (zzkq zzkqVarZzg = this.zzh; zzkqVarZzg != null; zzkqVarZzg = zzkqVarZzg.zzg()) {
            zzkr zzkrVar = zzkqVarZzg.zzf;
            if (zzkqVar == null) {
                zzkrVarZzh = zzh(zzbvVar, zzkrVar);
            } else {
                zzkr zzkrVarZzx = zzx(zzbvVar, zzkqVar, j3);
                if (zzkrVarZzx == null) {
                    return !zzq(zzkqVar);
                }
                if (zzkrVar.zzb != zzkrVarZzx.zzb || !zzkrVar.zza.equals(zzkrVarZzx.zza)) {
                    return !zzq(zzkqVar);
                }
                zzkrVarZzh = zzkrVarZzx;
            }
            zzkqVarZzg.zzf = zzkrVarZzh.zza(zzkrVar.zzc);
            if (!zzo(zzkrVar.zze, zzkrVarZzh.zze)) {
                zzkqVarZzg.zzq();
                long j5 = zzkrVarZzh.zze;
                long jZze = j5 == C16907C.TIME_UNSET ? Long.MAX_VALUE : j5 + zzkqVarZzg.zze();
                if (zzkqVarZzg == this.zzi) {
                    boolean z3 = zzkqVarZzg.zzf.zzf;
                    if (j4 == Long.MIN_VALUE || j4 >= jZze) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                return (zzq(zzkqVarZzg) || z2) ? false : true;
            }
            zzkqVar = zzkqVarZzg;
        }
        return true;
    }

    public final boolean zzt(zzbv zzbvVar, int i3) {
        this.zzf = i3;
        return zzF(zzbvVar);
    }

    public final boolean zzu(zzbv zzbvVar, boolean z2) {
        this.zzg = z2;
        return zzF(zzbvVar);
    }
}
