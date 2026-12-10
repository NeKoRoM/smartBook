package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.api.Service;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class zzkh implements Handler.Callback, zzuo, zzyi, zzle, zzie, zzlh {
    private static final long zza = zzen.zzv(10000);
    private zzke zzA;
    private boolean zzB;
    private boolean zzD;
    private boolean zzE;
    private boolean zzG;
    private boolean zzJ;
    private int zzK;

    @Nullable
    private zzkf zzL;
    private long zzM;
    private long zzN;
    private int zzO;
    private boolean zzP;

    @Nullable
    private zzig zzQ;
    private zziq zzS;
    private final zzjd zzT;
    private final zzia zzU;
    private final zzln[] zzb;
    private final Set zzc;
    private final zzlq[] zzd;
    private final boolean[] zze;
    private final zzyj zzf;
    private final zzyk zzg;
    private final zzkl zzh;
    private final zzyr zzi;
    private final zzdm zzj;

    @Nullable
    private final HandlerThread zzk;
    private final Looper zzl;
    private final zzbu zzm;
    private final zzbt zzn;
    private final long zzo;
    private final zzif zzp;
    private final ArrayList zzq;
    private final zzdc zzr;
    private final zzkt zzs;
    private final zzlf zzt;
    private final long zzu;
    private final zzoj zzv;
    private final zzlw zzw;
    private final zzdm zzx;
    private zzls zzy;
    private zzlg zzz;
    private int zzH = 0;
    private boolean zzI = false;
    private boolean zzC = false;
    private long zzR = C16907C.TIME_UNSET;
    private long zzF = C16907C.TIME_UNSET;

    public zzkh(zzln[] zzlnVarArr, zzyj zzyjVar, zzyk zzykVar, zzkl zzklVar, zzyr zzyrVar, int i3, boolean z2, zzlw zzlwVar, zzls zzlsVar, zzia zziaVar, long j3, boolean z3, boolean z4, Looper looper, zzdc zzdcVar, zzjd zzjdVar, zzoj zzojVar, @Nullable Looper looper2, zziq zziqVar) {
        this.zzT = zzjdVar;
        this.zzb = zzlnVarArr;
        this.zzf = zzyjVar;
        this.zzg = zzykVar;
        this.zzh = zzklVar;
        this.zzi = zzyrVar;
        this.zzy = zzlsVar;
        this.zzU = zziaVar;
        this.zzu = j3;
        this.zzr = zzdcVar;
        this.zzv = zzojVar;
        this.zzS = zziqVar;
        this.zzw = zzlwVar;
        this.zzo = zzklVar.zzb(zzojVar);
        zzklVar.zzg(zzojVar);
        zzbv zzbvVar = zzbv.zza;
        zzlg zzlgVarZzg = zzlg.zzg(zzykVar);
        this.zzz = zzlgVarZzg;
        this.zzA = new zzke(zzlgVarZzg);
        int length = zzlnVarArr.length;
        this.zzd = new zzlq[2];
        this.zze = new boolean[2];
        zzlp zzlpVarZze = zzyjVar.zze();
        for (int i4 = 0; i4 < 2; i4++) {
            zzlnVarArr[i4].zzv(i4, zzojVar, zzdcVar);
            this.zzd[i4] = zzlnVarArr[i4].zzm();
            this.zzd[i4].zzL(zzlpVarZze);
        }
        this.zzp = new zzif(this, zzdcVar);
        this.zzq = new ArrayList();
        this.zzc = Collections.newSetFromMap(new IdentityHashMap());
        this.zzm = new zzbu();
        this.zzn = new zzbt();
        zzyjVar.zzr(this, zzyrVar);
        this.zzP = true;
        zzdm zzdmVarZzd = zzdcVar.zzd(looper, null);
        this.zzx = zzdmVarZzd;
        this.zzs = new zzkt(zzlwVar, zzdmVarZzd, new zzjz(this), zziqVar);
        this.zzt = new zzlf(this, zzlwVar, zzdmVarZzd, zzojVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.zzk = handlerThread;
        handlerThread.start();
        Looper looper3 = handlerThread.getLooper();
        this.zzl = looper3;
        this.zzj = zzdcVar.zzd(looper3, this);
    }

    private final void zzA(int i3) throws zzig {
        zzln zzlnVar = this.zzb[i3];
        if (zzag(zzlnVar)) {
            zzK(i3, false);
            this.zzp.zzd(zzlnVar);
            zzan(zzlnVar);
            zzlnVar.zzr();
            this.zzK--;
        }
    }

    private final void zzB() throws zzig {
        int length = this.zzb.length;
        zzC(new boolean[2], this.zzs.zzf().zzf());
    }

    private final void zzC(boolean[] zArr, long j3) throws zzig {
        zzkq zzkqVarZzf = this.zzs.zzf();
        zzyk zzykVarZzi = zzkqVarZzf.zzi();
        int i3 = 0;
        while (true) {
            int length = this.zzb.length;
            if (i3 >= 2) {
                break;
            }
            if (!zzykVarZzi.zzb(i3) && this.zzc.remove(this.zzb[i3])) {
                this.zzb[i3].zzI();
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            int length2 = this.zzb.length;
            if (i4 >= 2) {
                zzkqVarZzf.zzg = true;
                return;
            }
            if (zzykVarZzi.zzb(i4)) {
                boolean z2 = zArr[i4];
                zzln zzlnVar = this.zzb[i4];
                if (!zzag(zzlnVar)) {
                    zzkt zzktVar = this.zzs;
                    zzkq zzkqVarZzf2 = zzktVar.zzf();
                    boolean z3 = zzkqVarZzf2 == zzktVar.zze();
                    zzyk zzykVarZzi2 = zzkqVarZzf2.zzi();
                    zzlr zzlrVar = zzykVarZzi2.zzb[i4];
                    zzad[] zzadVarArrZzal = zzal(zzykVarZzi2.zzc[i4]);
                    boolean z4 = zzaj() && this.zzz.zze == 3;
                    boolean z5 = !z2 && z4;
                    this.zzK++;
                    this.zzc.add(zzlnVar);
                    zzlnVar.zzs(zzlrVar, zzadVarArrZzal, zzkqVarZzf2.zzc[i4], this.zzM, z5, z3, j3, zzkqVarZzf2.zze(), zzkqVarZzf2.zzf.zza);
                    zzlnVar.zzu(11, new zzka(this));
                    this.zzp.zze(zzlnVar);
                    if (z4 && z3) {
                        zzlnVar.zzO();
                    }
                }
            }
            i4++;
        }
    }

    private final void zzD(IOException iOException, int i3) {
        zzkt zzktVar = this.zzs;
        zzig zzigVarZzc = zzig.zzc(iOException, i3);
        zzkq zzkqVarZze = zzktVar.zze();
        if (zzkqVarZze != null) {
            zzigVarZzc = zzigVarZzc.zza(zzkqVarZze.zzf.zza);
        }
        zzdt.zzd("ExoPlayerImplInternal", "Playback error", zzigVarZzc);
        zzX(false, false);
        this.zzz = this.zzz.zzd(zzigVarZzc);
    }

    private final void zzE(boolean z2) {
        zzkq zzkqVarZzd = this.zzs.zzd();
        zzur zzurVar = zzkqVarZzd == null ? this.zzz.zzb : zzkqVarZzd.zzf.zza;
        boolean zEquals = this.zzz.zzk.equals(zzurVar);
        if (!zEquals) {
            this.zzz = this.zzz.zza(zzurVar);
        }
        zzlg zzlgVar = this.zzz;
        zzlgVar.zzq = zzkqVarZzd == null ? zzlgVar.zzs : zzkqVarZzd.zzc();
        this.zzz.zzr = zzt();
        if ((!zEquals || z2) && zzkqVarZzd != null && zzkqVarZzd.zzd) {
            zzaa(zzkqVarZzd.zzf.zza, zzkqVarZzd.zzh(), zzkqVarZzd.zzi());
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:191:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:194:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:198:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:209:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:213:0x041c  */
    private final void zzF(zzbv zzbvVar, boolean z2) throws Throwable {
        zzur zzurVar;
        zzbt zzbtVar;
        zzbu zzbuVar;
        int i3;
        long j3;
        Object obj;
        int iZzg;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j4;
        boolean z7;
        long jZzv;
        boolean z8;
        boolean z9;
        boolean z10;
        zzur zzurVarZzh;
        long j5;
        int i4;
        boolean z11;
        int iZzg2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        long j6;
        long j7;
        boolean z17;
        long j8;
        boolean z18;
        zzlg zzlgVar = this.zzz;
        zzkf zzkfVar = this.zzL;
        int i5 = this.zzH;
        boolean z19 = this.zzI;
        if (zzbvVar.zzo()) {
            zzurVarZzh = zzlg.zzh();
            j5 = -9223372036854775807L;
            z8 = false;
            z9 = true;
            z10 = false;
            z7 = true;
            jZzv = 0;
            j3 = 0;
        } else {
            zzbt zzbtVar2 = this.zzn;
            zzur zzurVar2 = zzlgVar.zzb;
            Object obj2 = zzurVar2.zza;
            boolean zZzai = zzai(zzlgVar, zzbtVar2);
            long jLongValue = (zzlgVar.zzb.zzb() || zZzai) ? zzlgVar.zzc : zzlgVar.zzs;
            zzbu zzbuVar2 = this.zzm;
            if (zzkfVar != null) {
                zzurVar = zzurVar2;
                zzbtVar = zzbtVar2;
                Pair pairZzy = zzy(zzbvVar, zzkfVar, true, i5, z19, zzbuVar2, zzbtVar);
                if (pairZzy == null) {
                    iZzg2 = zzbvVar.zzg(z19);
                    jLongValue = jLongValue;
                    obj = obj2;
                    z13 = false;
                    z12 = false;
                    z14 = true;
                } else {
                    if (zzkfVar.zzc == C16907C.TIME_UNSET) {
                        iZzg2 = zzbvVar.zzn(pairZzy.first, zzbtVar).zzc;
                        jLongValue = jLongValue;
                        obj = obj2;
                        z11 = false;
                    } else {
                        Object obj3 = pairZzy.first;
                        jLongValue = ((Long) pairZzy.second).longValue();
                        obj = obj3;
                        z11 = true;
                        iZzg2 = -1;
                    }
                    z12 = zzlgVar.zze == 4;
                    z13 = z11;
                    z14 = false;
                }
                z3 = z12;
                z4 = z14;
                iZzg = iZzg2;
                zzbuVar = zzbuVar2;
                i3 = -1;
                j3 = 0;
                z5 = z13;
            } else {
                zzurVar = zzurVar2;
                zzbtVar = zzbtVar2;
                zzbuVar = zzbuVar2;
                if (zzlgVar.zza.zzo()) {
                    iZzg = zzbvVar.zzg(z19);
                    obj = obj2;
                    z3 = false;
                    z4 = false;
                    i3 = -1;
                } else if (zzbvVar.zza(obj2) == -1) {
                    i3 = -1;
                    int iZzb = zzb(zzbuVar, zzbtVar, i5, z19, obj2, zzlgVar.zza, zzbvVar);
                    if (iZzb == -1) {
                        iZzb = zzbvVar.zzg(z19);
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    iZzg = iZzb;
                    z4 = z6;
                    obj = obj2;
                    z3 = false;
                } else {
                    i3 = -1;
                    if (jLongValue == C16907C.TIME_UNSET) {
                        iZzg = zzbvVar.zzn(obj2, zzbtVar).zzc;
                        obj = obj2;
                        z3 = false;
                        z4 = false;
                    } else if (zZzai) {
                        zzlgVar.zza.zzn(zzurVar.zza, zzbtVar);
                        zzbuVar = zzbuVar;
                        j3 = 0;
                        if (zzlgVar.zza.zze(zzbtVar.zzc, zzbuVar, 0L).zzn == zzlgVar.zza.zza(zzurVar.zza)) {
                            Pair pairZzl = zzbvVar.zzl(zzbuVar, zzbtVar, zzbvVar.zzn(obj2, zzbtVar).zzc, jLongValue);
                            Object obj4 = pairZzl.first;
                            jLongValue = ((Long) pairZzl.second).longValue();
                            obj = obj4;
                        } else {
                            obj = obj2;
                            jLongValue = jLongValue;
                        }
                        iZzg = -1;
                        z3 = false;
                        z4 = false;
                        z5 = true;
                    } else {
                        zzbuVar = zzbuVar;
                        j3 = 0;
                        obj = obj2;
                        jLongValue = jLongValue;
                        iZzg = -1;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    }
                }
                z5 = false;
                j3 = 0;
            }
            if (iZzg != i3) {
                Pair pairZzl2 = zzbvVar.zzl(zzbuVar, zzbtVar, iZzg, C16907C.TIME_UNSET);
                Object obj5 = pairZzl2.first;
                long jLongValue2 = ((Long) pairZzl2.second).longValue();
                obj = obj5;
                j4 = jLongValue2;
                jLongValue = -9223372036854775807L;
            } else {
                j4 = jLongValue;
            }
            zzur zzurVarZzi = this.zzs.zzi(zzbvVar, obj, j4);
            int i6 = zzurVarZzi.zze;
            boolean z20 = zzurVar.zza.equals(obj) && !zzurVar.zzb() && !zzurVarZzi.zzb() && (i6 == i3 || ((i4 = zzurVar.zze) != i3 && i6 >= i4));
            zzbt zzbtVarZzn = zzbvVar.zzn(obj, zzbtVar);
            if (!zZzai && jLongValue == jLongValue && zzurVar.zza.equals(zzurVarZzi.zza)) {
                if (zzurVar.zzb()) {
                    zzbtVarZzn.zzk(zzurVar.zzb);
                }
                if (zzurVarZzi.zzb()) {
                    zzbtVarZzn.zzk(zzurVarZzi.zzb);
                }
            }
            z7 = true;
            if (true == z20) {
                zzurVarZzi = zzurVar;
            }
            if (zzurVarZzi.zzb()) {
                if (zzurVarZzi.equals(zzurVar)) {
                    j4 = zzlgVar.zzs;
                } else {
                    zzbvVar.zzn(zzurVarZzi.zza, zzbtVar);
                    if (zzurVarZzi.zzc == zzbtVar.zze(zzurVarZzi.zzb)) {
                        zzbtVar.zzh();
                    }
                    j4 = j3;
                }
            }
            jZzv = j4;
            z8 = z3;
            z9 = z4;
            z10 = z5;
            zzurVarZzh = zzurVarZzi;
            j5 = jLongValue;
        }
        boolean z21 = (this.zzz.zzb.equals(zzurVarZzh) && jZzv == this.zzz.zzs) ? false : true;
        int i7 = 2;
        if (z9) {
            try {
                if (this.zzz.zze != z7) {
                    try {
                        zzV(4);
                    } catch (Throwable th) {
                        th = th;
                        z16 = z10;
                        z15 = false;
                        zzlg zzlgVar2 = this.zzz;
                        zzbv zzbvVar2 = zzlgVar2.zza;
                        zzur zzurVar3 = zzlgVar2.zzb;
                        if (true != z16) {
                            j6 = C16907C.TIME_UNSET;
                        } else {
                            j6 = jZzv;
                        }
                        zzac(zzbvVar, zzurVarZzh, zzbvVar2, zzurVar3, j6, false);
                        if (z21) {
                            zzlg zzlgVar3 = this.zzz;
                            Object obj6 = zzlgVar3.zzb.zza;
                            zzbv zzbvVar3 = zzlgVar3.zza;
                            this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, (z21 || !z2 || zzbvVar3.zzo() || zzbvVar3.zzn(obj6, this.zzn).zzf) ? false : true, zzbvVar.zza(obj6) == -1 ? 4 : 3);
                        } else {
                            zzlg zzlgVar4 = this.zzz;
                            Object obj7 = zzlgVar4.zzb.zza;
                            zzbv zzbvVar4 = zzlgVar4.zza;
                            this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, (z21 || !z2 || zzbvVar4.zzo() || zzbvVar4.zzn(obj7, this.zzn).zzf) ? false : true, zzbvVar.zza(obj7) == -1 ? 4 : 3);
                        }
                        zzO();
                        zzQ(zzbvVar, this.zzz.zza);
                        this.zzz = this.zzz.zzf(zzbvVar);
                        if (!zzbvVar.zzo()) {
                            this.zzL = z15;
                        }
                        zzE(false);
                        this.zzj.zzi(2);
                        throw th;
                    }
                }
                zzN(false, false, false, z7);
            } catch (Throwable th2) {
                th = th2;
                z16 = z10;
                z15 = false;
                zzlg zzlgVar5 = this.zzz;
                zzbv zzbvVar5 = zzlgVar5.zza;
                zzur zzurVar4 = zzlgVar5.zzb;
                if (true != z16) {
                    j6 = C16907C.TIME_UNSET;
                } else {
                    j6 = jZzv;
                }
                zzac(zzbvVar, zzurVarZzh, zzbvVar5, zzurVar4, j6, false);
                if (z21) {
                    zzlg zzlgVar6 = this.zzz;
                    Object obj8 = zzlgVar6.zzb.zza;
                    zzbv zzbvVar6 = zzlgVar6.zza;
                    this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, (z21 || !z2 || zzbvVar6.zzo() || zzbvVar6.zzn(obj8, this.zzn).zzf) ? false : true, zzbvVar.zza(obj8) == -1 ? 4 : 3);
                } else {
                    zzlg zzlgVar7 = this.zzz;
                    Object obj9 = zzlgVar7.zzb.zza;
                    zzbv zzbvVar7 = zzlgVar7.zza;
                    this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, (z21 || !z2 || zzbvVar7.zzo() || zzbvVar7.zzn(obj9, this.zzn).zzf) ? false : true, zzbvVar.zza(obj9) == -1 ? 4 : 3);
                }
                zzO();
                zzQ(zzbvVar, this.zzz.zza);
                this.zzz = this.zzz.zzf(zzbvVar);
                if (!zzbvVar.zzo()) {
                    this.zzL = z15;
                }
                zzE(false);
                this.zzj.zzi(2);
                throw th;
            }
        }
        zzln[] zzlnVarArr = this.zzb;
        int length = zzlnVarArr.length;
        for (int i8 = 0; i8 < 2; i8++) {
            zzlnVarArr[i8].zzN(zzbvVar);
        }
        try {
            if (z21) {
                z17 = z10;
                if (!zzbvVar.zzo()) {
                    for (zzkq zzkqVarZze = this.zzs.zze(); zzkqVarZze != null; zzkqVarZze = zzkqVarZze.zzg()) {
                        if (zzkqVarZze.zzf.zza.equals(zzurVarZzh)) {
                            zzkqVarZze.zzf = this.zzs.zzh(zzbvVar, zzkqVarZze.zzf);
                            zzkqVarZze.zzq();
                        }
                    }
                    jZzv = zzv(zzurVarZzh, jZzv, z8);
                }
            } else {
                try {
                    zzkt zzktVar = this.zzs;
                    long j9 = this.zzM;
                    zzkq zzkqVarZzf = zzktVar.zzf();
                    if (zzkqVarZzf != null) {
                        long jZze = zzkqVarZzf.zze();
                        if (zzkqVarZzf.zzd) {
                            z17 = z10;
                            long jMax = jZze;
                            int i9 = 0;
                            while (true) {
                                try {
                                    zzln[] zzlnVarArr2 = this.zzb;
                                    int length2 = zzlnVarArr2.length;
                                    if (i9 >= i7) {
                                        j7 = j9;
                                        j8 = jMax;
                                        break;
                                    }
                                    if (zzag(zzlnVarArr2[i9]) && this.zzb[i9].zzp() == zzkqVarZzf.zzc[i9]) {
                                        j7 = j9;
                                        long jZzcX = this.zzb[i9].zzcX();
                                        jZze = Long.MIN_VALUE;
                                        if (jZzcX != Long.MIN_VALUE) {
                                            jMax = Math.max(jZzcX, jMax);
                                        }
                                    } else {
                                        j7 = j9;
                                    }
                                    i9++;
                                    j9 = j7;
                                    i7 = 2;
                                } catch (Throwable th3) {
                                    th = th3;
                                    z16 = z17;
                                    z15 = false;
                                    zzlg zzlgVar8 = this.zzz;
                                    zzbv zzbvVar8 = zzlgVar8.zza;
                                    zzur zzurVar5 = zzlgVar8.zzb;
                                    if (true != z16) {
                                        j6 = C16907C.TIME_UNSET;
                                    } else {
                                        j6 = jZzv;
                                    }
                                    zzac(zzbvVar, zzurVarZzh, zzbvVar8, zzurVar5, j6, false);
                                    if (z21 || j5 != this.zzz.zzc) {
                                        zzlg zzlgVar9 = this.zzz;
                                        Object obj10 = zzlgVar9.zzb.zza;
                                        zzbv zzbvVar9 = zzlgVar9.zza;
                                        this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, (z21 || !z2 || zzbvVar9.zzo() || zzbvVar9.zzn(obj10, this.zzn).zzf) ? false : true, zzbvVar.zza(obj10) == -1 ? 4 : 3);
                                    }
                                    zzO();
                                    zzQ(zzbvVar, this.zzz.zza);
                                    this.zzz = this.zzz.zzf(zzbvVar);
                                    if (!zzbvVar.zzo()) {
                                        this.zzL = z15;
                                    }
                                    zzE(false);
                                    this.zzj.zzi(2);
                                    throw th;
                                }
                            }
                        } else {
                            j7 = j9;
                            z17 = z10;
                        }
                        j8 = jZze;
                        break;
                    }
                    j7 = j9;
                    z17 = z10;
                    j8 = j3;
                    if (!zzktVar.zzs(zzbvVar, j7, j8)) {
                        zzS(false);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    boolean z22 = z10;
                    z16 = z22;
                    z15 = false;
                    zzlg zzlgVar10 = this.zzz;
                    zzbv zzbvVar10 = zzlgVar10.zza;
                    zzur zzurVar6 = zzlgVar10.zzb;
                    if (true != z16) {
                        j6 = C16907C.TIME_UNSET;
                    } else {
                        j6 = jZzv;
                    }
                    zzac(zzbvVar, zzurVarZzh, zzbvVar10, zzurVar6, j6, false);
                    if (z21) {
                        zzlg zzlgVar11 = this.zzz;
                        Object obj11 = zzlgVar11.zzb.zza;
                        zzbv zzbvVar11 = zzlgVar11.zza;
                        this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, (z21 || !z2 || zzbvVar11.zzo() || zzbvVar11.zzn(obj11, this.zzn).zzf) ? false : true, zzbvVar.zza(obj11) == -1 ? 4 : 3);
                    } else {
                        zzlg zzlgVar12 = this.zzz;
                        Object obj12 = zzlgVar12.zzb.zza;
                        zzbv zzbvVar12 = zzlgVar12.zza;
                        this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, (z21 || !z2 || zzbvVar12.zzo() || zzbvVar12.zzn(obj12, this.zzn).zzf) ? false : true, zzbvVar.zza(obj12) == -1 ? 4 : 3);
                    }
                    zzO();
                    zzQ(zzbvVar, this.zzz.zza);
                    this.zzz = this.zzz.zzf(zzbvVar);
                    if (!zzbvVar.zzo()) {
                        this.zzL = z15;
                    }
                    zzE(false);
                    this.zzj.zzi(2);
                    throw th;
                }
            }
            zzlg zzlgVar13 = this.zzz;
            zzac(zzbvVar, zzurVarZzh, zzlgVar13.zza, zzlgVar13.zzb, true != z17 ? C16907C.TIME_UNSET : jZzv, false);
            if (z21 || j5 != this.zzz.zzc) {
                zzlg zzlgVar14 = this.zzz;
                Object obj13 = zzlgVar14.zzb.zza;
                zzbv zzbvVar13 = zzlgVar14.zza;
                z18 = false;
                this.zzz = zzz(zzurVarZzh, jZzv, j5, this.zzz.zzd, z21 && z2 && !zzbvVar13.zzo() && !zzbvVar13.zzn(obj13, this.zzn).zzf, zzbvVar.zza(obj13) == -1 ? 4 : 3);
            } else {
                z18 = false;
            }
            zzO();
            zzQ(zzbvVar, this.zzz.zza);
            this.zzz = this.zzz.zzf(zzbvVar);
            if (!zzbvVar.zzo()) {
                this.zzL = null;
            }
            zzE(z18);
            this.zzj.zzi(2);
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private final void zzG(zzbj zzbjVar, boolean z2) throws zzig {
        zzH(zzbjVar, zzbjVar.zzb, true, z2);
    }

    private final void zzH(zzbj zzbjVar, float f3, boolean z2, boolean z3) throws zzig {
        int i3;
        zzkh zzkhVar = this;
        if (z2) {
            if (z3) {
                zzkhVar.zzA.zza(1);
            }
            zzlg zzlgVar = zzkhVar.zzz;
            zzkhVar = this;
            zzkhVar.zzz = new zzlg(zzlgVar.zza, zzlgVar.zzb, zzlgVar.zzc, zzlgVar.zzd, zzlgVar.zze, zzlgVar.zzf, zzlgVar.zzg, zzlgVar.zzh, zzlgVar.zzi, zzlgVar.zzj, zzlgVar.zzk, zzlgVar.zzl, zzlgVar.zzm, zzlgVar.zzn, zzbjVar, zzlgVar.zzq, zzlgVar.zzr, zzlgVar.zzs, zzlgVar.zzt, false);
        }
        float f4 = zzbjVar.zzb;
        zzkq zzkqVarZze = zzkhVar.zzs.zze();
        while (true) {
            i3 = 0;
            if (zzkqVarZze == null) {
                break;
            }
            zzyd[] zzydVarArr = zzkqVarZze.zzi().zzc;
            int length = zzydVarArr.length;
            while (i3 < length) {
                zzyd zzydVar = zzydVarArr[i3];
                i3++;
            }
            zzkqVarZze = zzkqVarZze.zzg();
        }
        zzln[] zzlnVarArr = zzkhVar.zzb;
        int length2 = zzlnVarArr.length;
        while (i3 < 2) {
            zzln zzlnVar = zzlnVarArr[i3];
            if (zzlnVar != null) {
                zzlnVar.zzM(f3, zzbjVar.zzb);
            }
            i3++;
        }
    }

    private final void zzI() {
        long jZze;
        long jZze2;
        boolean zZzh;
        if (zzaf()) {
            zzkq zzkqVarZzd = this.zzs.zzd();
            long jZzu = zzu(zzkqVarZzd.zzd());
            if (zzkqVarZzd == this.zzs.zze()) {
                jZze = this.zzM;
                jZze2 = zzkqVarZzd.zze();
            } else {
                jZze = this.zzM - zzkqVarZzd.zze();
                jZze2 = zzkqVarZzd.zzf.zzb;
            }
            zzkk zzkkVar = new zzkk(this.zzv, this.zzz.zza, zzkqVarZzd.zzf.zza, jZze - jZze2, jZzu, this.zzp.zzc().zzb, this.zzz.zzl, this.zzE, zzak(this.zzz.zza, zzkqVarZzd.zzf.zza) ? this.zzU.zzb() : C16907C.TIME_UNSET);
            boolean zZzh2 = this.zzh.zzh(zzkkVar);
            zzkq zzkqVarZze = this.zzs.zze();
            if (zZzh2 || !zzkqVarZze.zzd || jZzu >= 500000 || this.zzo <= 0) {
                zZzh = zZzh2;
            } else {
                zzkqVarZze.zza.zzj(this.zzz.zzs, false);
                zZzh = this.zzh.zzh(zzkkVar);
            }
        } else {
            zZzh = false;
        }
        this.zzG = zZzh;
        if (zZzh) {
            this.zzs.zzd().zzk(this.zzM, this.zzp.zzc().zzb, this.zzF);
        }
        zzZ();
    }

    private final void zzJ() {
        this.zzA.zzb(this.zzz);
        if (this.zzA.zze) {
            zzjd zzjdVar = this.zzT;
            zzjdVar.zza.zzO(this.zzA);
            this.zzA = new zzke(this.zzz);
        }
    }

    private final void zzK(final int i3, final boolean z2) {
        boolean[] zArr = this.zze;
        if (zArr[i3] != z2) {
            zArr[i3] = z2;
            this.zzx.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzjx
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzf(i3, z2);
                }
            });
        }
    }

    private final void zzL() throws zzig {
        int i3;
        float f3 = this.zzp.zzc().zzb;
        zzkt zzktVar = this.zzs;
        zzkq zzkqVarZze = zzktVar.zze();
        zzkq zzkqVarZzf = zzktVar.zzf();
        zzyk zzykVar = null;
        boolean z2 = true;
        while (zzkqVarZze != null && zzkqVarZze.zzd) {
            zzyk zzykVarZzj = zzkqVarZze.zzj(f3, this.zzz.zza);
            zzyk zzykVar2 = zzkqVarZze == this.zzs.zze() ? zzykVarZzj : zzykVar;
            zzyk zzykVarZzi = zzkqVarZze.zzi();
            boolean z3 = false;
            if (zzykVarZzi != null) {
                if (zzykVarZzi.zzc.length == zzykVarZzj.zzc.length) {
                    int i4 = 0;
                    while (true) {
                        if (i4 >= zzykVarZzj.zzc.length) {
                            if (zzkqVarZze != zzkqVarZzf) {
                                z3 = true;
                            }
                            z2 &= z3;
                            zzkqVarZze = zzkqVarZze.zzg();
                            zzykVar = zzykVar2;
                        } else if (zzykVarZzj.zza(zzykVarZzi, i4)) {
                            i4++;
                        }
                    }
                }
            }
            if (z2) {
                zzkt zzktVar2 = this.zzs;
                zzkq zzkqVarZze2 = zzktVar2.zze();
                boolean zZzq = zzktVar2.zzq(zzkqVarZze2);
                int length = this.zzb.length;
                boolean[] zArr = new boolean[2];
                zzykVar2.getClass();
                long jZzb = zzkqVarZze2.zzb(zzykVar2, this.zzz.zzs, zZzq, zArr);
                zzlg zzlgVar = this.zzz;
                boolean z4 = (zzlgVar.zze == 4 || jZzb == zzlgVar.zzs) ? false : true;
                zzlg zzlgVar2 = this.zzz;
                i3 = 2;
                this.zzz = zzz(zzlgVar2.zzb, jZzb, zzlgVar2.zzc, zzlgVar2.zzd, z4, 5);
                if (z4) {
                    zzP(jZzb);
                }
                int length2 = this.zzb.length;
                boolean[] zArr2 = new boolean[2];
                int i5 = 0;
                while (true) {
                    zzln[] zzlnVarArr = this.zzb;
                    int length3 = zzlnVarArr.length;
                    if (i5 >= 2) {
                        break;
                    }
                    zzln zzlnVar = zzlnVarArr[i5];
                    boolean zZzag = zzag(zzlnVar);
                    zArr2[i5] = zZzag;
                    zzwg zzwgVar = zzkqVarZze2.zzc[i5];
                    if (zZzag) {
                        if (zzwgVar != zzlnVar.zzp()) {
                            zzA(i5);
                        } else if (zArr[i5]) {
                            zzlnVar.zzJ(this.zzM);
                        }
                    }
                    i5++;
                }
                zzC(zArr2, this.zzM);
            } else {
                i3 = 2;
                this.zzs.zzq(zzkqVarZze);
                if (zzkqVarZze.zzd) {
                    zzkqVarZze.zza(zzykVarZzj, Math.max(zzkqVarZze.zzf.zzb, this.zzM - zzkqVarZze.zze()), false);
                }
            }
            zzE(true);
            if (this.zzz.zze != 4) {
                zzI();
                zzab();
                this.zzj.zzi(i3);
                return;
            }
            return;
        }
    }

    private final void zzM() throws zzig {
        zzL();
        zzS(true);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a1 A[PHI: r2 r6 r8
      0x00a1: PHI (r2v2 com.google.android.gms.internal.ads.zzur) = (r2v1 com.google.android.gms.internal.ads.zzur), (r2v11 com.google.android.gms.internal.ads.zzur) binds: [B:29:0x0076, B:31:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r6v4 long) = (r6v3 long), (r6v10 long) binds: [B:29:0x0076, B:31:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x00a1: PHI (r8v3 long) = (r8v2 long), (r8v5 long) binds: [B:29:0x0076, B:31:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec A[PHI: r0
      0x00ec: PHI (r0v11 com.google.android.gms.internal.ads.zzbv) = 
      (r0v10 com.google.android.gms.internal.ads.zzbv)
      (r0v10 com.google.android.gms.internal.ads.zzbv)
      (r0v16 com.google.android.gms.internal.ads.zzbv)
      (r0v16 com.google.android.gms.internal.ads.zzbv)
     binds: [B:35:0x00b0, B:37:0x00b4, B:39:0x00c5, B:41:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    private final void zzN(boolean z2, boolean z3, boolean z4, boolean z5) {
        zzln[] zzlnVarArr;
        long j3;
        long j4;
        zzbv zzbvVar;
        zzur zzurVar;
        this.zzj.zzf(2);
        this.zzQ = null;
        boolean z6 = true;
        zzad(false, true);
        this.zzp.zzi();
        this.zzM = 1000000000000L;
        int i3 = 0;
        while (true) {
            zzlnVarArr = this.zzb;
            int length = zzlnVarArr.length;
            if (i3 >= 2) {
                break;
            }
            try {
                zzA(i3);
            } catch (zzig | RuntimeException e3) {
                zzdt.zzd("ExoPlayerImplInternal", "Disable failed.", e3);
            }
            i3++;
        }
        if (z2) {
            for (int i4 = 0; i4 < 2; i4++) {
                zzln zzlnVar = zzlnVarArr[i4];
                if (this.zzc.remove(zzlnVar)) {
                    try {
                        zzlnVar.zzI();
                    } catch (RuntimeException e4) {
                        zzdt.zzd("ExoPlayerImplInternal", "Reset failed.", e4);
                    }
                }
            }
        }
        this.zzK = 0;
        zzlg zzlgVar = this.zzz;
        zzur zzurVar2 = zzlgVar.zzb;
        long jLongValue = zzlgVar.zzs;
        long j5 = (this.zzz.zzb.zzb() || zzai(this.zzz, this.zzn)) ? this.zzz.zzc : this.zzz.zzs;
        if (z3) {
            this.zzL = null;
            Pair pairZzx = zzx(this.zzz.zza);
            zzurVar2 = (zzur) pairZzx.first;
            jLongValue = ((Long) pairZzx.second).longValue();
            boolean zEquals = zzurVar2.equals(this.zzz.zzb);
            j5 = C16907C.TIME_UNSET;
            if (zEquals) {
                j3 = jLongValue;
                j4 = j5;
                z6 = false;
            } else {
                j3 = jLongValue;
                j4 = -9223372036854775807L;
            }
        } else {
            j3 = jLongValue;
            j4 = j5;
            z6 = false;
        }
        this.zzs.zzj();
        this.zzG = false;
        zzbv zzbvVarZzx = this.zzz.zza;
        if (z4 && (zzbvVarZzx instanceof zzll)) {
            zzbvVarZzx = ((zzll) zzbvVarZzx).zzx(this.zzt.zzq());
            if (zzurVar2.zzb != -1) {
                zzbvVarZzx.zzn(zzurVar2.zza, this.zzn);
                zzbt zzbtVar = this.zzn;
                zzbu zzbuVar = this.zzm;
                zzbvVarZzx.zze(zzbtVar.zzc, zzbuVar, 0L);
                if (zzbuVar.zzb()) {
                    zzbvVar = zzbvVarZzx;
                    zzurVar = new zzur(zzurVar2.zza, zzurVar2.zzd);
                } else {
                    zzbvVar = zzbvVarZzx;
                    zzurVar = zzurVar2;
                }
            } else {
                zzbvVar = zzbvVarZzx;
                zzurVar = zzurVar2;
            }
        } else {
            zzbvVar = zzbvVarZzx;
            zzurVar = zzurVar2;
        }
        zzlg zzlgVar2 = this.zzz;
        int i5 = zzlgVar2.zze;
        zzig zzigVar = z5 ? null : zzlgVar2.zzf;
        zzwr zzwrVar = z6 ? zzwr.zza : zzlgVar2.zzh;
        zzyk zzykVar = z6 ? this.zzg : zzlgVar2.zzi;
        List listZzn = z6 ? zzfzo.zzn() : zzlgVar2.zzj;
        zzlg zzlgVar3 = this.zzz;
        this.zzz = new zzlg(zzbvVar, zzurVar, j4, j3, i5, zzigVar, false, zzwrVar, zzykVar, listZzn, zzurVar, zzlgVar3.zzl, zzlgVar3.zzm, zzlgVar3.zzn, zzlgVar3.zzo, j3, 0L, j3, 0L, false);
        if (z4) {
            this.zzs.zzm();
            this.zzt.zzh();
        }
    }

    private final void zzO() {
        zzkq zzkqVarZze = this.zzs.zze();
        boolean z2 = false;
        if (zzkqVarZze != null && zzkqVarZze.zzf.zzh && this.zzC) {
            z2 = true;
        }
        this.zzD = z2;
    }

    private final void zzP(long j3) throws zzig {
        zzkq zzkqVarZze = this.zzs.zze();
        long jZze = j3 + (zzkqVarZze == null ? 1000000000000L : zzkqVarZze.zze());
        this.zzM = jZze;
        this.zzp.zzf(jZze);
        zzln[] zzlnVarArr = this.zzb;
        int length = zzlnVarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzln zzlnVar = zzlnVarArr[i3];
            if (zzag(zzlnVar)) {
                zzlnVar.zzJ(this.zzM);
            }
        }
        for (zzkq zzkqVarZze2 = this.zzs.zze(); zzkqVarZze2 != null; zzkqVarZze2 = zzkqVarZze2.zzg()) {
            for (zzyd zzydVar : zzkqVarZze2.zzi().zzc) {
            }
        }
    }

    private final void zzQ(zzbv zzbvVar, zzbv zzbvVar2) {
        if (zzbvVar.zzo() && zzbvVar2.zzo()) {
            return;
        }
        int size = this.zzq.size() - 1;
        if (size < 0) {
            Collections.sort(this.zzq);
        } else {
            Object obj = ((zzkd) this.zzq.get(size)).zzb;
            int i3 = zzen.zza;
            throw null;
        }
    }

    private final void zzR(long j3) {
        this.zzj.zzj(2, j3 + ((this.zzz.zze != 3 || zzaj()) ? zza : 1000L));
    }

    private final void zzS(boolean z2) throws zzig {
        zzur zzurVar = this.zzs.zze().zzf.zza;
        long jZzw = zzw(zzurVar, this.zzz.zzs, true, false);
        if (jZzw != this.zzz.zzs) {
            zzlg zzlgVar = this.zzz;
            this.zzz = zzz(zzurVar, jZzw, zzlgVar.zzc, zzlgVar.zzd, z2, 5);
        }
    }

    private final void zzT(zzbj zzbjVar) {
        this.zzj.zzf(16);
        this.zzp.zzg(zzbjVar);
    }

    private final void zzU(boolean z2, int i3, boolean z3, int i4) throws zzig {
        this.zzA.zza(z3 ? 1 : 0);
        this.zzz = this.zzz.zzc(z2, i4, i3);
        zzad(false, false);
        for (zzkq zzkqVarZze = this.zzs.zze(); zzkqVarZze != null; zzkqVarZze = zzkqVarZze.zzg()) {
            for (zzyd zzydVar : zzkqVarZze.zzi().zzc) {
            }
        }
        if (!zzaj()) {
            zzY();
            zzab();
            return;
        }
        int i5 = this.zzz.zze;
        if (i5 == 3) {
            this.zzp.zzh();
            zzW();
            this.zzj.zzi(2);
        } else if (i5 == 2) {
            this.zzj.zzi(2);
        }
    }

    private final void zzV(int i3) {
        zzlg zzlgVar = this.zzz;
        if (zzlgVar.zze != i3) {
            if (i3 != 2) {
                this.zzR = C16907C.TIME_UNSET;
            }
            this.zzz = zzlgVar.zze(i3);
        }
    }

    private final void zzW() throws zzig {
        zzkq zzkqVarZze = this.zzs.zze();
        if (zzkqVarZze == null) {
            return;
        }
        zzyk zzykVarZzi = zzkqVarZze.zzi();
        int i3 = 0;
        while (true) {
            int length = this.zzb.length;
            if (i3 >= 2) {
                return;
            }
            if (zzykVarZzi.zzb(i3) && this.zzb[i3].zzcV() == 1) {
                this.zzb[i3].zzO();
            }
            i3++;
        }
    }

    private final void zzX(boolean z2, boolean z3) {
        zzN(z2 || !this.zzJ, false, true, false);
        this.zzA.zza(z3 ? 1 : 0);
        this.zzh.zze(this.zzv);
        zzV(1);
    }

    private final void zzY() throws zzig {
        this.zzp.zzi();
        zzln[] zzlnVarArr = this.zzb;
        int length = zzlnVarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            zzln zzlnVar = zzlnVarArr[i3];
            if (zzag(zzlnVar)) {
                zzan(zzlnVar);
            }
        }
    }

    private final void zzZ() {
        zzkq zzkqVarZzd = this.zzs.zzd();
        boolean z2 = this.zzG || (zzkqVarZzd != null && zzkqVarZzd.zza.zzp());
        zzlg zzlgVar = this.zzz;
        if (z2 != zzlgVar.zzg) {
            this.zzz = new zzlg(zzlgVar.zza, zzlgVar.zzb, zzlgVar.zzc, zzlgVar.zzd, zzlgVar.zze, zzlgVar.zzf, z2, zzlgVar.zzh, zzlgVar.zzi, zzlgVar.zzj, zzlgVar.zzk, zzlgVar.zzl, zzlgVar.zzm, zzlgVar.zzn, zzlgVar.zzo, zzlgVar.zzq, zzlgVar.zzr, zzlgVar.zzs, zzlgVar.zzt, false);
        }
    }

    private final void zzaa(zzur zzurVar, zzwr zzwrVar, zzyk zzykVar) {
        zzbv zzbvVar = this.zzz.zza;
        zzyd[] zzydVarArr = zzykVar.zzc;
        this.zzh.zzf(this.zzv, zzbvVar, zzurVar, this.zzb, zzwrVar, zzydVarArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ae, code lost:
    
        r8 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzab() throws zzig {
        zzkd zzkdVar;
        zzkq zzkqVarZze = this.zzs.zze();
        if (zzkqVarZze == null) {
            return;
        }
        long jZzd = zzkqVarZze.zzd ? zzkqVarZze.zza.zzd() : -9223372036854775807L;
        if (jZzd != C16907C.TIME_UNSET) {
            if (!zzkqVarZze.zzr()) {
                this.zzs.zzq(zzkqVarZze);
                zzE(false);
                zzI();
            }
            zzP(jZzd);
            if (jZzd != this.zzz.zzs) {
                zzlg zzlgVar = this.zzz;
                this.zzz = zzz(zzlgVar.zzb, jZzd, zzlgVar.zzc, jZzd, true, 5);
            }
        } else {
            long jZzb = this.zzp.zzb(zzkqVarZze != this.zzs.zzf());
            this.zzM = jZzb;
            long jZze = jZzb - zzkqVarZze.zze();
            long j3 = this.zzz.zzs;
            if (!this.zzq.isEmpty() && !this.zzz.zzb.zzb()) {
                if (this.zzP) {
                    j3--;
                    this.zzP = false;
                }
                zzlg zzlgVar2 = this.zzz;
                int iZza = zzlgVar2.zza.zza(zzlgVar2.zzb.zza);
                int iMin = Math.min(this.zzO, this.zzq.size());
                if (iMin > 0) {
                    zzkdVar = (zzkd) this.zzq.get(iMin - 1);
                    while (zzkdVar != null && (iZza < 0 || (iZza == 0 && j3 < 0))) {
                        int i3 = iMin - 1;
                        if (i3 > 0) {
                            zzkdVar = (zzkd) this.zzq.get(iMin - 2);
                            iMin = i3;
                        } else {
                            iMin = i3;
                            zzkdVar = null;
                        }
                    }
                    if (iMin < this.zzq.size()) {
                    }
                    this.zzO = iMin;
                } else {
                    zzkdVar = null;
                }
            }
            if (this.zzp.zzj()) {
                boolean z2 = !this.zzA.zzc;
                zzlg zzlgVar3 = this.zzz;
                this.zzz = zzz(zzlgVar3.zzb, jZze, zzlgVar3.zzc, jZze, z2, 6);
            } else {
                zzlg zzlgVar4 = this.zzz;
                zzlgVar4.zzs = jZze;
                zzlgVar4.zzt = SystemClock.elapsedRealtime();
            }
        }
        this.zzz.zzq = this.zzs.zzd().zzc();
        this.zzz.zzr = zzt();
        zzlg zzlgVar5 = this.zzz;
        if (zzlgVar5.zzl && zzlgVar5.zze == 3 && zzak(zzlgVar5.zza, zzlgVar5.zzb)) {
            zzlg zzlgVar6 = this.zzz;
            if (zzlgVar6.zzo.zzb == 1.0f) {
                float fZza = this.zzU.zza(zzs(zzlgVar6.zza, zzlgVar6.zzb.zza, zzlgVar6.zzs), zzt());
                if (this.zzp.zzc().zzb != fZza) {
                    zzT(new zzbj(fZza, this.zzz.zzo.zzc));
                    zzH(this.zzz.zzo, this.zzp.zzc().zzb, false, false);
                }
            }
        }
    }

    private final void zzac(zzbv zzbvVar, zzur zzurVar, zzbv zzbvVar2, zzur zzurVar2, long j3, boolean z2) throws zzig {
        if (!zzak(zzbvVar, zzurVar)) {
            zzbj zzbjVar = zzurVar.zzb() ? zzbj.zza : this.zzz.zzo;
            if (this.zzp.zzc().equals(zzbjVar)) {
                return;
            }
            zzT(zzbjVar);
            zzH(this.zzz.zzo, zzbjVar.zzb, false, false);
            return;
        }
        zzbvVar.zze(zzbvVar.zzn(zzurVar.zza, this.zzn).zzc, this.zzm, 0L);
        zzia zziaVar = this.zzU;
        zzaq zzaqVar = this.zzm.zzj;
        int i3 = zzen.zza;
        zziaVar.zzd(zzaqVar);
        if (j3 != C16907C.TIME_UNSET) {
            this.zzU.zze(zzs(zzbvVar, zzurVar.zza, j3));
            return;
        }
        if (!Objects.equals(!zzbvVar2.zzo() ? zzbvVar2.zze(zzbvVar2.zzn(zzurVar2.zza, this.zzn).zzc, this.zzm, 0L).zzb : null, this.zzm.zzb) || z2) {
            this.zzU.zze(C16907C.TIME_UNSET);
        }
    }

    private final void zzad(boolean z2, boolean z3) {
        this.zzE = z2;
        long jElapsedRealtime = C16907C.TIME_UNSET;
        if (z2 && !z3) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.zzF = jElapsedRealtime;
    }

    private final synchronized void zzae(zzfxg zzfxgVar, long j3) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j3;
        boolean z2 = false;
        while (!Boolean.valueOf(((zzjw) zzfxgVar).zza.zzB).booleanValue() && j3 > 0) {
            try {
                wait(j3);
            } catch (InterruptedException unused) {
                z2 = true;
            }
            j3 = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    private final boolean zzaf() {
        zzkq zzkqVarZzd = this.zzs.zzd();
        if (zzkqVarZzd != null) {
            try {
                if (zzkqVarZzd.zzd) {
                    zzwg[] zzwgVarArr = zzkqVarZzd.zzc;
                    for (int i3 = 0; i3 < 2; i3++) {
                        zzwg zzwgVar = zzwgVarArr[i3];
                        if (zzwgVar != null) {
                            zzwgVar.zzd();
                        }
                    }
                } else {
                    zzkqVarZzd.zza.zzk();
                }
                return zzkqVarZzd.zzd() != Long.MIN_VALUE;
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private static boolean zzag(zzln zzlnVar) {
        return zzlnVar.zzcV() != 0;
    }

    private final boolean zzah() {
        zzkq zzkqVarZze = this.zzs.zze();
        long j3 = zzkqVarZze.zzf.zze;
        if (zzkqVarZze.zzd) {
            return j3 == C16907C.TIME_UNSET || this.zzz.zzs < j3 || !zzaj();
        }
        return false;
    }

    private static boolean zzai(zzlg zzlgVar, zzbt zzbtVar) {
        zzur zzurVar = zzlgVar.zzb;
        zzbv zzbvVar = zzlgVar.zza;
        return zzbvVar.zzo() || zzbvVar.zzn(zzurVar.zza, zzbtVar).zzf;
    }

    private final boolean zzaj() {
        zzlg zzlgVar = this.zzz;
        return zzlgVar.zzl && zzlgVar.zzn == 0;
    }

    private final boolean zzak(zzbv zzbvVar, zzur zzurVar) {
        if (!zzurVar.zzb() && !zzbvVar.zzo()) {
            zzbvVar.zze(zzbvVar.zzn(zzurVar.zza, this.zzn).zzc, this.zzm, 0L);
            if (this.zzm.zzb()) {
                zzbu zzbuVar = this.zzm;
                if (zzbuVar.zzi && zzbuVar.zzf != C16907C.TIME_UNSET) {
                    return true;
                }
            }
        }
        return false;
    }

    private static zzad[] zzal(zzyd zzydVar) {
        int iZzc = zzydVar != null ? zzydVar.zzc() : 0;
        zzad[] zzadVarArr = new zzad[iZzc];
        for (int i3 = 0; i3 < iZzc; i3++) {
            zzadVarArr[i3] = zzydVar.zzd(i3);
        }
        return zzadVarArr;
    }

    private static final void zzam(zzlj zzljVar) throws zzig {
        zzljVar.zzj();
        try {
            zzljVar.zzc().zzu(zzljVar.zza(), zzljVar.zzg());
        } finally {
            zzljVar.zzh(true);
        }
    }

    private static final void zzan(zzln zzlnVar) {
        if (zzlnVar.zzcV() == 2) {
            zzlnVar.zzP();
        }
    }

    private static final void zzao(zzln zzlnVar, long j3) {
        zzlnVar.zzK();
        if (zzlnVar instanceof zzwv) {
            throw null;
        }
    }

    static int zzb(zzbu zzbuVar, zzbt zzbtVar, int i3, boolean z2, Object obj, zzbv zzbvVar, zzbv zzbvVar2) {
        Object obj2 = zzbvVar.zze(zzbvVar.zzn(obj, zzbtVar).zzc, zzbuVar, 0L).zzb;
        for (int i4 = 0; i4 < zzbvVar2.zzc(); i4++) {
            if (zzbvVar2.zze(i4, zzbuVar, 0L).zzb.equals(obj2)) {
                return i4;
            }
        }
        int iZza = zzbvVar.zza(obj);
        int iZzb = zzbvVar.zzb();
        int iZzi = iZza;
        int iZza2 = -1;
        for (int i5 = 0; i5 < iZzb && iZza2 == -1; i5++) {
            iZzi = zzbvVar.zzi(iZzi, zzbtVar, zzbuVar, i3, z2);
            if (iZzi == -1) {
                iZza2 = -1;
                break;
            }
            iZza2 = zzbvVar2.zza(zzbvVar.zzf(iZzi));
        }
        if (iZza2 == -1) {
            return -1;
        }
        return zzbvVar2.zzd(iZza2, zzbtVar, false).zzc;
    }

    public static /* synthetic */ zzkq zzd(zzkh zzkhVar, zzkr zzkrVar, long j3) {
        zzkl zzklVar = zzkhVar.zzh;
        zzyj zzyjVar = zzkhVar.zzf;
        zzys zzysVarZzj = zzklVar.zzj();
        zzyk zzykVar = zzkhVar.zzg;
        return new zzkq(zzkhVar.zzd, j3, zzyjVar, zzysVarZzj, zzkhVar.zzt, zzkrVar, zzykVar);
    }

    static final /* synthetic */ void zzr(zzlj zzljVar) {
        try {
            zzam(zzljVar);
        } catch (zzig e3) {
            zzdt.zzd("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e3);
            throw new RuntimeException(e3);
        }
    }

    private final long zzs(zzbv zzbvVar, Object obj, long j3) {
        zzbvVar.zze(zzbvVar.zzn(obj, this.zzn).zzc, this.zzm, 0L);
        zzbu zzbuVar = this.zzm;
        if (zzbuVar.zzf != C16907C.TIME_UNSET && zzbuVar.zzb()) {
            zzbu zzbuVar2 = this.zzm;
            if (zzbuVar2.zzi) {
                long j4 = zzbuVar2.zzg;
                return zzen.zzs((j4 == C16907C.TIME_UNSET ? System.currentTimeMillis() : j4 + SystemClock.elapsedRealtime()) - this.zzm.zzf) - j3;
            }
        }
        return C16907C.TIME_UNSET;
    }

    private final long zzt() {
        return zzu(this.zzz.zzq);
    }

    private final long zzu(long j3) {
        zzkq zzkqVarZzd = this.zzs.zzd();
        if (zzkqVarZzd == null) {
            return 0L;
        }
        return Math.max(0L, j3 - (this.zzM - zzkqVarZzd.zze()));
    }

    private final long zzv(zzur zzurVar, long j3, boolean z2) throws zzig {
        zzkt zzktVar = this.zzs;
        return zzw(zzurVar, j3, zzktVar.zze() != zzktVar.zzf(), z2);
    }

    private final long zzw(zzur zzurVar, long j3, boolean z2, boolean z3) throws zzig {
        zzY();
        zzad(false, true);
        if (z3 || this.zzz.zze == 3) {
            zzV(2);
        }
        zzkq zzkqVarZze = this.zzs.zze();
        zzkq zzkqVarZzg = zzkqVarZze;
        while (zzkqVarZzg != null && !zzurVar.equals(zzkqVarZzg.zzf.zza)) {
            zzkqVarZzg = zzkqVarZzg.zzg();
        }
        if (z2 || zzkqVarZze != zzkqVarZzg || (zzkqVarZzg != null && zzkqVarZzg.zze() + j3 < 0)) {
            int i3 = 0;
            while (true) {
                int length = this.zzb.length;
                if (i3 >= 2) {
                    break;
                }
                zzA(i3);
                i3++;
            }
            if (zzkqVarZzg != null) {
                while (this.zzs.zze() != zzkqVarZzg) {
                    this.zzs.zza();
                }
                this.zzs.zzq(zzkqVarZzg);
                zzkqVarZzg.zzp(1000000000000L);
                zzB();
            }
        }
        if (zzkqVarZzg != null) {
            this.zzs.zzq(zzkqVarZzg);
            if (!zzkqVarZzg.zzd) {
                zzkqVarZzg.zzf = zzkqVarZzg.zzf.zzb(j3);
            } else if (zzkqVarZzg.zze) {
                j3 = zzkqVarZzg.zza.zze(j3);
                zzkqVarZzg.zza.zzj(j3 - this.zzo, false);
            }
            zzP(j3);
            zzI();
        } else {
            this.zzs.zzj();
            zzP(j3);
        }
        zzE(false);
        this.zzj.zzi(2);
        return j3;
    }

    private final Pair zzx(zzbv zzbvVar) {
        long j3 = 0;
        if (zzbvVar.zzo()) {
            return Pair.create(zzlg.zzh(), 0L);
        }
        Pair pairZzl = zzbvVar.zzl(this.zzm, this.zzn, zzbvVar.zzg(this.zzI), C16907C.TIME_UNSET);
        zzur zzurVarZzi = this.zzs.zzi(zzbvVar, pairZzl.first, 0L);
        long jLongValue = ((Long) pairZzl.second).longValue();
        if (zzurVarZzi.zzb()) {
            zzbvVar.zzn(zzurVarZzi.zza, this.zzn);
            if (zzurVarZzi.zzc == this.zzn.zze(zzurVarZzi.zzb)) {
                this.zzn.zzh();
            }
        } else {
            j3 = jLongValue;
        }
        return Pair.create(zzurVarZzi, Long.valueOf(j3));
    }

    @Nullable
    private static Pair zzy(zzbv zzbvVar, zzkf zzkfVar, boolean z2, int i3, boolean z3, zzbu zzbuVar, zzbt zzbtVar) {
        zzbv zzbvVar2 = zzkfVar.zza;
        if (zzbvVar.zzo()) {
            return null;
        }
        zzbv zzbvVar3 = true == zzbvVar2.zzo() ? zzbvVar : zzbvVar2;
        try {
            Pair pairZzl = zzbvVar3.zzl(zzbuVar, zzbtVar, zzkfVar.zzb, zzkfVar.zzc);
            if (zzbvVar.equals(zzbvVar3)) {
                return pairZzl;
            }
            if (zzbvVar.zza(pairZzl.first) != -1) {
                return (zzbvVar3.zzn(pairZzl.first, zzbtVar).zzf && zzbvVar3.zze(zzbtVar.zzc, zzbuVar, 0L).zzn == zzbvVar3.zza(pairZzl.first)) ? zzbvVar.zzl(zzbuVar, zzbtVar, zzbvVar.zzn(pairZzl.first, zzbtVar).zzc, zzkfVar.zzc) : pairZzl;
            }
            int iZzb = zzb(zzbuVar, zzbtVar, i3, z3, pairZzl.first, zzbvVar3, zzbvVar);
            if (iZzb != -1) {
                return zzbvVar.zzl(zzbuVar, zzbtVar, iZzb, C16907C.TIME_UNSET);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00eb  */
    @CheckResult
    private final zzlg zzz(zzur zzurVar, long j3, long j4, long j5, boolean z2, int i3) {
        List listZzn;
        zzyk zzykVar;
        zzwr zzwrVar;
        int i4 = 0;
        this.zzP = (!this.zzP && j3 == this.zzz.zzs && zzurVar.equals(this.zzz.zzb)) ? false : true;
        zzO();
        zzlg zzlgVar = this.zzz;
        zzwr zzwrVarZzh = zzlgVar.zzh;
        zzyk zzykVarZzi = zzlgVar.zzi;
        List list = zzlgVar.zzj;
        if (!this.zzt.zzj()) {
            if (zzurVar.equals(this.zzz.zzb)) {
                listZzn = list;
            } else {
                zzykVar = this.zzg;
                zzwrVar = zzwr.zza;
                listZzn = zzfzo.zzn();
            }
            if (z2) {
                this.zzA.zzc(i3);
            }
            return this.zzz.zzb(zzurVar, j3, j4, j5, zzt(), zzwrVar, zzykVar, listZzn);
        }
        zzkq zzkqVarZze = this.zzs.zze();
        zzwrVarZzh = zzkqVarZze == null ? zzwr.zza : zzkqVarZze.zzh();
        zzykVarZzi = zzkqVarZze == null ? this.zzg : zzkqVarZze.zzi();
        zzyd[] zzydVarArr = zzykVarZzi.zzc;
        zzfzl zzfzlVar = new zzfzl();
        boolean z3 = false;
        for (zzyd zzydVar : zzydVarArr) {
            if (zzydVar != null) {
                zzbd zzbdVar = zzydVar.zzd(0).zzl;
                if (zzbdVar == null) {
                    zzfzlVar.zzf(new zzbd(C16907C.TIME_UNSET, new zzbc[0]));
                } else {
                    zzfzlVar.zzf(zzbdVar);
                    z3 = true;
                }
            }
        }
        zzfzo zzfzoVarZzi = z3 ? zzfzlVar.zzi() : zzfzo.zzn();
        if (zzkqVarZze != null) {
            zzkr zzkrVar = zzkqVarZze.zzf;
            if (zzkrVar.zzc != j4) {
                zzkqVarZze.zzf = zzkrVar.zza(j4);
            }
        }
        zzkq zzkqVarZze2 = this.zzs.zze();
        if (zzkqVarZze2 != null) {
            zzyk zzykVarZzi2 = zzkqVarZze2.zzi();
            while (true) {
                int length = this.zzb.length;
                if (i4 >= 2) {
                    break;
                }
                if (zzykVarZzi2.zzb(i4)) {
                    if (this.zzb[i4].zzb() != 1) {
                        break;
                    }
                    int i5 = zzykVarZzi2.zzb[i4].zzb;
                }
                i4++;
            }
        }
        listZzn = zzfzoVarZzi;
        zzwrVar = zzwrVarZzh;
        zzykVar = zzykVarZzi;
        if (z2) {
            this.zzA.zzc(i3);
        }
        return this.zzz.zzb(zzurVar, j3, j4, j5, zzt(), zzwrVar, zzykVar, listZzn);
    }

    /* JADX WARN: Code duplicated, block: B:233:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:355:0x071d  */
    /* JADX WARN: Code duplicated, block: B:434:0x085e A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:436:0x0865 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:438:0x0869 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:440:0x086f  */
    /* JADX WARN: Code duplicated, block: B:441:0x0872  */
    /* JADX WARN: Code duplicated, block: B:442:0x0874  */
    /* JADX WARN: Code duplicated, block: B:443:0x0876 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:445:0x087a A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:447:0x088e A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:448:0x0897  */
    /* JADX WARN: Code duplicated, block: B:454:0x08ad  */
    /* JADX WARN: Code duplicated, block: B:460:0x08be  */
    /* JADX WARN: Code duplicated, block: B:468:0x0910 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:469:0x091d A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:471:0x0924 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:473:0x0928 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:475:0x092e  */
    /* JADX WARN: Code duplicated, block: B:476:0x092f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:477:0x0931 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:479:0x0941 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:481:0x0949 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:483:0x0953 A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, LOOP:7: B:482:0x0951->B:483:0x0953, LOOP_END, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:512:0x09cb A[Catch: RuntimeException -> 0x0049, IOException -> 0x004d, zztr -> 0x0051, zzge -> 0x0055, zzbh -> 0x0059, zzri -> 0x005d, zzig -> 0x0061, TryCatch #8 {zzbh -> 0x0059, zzge -> 0x0055, zzig -> 0x0061, zzri -> 0x005d, zztr -> 0x0051, IOException -> 0x004d, RuntimeException -> 0x0049, blocks: (B:3:0x0006, B:4:0x0013, B:6:0x0017, B:10:0x0033, B:26:0x0065, B:27:0x0075, B:28:0x008c, B:29:0x0090, B:30:0x0094, B:34:0x009b, B:36:0x00a4, B:38:0x00b2, B:39:0x00b9, B:40:0x00c3, B:41:0x00d7, B:42:0x00ef, B:43:0x0105, B:45:0x0114, B:46:0x0118, B:47:0x0129, B:49:0x0138, B:50:0x0154, B:51:0x0167, B:52:0x0170, B:54:0x0182, B:55:0x018e, B:56:0x019e, B:58:0x01aa, B:61:0x01b5, B:62:0x01bc, B:63:0x01c7, B:67:0x01ce, B:69:0x01d6, B:71:0x01da, B:73:0x01e0, B:75:0x01e8, B:77:0x01f0, B:78:0x01f3, B:80:0x01f8, B:87:0x0205, B:88:0x0206, B:92:0x020d, B:94:0x021b, B:95:0x021e, B:96:0x0223, B:98:0x0233, B:99:0x0236, B:100:0x023b, B:101:0x0240, B:103:0x024c, B:104:0x0258, B:106:0x0264, B:108:0x0290, B:109:0x02b0, B:118:0x02dc, B:120:0x02e0, B:121:0x02e3, B:128:0x02ee, B:140:0x0302, B:141:0x0307, B:142:0x030f, B:143:0x0321, B:145:0x0348, B:208:0x045f, B:192:0x042c, B:191:0x0428, B:212:0x046b, B:213:0x0479, B:146:0x036a, B:150:0x037d, B:152:0x038d, B:154:0x03a4, B:156:0x03ad, B:214:0x047a, B:216:0x048f, B:219:0x049e, B:221:0x04ad, B:223:0x04b9, B:225:0x04ce, B:226:0x04d3, B:227:0x04d7, B:229:0x04db, B:231:0x04e8, B:303:0x0645, B:305:0x064d, B:307:0x0655, B:310:0x065a, B:311:0x0666, B:313:0x066c, B:315:0x0674, B:318:0x0684, B:320:0x068a, B:321:0x06a8, B:323:0x06ae, B:325:0x06b3, B:327:0x06b8, B:329:0x06bc, B:369:0x076c, B:370:0x0770, B:375:0x077c, B:377:0x0784, B:378:0x078b, B:380:0x0799, B:381:0x07b3, B:383:0x07b9, B:385:0x07c1, B:417:0x0818, B:386:0x07c8, B:388:0x07d3, B:392:0x07dc, B:397:0x07eb, B:403:0x07f8, B:405:0x07fe, B:409:0x0807, B:415:0x0813, B:420:0x082b, B:422:0x0831, B:426:0x0839, B:428:0x0841, B:430:0x0845, B:431:0x0850, B:433:0x0856, B:487:0x0965, B:490:0x096d, B:492:0x0972, B:494:0x097a, B:496:0x0988, B:497:0x098f, B:498:0x0993, B:500:0x0999, B:502:0x09a2, B:504:0x09a8, B:506:0x09ae, B:513:0x09cd, B:515:0x09d3, B:519:0x09dd, B:530:0x09f7, B:527:0x09ee, B:529:0x09f2, B:507:0x09b5, B:510:0x09c3, B:511:0x09ca, B:512:0x09cb, B:434:0x085e, B:436:0x0865, B:438:0x0869, B:466:0x0904, B:468:0x0910, B:443:0x0876, B:445:0x087a, B:447:0x088e, B:449:0x0899, B:451:0x08a5, B:455:0x08ae, B:457:0x08b8, B:463:0x08c3, B:469:0x091d, B:471:0x0924, B:473:0x0928, B:477:0x0931, B:479:0x0941, B:481:0x0949, B:483:0x0953, B:484:0x0958, B:485:0x095d, B:486:0x0962, B:419:0x0822, B:332:0x06c6, B:334:0x06ca, B:336:0x06d2, B:338:0x06d8, B:340:0x06e2, B:343:0x06e8, B:344:0x06eb, B:346:0x06f3, B:348:0x0705, B:350:0x070d, B:352:0x0715, B:356:0x071e, B:358:0x0742, B:359:0x0745, B:360:0x0750, B:362:0x0756, B:364:0x075c, B:365:0x0763, B:368:0x076b, B:234:0x04f9, B:236:0x04ff, B:239:0x050c, B:242:0x0517, B:244:0x051c, B:247:0x052a, B:249:0x0530, B:250:0x0538, B:251:0x053b, B:253:0x0543, B:255:0x0551, B:257:0x058e, B:259:0x0598, B:262:0x05a3, B:264:0x05ab, B:265:0x05ae, B:266:0x05b1, B:268:0x05b7, B:270:0x05c6, B:272:0x05cc, B:274:0x05d6, B:276:0x05e0, B:278:0x05f1, B:280:0x05f7, B:281:0x0602, B:282:0x0605, B:284:0x060b, B:287:0x0610, B:289:0x0616, B:291:0x061e, B:293:0x0624, B:295:0x062a, B:299:0x0638, B:301:0x063f, B:302:0x0642, B:230:0x04e5, B:531:0x09fc, B:535:0x0a03, B:129:0x02ef, B:131:0x02f3, B:132:0x02f6, B:135:0x02fd, B:139:0x0301), top: B:599:0x0006 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:481:0x0949, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z2;
        int i3;
        zzkq zzkqVarZzf;
        long j3;
        long j4;
        long j5;
        boolean z3;
        boolean z4;
        zzlg zzlgVar;
        zzkq zzkqVarZze;
        int i4;
        zzkq zzkqVarZze2;
        long jZzb;
        zzkq zzkqVarZzd;
        boolean z5;
        boolean z6;
        zzkq zzkqVarZze3;
        zzkq zzkqVarZzg;
        boolean z7;
        zzkr zzkrVarZzg;
        long jLongValue;
        long j6;
        zzur zzurVarZzi;
        boolean z8;
        Throwable th;
        long j7;
        long jZza;
        long j8;
        zzlg zzlgVar2;
        int i5;
        zzlg zzlgVarZzz;
        try {
            int i6 = -1;
            switch (message.what) {
                case 1:
                    boolean z9 = message.arg1 != 0;
                    int i7 = message.arg2;
                    zzU(z9, i7 >> 4, true, i7 & 15);
                    break;
                case 2:
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    this.zzj.zzf(2);
                    if (this.zzz.zza.zzo() || !this.zzt.zzj()) {
                        j3 = jUptimeMillis;
                        j4 = -9223372036854775807L;
                    } else {
                        this.zzs.zzl(this.zzM);
                        if (this.zzs.zzr() && (zzkrVarZzg = this.zzs.zzg(this.zzM, this.zzz)) != null) {
                            zzkq zzkqVarZzc = this.zzs.zzc(zzkrVarZzg);
                            zzkqVarZzc.zza.zzl(this, zzkrVarZzg.zzb);
                            if (this.zzs.zze() == zzkqVarZzc) {
                                zzP(zzkrVarZzg.zzb);
                            }
                            zzE(false);
                        }
                        if (this.zzG) {
                            this.zzG = zzaf();
                            zzZ();
                        } else {
                            zzI();
                        }
                        zzkq zzkqVarZzf2 = this.zzs.zzf();
                        if (zzkqVarZzf2 == null) {
                            j3 = jUptimeMillis;
                            j4 = C16907C.TIME_UNSET;
                        } else if (zzkqVarZzf2.zzg() == null || this.zzD) {
                            j3 = jUptimeMillis;
                            j4 = C16907C.TIME_UNSET;
                            if (zzkqVarZzf2.zzf.zzi || this.zzD) {
                                int i8 = 0;
                                while (true) {
                                    zzln[] zzlnVarArr = this.zzb;
                                    int length = zzlnVarArr.length;
                                    if (i8 < 2) {
                                        zzln zzlnVar = zzlnVarArr[i8];
                                        zzwg zzwgVar = zzkqVarZzf2.zzc[i8];
                                        if (zzwgVar != null && zzlnVar.zzp() == zzwgVar && zzlnVar.zzQ()) {
                                            long j9 = zzkqVarZzf2.zzf.zze;
                                            zzao(zzlnVar, (j9 == C16907C.TIME_UNSET || j9 == Long.MIN_VALUE) ? -9223372036854775807L : zzkqVarZzf2.zze() + j9);
                                        }
                                        i8++;
                                    }
                                }
                            }
                        } else {
                            zzkq zzkqVarZzf3 = this.zzs.zzf();
                            if (zzkqVarZzf3.zzd) {
                                int i9 = 0;
                                while (true) {
                                    zzln[] zzlnVarArr2 = this.zzb;
                                    int length2 = zzlnVarArr2.length;
                                    if (i9 < 2) {
                                        zzln zzlnVar2 = zzlnVarArr2[i9];
                                        zzwg zzwgVar2 = zzkqVarZzf3.zzc[i9];
                                        if (zzlnVar2.zzp() == zzwgVar2) {
                                            if (zzwgVar2 == null || zzlnVar2.zzQ()) {
                                                i9++;
                                            } else {
                                                zzkqVarZzf3.zzg();
                                                boolean z10 = zzkqVarZzf3.zzf.zzf;
                                            }
                                        }
                                    } else if (zzkqVarZzf2.zzg().zzd || this.zzM >= zzkqVarZzf2.zzg().zzf()) {
                                        zzyk zzykVarZzi = zzkqVarZzf2.zzi();
                                        zzkq zzkqVarZzb = this.zzs.zzb();
                                        zzyk zzykVarZzi2 = zzkqVarZzb.zzi();
                                        zzbv zzbvVar = this.zzz.zza;
                                        zzur zzurVar = zzkqVarZzb.zzf.zza;
                                        zzur zzurVar2 = zzkqVarZzf2.zzf.zza;
                                        j3 = jUptimeMillis;
                                        j4 = C16907C.TIME_UNSET;
                                        zzac(zzbvVar, zzurVar, zzbvVar, zzurVar2, C16907C.TIME_UNSET, false);
                                        if (!zzkqVarZzb.zzd || zzkqVarZzb.zza.zzd() == C16907C.TIME_UNSET) {
                                            int i10 = 0;
                                            while (true) {
                                                int length3 = this.zzb.length;
                                                if (i10 < 2) {
                                                    boolean zZzb = zzykVarZzi.zzb(i10);
                                                    boolean zZzb2 = zzykVarZzi2.zzb(i10);
                                                    if (zZzb && !this.zzb[i10].zzR()) {
                                                        this.zzd[i10].zzb();
                                                        zzlr zzlrVar = zzykVarZzi.zzb[i10];
                                                        zzlr zzlrVar2 = zzykVarZzi2.zzb[i10];
                                                        if (!zZzb2 || !zzlrVar2.equals(zzlrVar)) {
                                                            zzao(this.zzb[i10], zzkqVarZzb.zzf());
                                                        }
                                                    }
                                                    i10++;
                                                }
                                            }
                                        } else {
                                            long jZzf = zzkqVarZzb.zzf();
                                            zzln[] zzlnVarArr3 = this.zzb;
                                            int length4 = zzlnVarArr3.length;
                                            for (int i11 = 0; i11 < 2; i11++) {
                                                zzln zzlnVar3 = zzlnVarArr3[i11];
                                                if (zzlnVar3.zzp() != null) {
                                                    zzao(zzlnVar3, jZzf);
                                                }
                                            }
                                            if (!zzkqVarZzb.zzr()) {
                                                this.zzs.zzq(zzkqVarZzb);
                                                zzE(false);
                                                zzI();
                                            }
                                        }
                                    }
                                    j3 = jUptimeMillis;
                                    j4 = C16907C.TIME_UNSET;
                                }
                            } else {
                                j3 = jUptimeMillis;
                                j4 = C16907C.TIME_UNSET;
                            }
                        }
                        zzkq zzkqVarZzf4 = this.zzs.zzf();
                        if (zzkqVarZzf4 != null && this.zzs.zze() != zzkqVarZzf4 && !zzkqVarZzf4.zzg) {
                            zzkq zzkqVarZzf5 = this.zzs.zzf();
                            zzyk zzykVarZzi3 = zzkqVarZzf5.zzi();
                            int i12 = 0;
                            boolean z11 = false;
                            while (true) {
                                zzln[] zzlnVarArr4 = this.zzb;
                                int length5 = zzlnVarArr4.length;
                                if (i12 < 2) {
                                    zzln zzlnVar4 = zzlnVarArr4[i12];
                                    if (zzag(zzlnVar4)) {
                                        zzwg zzwgVarZzp = zzlnVar4.zzp();
                                        zzwg zzwgVar3 = zzkqVarZzf5.zzc[i12];
                                        if (!zzykVarZzi3.zzb(i12) || zzwgVarZzp != zzwgVar3) {
                                            if (!zzlnVar4.zzR()) {
                                                zzlnVar4.zzH(zzal(zzykVarZzi3.zzc[i12]), zzkqVarZzf5.zzc[i12], zzkqVarZzf5.zzf(), zzkqVarZzf5.zze(), zzkqVarZzf5.zzf.zza);
                                            } else if (zzlnVar4.zzW()) {
                                                zzA(i12);
                                            } else {
                                                z11 = true;
                                            }
                                        }
                                    }
                                    i12++;
                                } else if (!z11) {
                                    zzB();
                                }
                            }
                        }
                        boolean z12 = false;
                        while (zzaj() && !this.zzD && (zzkqVarZze3 = this.zzs.zze()) != null && (zzkqVarZzg = zzkqVarZze3.zzg()) != null && this.zzM >= zzkqVarZzg.zzf() && zzkqVarZzg.zzg) {
                            if (z12) {
                                zzJ();
                            }
                            zzkq zzkqVarZza = this.zzs.zza();
                            if (zzkqVarZza == null) {
                                throw null;
                            }
                            if (this.zzz.zzb.zza.equals(zzkqVarZza.zzf.zza.zza)) {
                                zzur zzurVar3 = this.zzz.zzb;
                                if (zzurVar3.zzb == i6) {
                                    zzur zzurVar4 = zzkqVarZza.zzf.zza;
                                    if (zzurVar4.zzb != i6 || zzurVar3.zze == zzurVar4.zze) {
                                        z7 = false;
                                    } else {
                                        z7 = true;
                                    }
                                } else {
                                    z7 = false;
                                }
                            } else {
                                z7 = false;
                            }
                            zzkr zzkrVar = zzkqVarZza.zzf;
                            zzur zzurVar5 = zzkrVar.zza;
                            long j10 = zzkrVar.zzb;
                            this.zzz = zzz(zzurVar5, j10, zzkrVar.zzc, j10, !z7, 0);
                            zzO();
                            zzab();
                            if (this.zzz.zze == 3) {
                                zzW();
                            }
                            zzyk zzykVarZzi4 = this.zzs.zze().zzi();
                            int i13 = 0;
                            while (true) {
                                int length6 = this.zzb.length;
                                if (i13 < 2) {
                                    if (zzykVarZzi4.zzb(i13)) {
                                        this.zzb[i13].zzt();
                                    }
                                    i13++;
                                }
                            }
                            z12 = true;
                            i6 = -1;
                        }
                        long j11 = this.zzS.zzb;
                    }
                    int i14 = this.zzz.zze;
                    if (i14 != 1 && i14 != 4) {
                        zzkq zzkqVarZze4 = this.zzs.zze();
                        if (zzkqVarZze4 == null) {
                            zzR(j3);
                        } else {
                            long j12 = j3;
                            Trace.beginSection("doSomeWork");
                            zzab();
                            if (zzkqVarZze4.zzd) {
                                this.zzN = zzen.zzs(SystemClock.elapsedRealtime());
                                zzkqVarZze4.zza.zzj(this.zzz.zzs - this.zzo, false);
                                z3 = true;
                                z4 = true;
                                int i15 = 0;
                                while (true) {
                                    zzln[] zzlnVarArr5 = this.zzb;
                                    int length7 = zzlnVarArr5.length;
                                    if (i15 < 2) {
                                        zzln zzlnVar5 = zzlnVarArr5[i15];
                                        if (zzag(zzlnVar5)) {
                                            zzlnVar5.zzV(this.zzM, this.zzN);
                                            boolean z13 = z3 && zzlnVar5.zzW();
                                            boolean z14 = zzkqVarZze4.zzc[i15] != zzlnVar5.zzp();
                                            boolean z15 = z14 || (!z14 && zzlnVar5.zzQ()) || zzlnVar5.zzX() || zzlnVar5.zzW();
                                            zzK(i15, z15);
                                            boolean z16 = z4 && z15;
                                            if (!z15) {
                                                zzlnVar5.zzw();
                                            }
                                            z3 = z13;
                                            z4 = z16;
                                        } else {
                                            zzK(i15, false);
                                        }
                                        i15++;
                                        j12 = j12;
                                    } else {
                                        j5 = j12;
                                    }
                                }
                            } else {
                                j5 = j12;
                                zzkqVarZze4.zza.zzk();
                                z3 = true;
                                z4 = true;
                            }
                            long j13 = zzkqVarZze4.zzf.zze;
                            if (z3 && zzkqVarZze4.zzd && (j13 == j4 || j13 <= this.zzz.zzs)) {
                                if (this.zzD) {
                                    this.zzD = false;
                                    zzU(false, this.zzz.zzn, false, 5);
                                }
                                if (zzkqVarZze4.zzf.zzi) {
                                    zzV(4);
                                    zzY();
                                } else {
                                    zzlgVar = this.zzz;
                                    if (zzlgVar.zze != 2) {
                                        if (this.zzz.zze == 3) {
                                            if (this.zzK == 0) {
                                                if (!zzah()) {
                                                    zzad(zzaj(), false);
                                                    zzV(2);
                                                    if (this.zzE) {
                                                        for (zzkqVarZze = this.zzs.zze(); zzkqVarZze != null; zzkqVarZze = zzkqVarZze.zzg()) {
                                                            for (zzyd zzydVar : zzkqVarZze.zzi().zzc) {
                                                            }
                                                        }
                                                        this.zzU.zzc();
                                                    }
                                                    zzY();
                                                }
                                            } else if (!z4) {
                                                zzad(zzaj(), false);
                                                zzV(2);
                                                if (this.zzE) {
                                                    while (zzkqVarZze != null) {
                                                        while (i4 < r6) {
                                                        }
                                                    }
                                                    this.zzU.zzc();
                                                }
                                                zzY();
                                            }
                                        }
                                    } else if (this.zzK == 0) {
                                        if (z4) {
                                            if (zzlgVar.zzg) {
                                                zzkqVarZze2 = this.zzs.zze();
                                                if (zzak(this.zzz.zza, zzkqVarZze2.zzf.zza)) {
                                                    jZzb = this.zzU.zzb();
                                                } else {
                                                    jZzb = j4;
                                                }
                                                zzkqVarZzd = this.zzs.zzd();
                                                if (zzkqVarZzd.zzr()) {
                                                    z5 = false;
                                                } else {
                                                    z5 = false;
                                                }
                                                if (zzkqVarZzd.zzf.zza.zzb()) {
                                                    z6 = false;
                                                } else {
                                                    z6 = false;
                                                }
                                                if (!z5) {
                                                }
                                            }
                                            zzV(3);
                                            this.zzQ = null;
                                            if (zzaj()) {
                                                zzad(false, false);
                                                this.zzp.zzh();
                                                zzW();
                                            }
                                        }
                                        if (this.zzz.zze == 3) {
                                            if (this.zzK == 0) {
                                                if (!zzah()) {
                                                    zzad(zzaj(), false);
                                                    zzV(2);
                                                    if (this.zzE) {
                                                        while (zzkqVarZze != null) {
                                                            while (i4 < r6) {
                                                            }
                                                        }
                                                        this.zzU.zzc();
                                                    }
                                                    zzY();
                                                }
                                            } else if (!z4) {
                                                zzad(zzaj(), false);
                                                zzV(2);
                                                if (this.zzE) {
                                                    while (zzkqVarZze != null) {
                                                        while (i4 < r6) {
                                                        }
                                                    }
                                                    this.zzU.zzc();
                                                }
                                                zzY();
                                            }
                                        }
                                    } else if (zzah()) {
                                        zzV(3);
                                        this.zzQ = null;
                                        if (zzaj()) {
                                            zzad(false, false);
                                            this.zzp.zzh();
                                            zzW();
                                        }
                                    } else if (this.zzz.zze == 3) {
                                        if (this.zzK == 0) {
                                            if (!zzah()) {
                                                zzad(zzaj(), false);
                                                zzV(2);
                                                if (this.zzE) {
                                                    while (zzkqVarZze != null) {
                                                        while (i4 < r6) {
                                                        }
                                                    }
                                                    this.zzU.zzc();
                                                }
                                                zzY();
                                            }
                                        } else if (!z4) {
                                            zzad(zzaj(), false);
                                            zzV(2);
                                            if (this.zzE) {
                                                while (zzkqVarZze != null) {
                                                    while (i4 < r6) {
                                                    }
                                                }
                                                this.zzU.zzc();
                                            }
                                            zzY();
                                        }
                                    }
                                }
                            } else {
                                zzlgVar = this.zzz;
                                if (zzlgVar.zze != 2) {
                                    if (this.zzz.zze == 3) {
                                        if (this.zzK == 0) {
                                            if (!zzah()) {
                                                zzad(zzaj(), false);
                                                zzV(2);
                                                if (this.zzE) {
                                                    while (zzkqVarZze != null) {
                                                        while (i4 < r6) {
                                                        }
                                                    }
                                                    this.zzU.zzc();
                                                }
                                                zzY();
                                            }
                                        } else if (!z4) {
                                            zzad(zzaj(), false);
                                            zzV(2);
                                            if (this.zzE) {
                                                while (zzkqVarZze != null) {
                                                    while (i4 < r6) {
                                                    }
                                                }
                                                this.zzU.zzc();
                                            }
                                            zzY();
                                        }
                                    }
                                } else if (this.zzK == 0) {
                                    if (z4) {
                                        if (zzlgVar.zzg) {
                                            zzkqVarZze2 = this.zzs.zze();
                                            if (zzak(this.zzz.zza, zzkqVarZze2.zzf.zza)) {
                                                jZzb = this.zzU.zzb();
                                            } else {
                                                jZzb = j4;
                                            }
                                            zzkqVarZzd = this.zzs.zzd();
                                            if (zzkqVarZzd.zzr() || !zzkqVarZzd.zzf.zzi) {
                                                z5 = false;
                                            } else {
                                                z5 = true;
                                            }
                                            if (zzkqVarZzd.zzf.zza.zzb() || zzkqVarZzd.zzd) {
                                                z6 = false;
                                            } else {
                                                z6 = true;
                                            }
                                            if (!z5 || z6 || this.zzh.zzi(new zzkk(this.zzv, this.zzz.zza, zzkqVarZze2.zzf.zza, this.zzM - zzkqVarZze2.zze(), zzt(), this.zzp.zzc().zzb, this.zzz.zzl, this.zzE, jZzb))) {
                                            }
                                        }
                                        zzV(3);
                                        this.zzQ = null;
                                        if (zzaj()) {
                                            zzad(false, false);
                                            this.zzp.zzh();
                                            zzW();
                                        }
                                    }
                                    if (this.zzz.zze == 3) {
                                        if (this.zzK == 0) {
                                            if (!zzah()) {
                                                zzad(zzaj(), false);
                                                zzV(2);
                                                if (this.zzE) {
                                                    while (zzkqVarZze != null) {
                                                        while (i4 < r6) {
                                                        }
                                                    }
                                                    this.zzU.zzc();
                                                }
                                                zzY();
                                            }
                                        } else if (!z4) {
                                            zzad(zzaj(), false);
                                            zzV(2);
                                            if (this.zzE) {
                                                while (zzkqVarZze != null) {
                                                    while (i4 < r6) {
                                                    }
                                                }
                                                this.zzU.zzc();
                                            }
                                            zzY();
                                        }
                                    }
                                } else if (zzah()) {
                                    zzV(3);
                                    this.zzQ = null;
                                    if (zzaj()) {
                                        zzad(false, false);
                                        this.zzp.zzh();
                                        zzW();
                                    }
                                } else if (this.zzz.zze == 3) {
                                    if (this.zzK == 0) {
                                        if (!zzah()) {
                                            zzad(zzaj(), false);
                                            zzV(2);
                                            if (this.zzE) {
                                                while (zzkqVarZze != null) {
                                                    while (i4 < r6) {
                                                    }
                                                }
                                                this.zzU.zzc();
                                            }
                                            zzY();
                                        }
                                    } else if (!z4) {
                                        zzad(zzaj(), false);
                                        zzV(2);
                                        if (this.zzE) {
                                            while (zzkqVarZze != null) {
                                                while (i4 < r6) {
                                                }
                                            }
                                            this.zzU.zzc();
                                        }
                                        zzY();
                                    }
                                }
                            }
                            int i16 = 2;
                            if (this.zzz.zze == 2) {
                                int i17 = 0;
                                while (true) {
                                    zzln[] zzlnVarArr6 = this.zzb;
                                    int length8 = zzlnVarArr6.length;
                                    if (i17 < i16) {
                                        if (zzag(zzlnVarArr6[i17]) && this.zzb[i17].zzp() == zzkqVarZze4.zzc[i17]) {
                                            this.zzb[i17].zzw();
                                        }
                                        i17++;
                                        i16 = 2;
                                    } else {
                                        zzlg zzlgVar3 = this.zzz;
                                        if (zzlgVar3.zzg || zzlgVar3.zzr >= 500000 || !zzaf()) {
                                            this.zzR = j4;
                                        } else if (this.zzR == j4) {
                                            this.zzR = SystemClock.elapsedRealtime();
                                        } else if (SystemClock.elapsedRealtime() - this.zzR >= 4000) {
                                            throw new IllegalStateException("Playback stuck buffering and not loading");
                                        }
                                    }
                                }
                            } else {
                                this.zzR = j4;
                            }
                            boolean z17 = zzaj() && this.zzz.zze == 3;
                            zzlg zzlgVar4 = this.zzz;
                            boolean z18 = zzlgVar4.zzp;
                            int i18 = zzlgVar4.zze;
                            if (i18 != 4 && (z17 || i18 == 2 || (i18 == 3 && this.zzK != 0))) {
                                zzR(j5);
                            }
                            Trace.endSection();
                        }
                    }
                    break;
                case 3:
                    zzkf zzkfVar = (zzkf) message.obj;
                    this.zzA.zza(1);
                    Pair pairZzy = zzy(this.zzz.zza, zzkfVar, true, this.zzH, this.zzI, this.zzm, this.zzn);
                    if (pairZzy == null) {
                        Pair pairZzx = zzx(this.zzz.zza);
                        zzur zzurVar6 = (zzur) pairZzx.first;
                        long jLongValue2 = ((Long) pairZzx.second).longValue();
                        z8 = !this.zzz.zza.zzo();
                        zzurVarZzi = zzurVar6;
                        jLongValue = jLongValue2;
                        j6 = -9223372036854775807L;
                    } else {
                        Object obj = pairZzy.first;
                        jLongValue = ((Long) pairZzy.second).longValue();
                        j6 = zzkfVar.zzc == C16907C.TIME_UNSET ? -9223372036854775807L : jLongValue;
                        zzurVarZzi = this.zzs.zzi(this.zzz.zza, obj, jLongValue);
                        if (zzurVarZzi.zzb()) {
                            this.zzz.zza.zzn(zzurVarZzi.zza, this.zzn);
                            if (this.zzn.zze(zzurVarZzi.zzb) == zzurVarZzi.zzc) {
                                this.zzn.zzh();
                            }
                            jLongValue = 0;
                            z8 = true;
                        } else {
                            zzurVarZzi = zzurVarZzi;
                            z8 = zzkfVar.zzc == C16907C.TIME_UNSET;
                        }
                    }
                    try {
                        if (!this.zzz.zza.zzo()) {
                            if (pairZzy == null) {
                                if (this.zzz.zze != 1) {
                                    zzV(4);
                                }
                                zzN(false, true, false, true);
                            } else {
                                if (zzurVarZzi.equals(this.zzz.zzb)) {
                                    zzkq zzkqVarZze5 = this.zzs.zze();
                                    jZza = (zzkqVarZze5 == null || !zzkqVarZze5.zzd || jLongValue == 0) ? jLongValue : zzkqVarZze5.zza.zza(jLongValue, this.zzy);
                                    if (zzen.zzv(jZza) == zzen.zzv(this.zzz.zzs) && ((i5 = (zzlgVar2 = this.zzz).zze) == 2 || i5 == 3)) {
                                        long j14 = zzlgVar2.zzs;
                                        zzlgVarZzz = zzz(zzurVarZzi, j14, j6, j14, z8, 2);
                                    }
                                } else {
                                    jZza = jLongValue;
                                }
                                long jZzv = zzv(zzurVarZzi, jZza, this.zzz.zze == 4);
                                z8 |= jLongValue != jZzv;
                                try {
                                    zzlg zzlgVar5 = this.zzz;
                                    zzbv zzbvVar2 = zzlgVar5.zza;
                                    zzac(zzbvVar2, zzurVarZzi, zzbvVar2, zzlgVar5.zzb, j6, true);
                                    j8 = jZzv;
                                    zzlgVarZzz = zzz(zzurVarZzi, j8, j6, j8, z8, 2);
                                } catch (Throwable th2) {
                                    j7 = jZzv;
                                    th = th2;
                                    this.zzz = zzz(zzurVarZzi, j7, j6, j7, z8, 2);
                                    throw th;
                                }
                            }
                            this.zzz = zzlgVarZzz;
                        } else {
                            this.zzL = zzkfVar;
                        }
                        j8 = jLongValue;
                        zzlgVarZzz = zzz(zzurVarZzi, j8, j6, j8, z8, 2);
                        this.zzz = zzlgVarZzz;
                    } catch (Throwable th3) {
                        th = th3;
                        j7 = jLongValue;
                    }
                    break;
                case 4:
                    zzT((zzbj) message.obj);
                    zzG(this.zzp.zzc(), true);
                    break;
                case 5:
                    this.zzy = (zzls) message.obj;
                    break;
                case 6:
                    zzX(false, true);
                    break;
                case 7:
                    try {
                        zzN(true, false, true, false);
                        int i19 = 0;
                        while (true) {
                            int length9 = this.zzb.length;
                            if (i19 >= 2) {
                                this.zzh.zzd(this.zzv);
                                zzV(1);
                                HandlerThread handlerThread = this.zzk;
                                if (handlerThread != null) {
                                    handlerThread.quit();
                                }
                                synchronized (this) {
                                    this.zzB = true;
                                    notifyAll();
                                    break;
                                }
                                return true;
                            }
                            this.zzd[i19].zzq();
                            this.zzb[i19].zzG();
                            i19++;
                        }
                    } catch (Throwable th4) {
                        HandlerThread handlerThread2 = this.zzk;
                        if (handlerThread2 != null) {
                            handlerThread2.quit();
                        }
                        synchronized (this) {
                            this.zzB = true;
                            notifyAll();
                            throw th4;
                        }
                    }
                    break;
                case 8:
                    if (this.zzs.zzp((zzup) message.obj)) {
                        zzkq zzkqVarZzd2 = this.zzs.zzd();
                        zzkqVarZzd2.zzl(this.zzp.zzc().zzb, this.zzz.zza);
                        zzaa(zzkqVarZzd2.zzf.zza, zzkqVarZzd2.zzh(), zzkqVarZzd2.zzi());
                        if (zzkqVarZzd2 == this.zzs.zze()) {
                            zzP(zzkqVarZzd2.zzf.zzb);
                            zzB();
                            zzlg zzlgVar6 = this.zzz;
                            zzur zzurVar7 = zzlgVar6.zzb;
                            long j15 = zzkqVarZzd2.zzf.zzb;
                            this.zzz = zzz(zzurVar7, j15, zzlgVar6.zzc, j15, false, 5);
                        }
                        zzI();
                    }
                    break;
                case 9:
                    if (this.zzs.zzp((zzup) message.obj)) {
                        this.zzs.zzl(this.zzM);
                        zzI();
                    }
                    break;
                case 10:
                    zzL();
                    break;
                case 11:
                    int i20 = message.arg1;
                    this.zzH = i20;
                    if (!this.zzs.zzt(this.zzz.zza, i20)) {
                        zzS(true);
                    }
                    zzE(false);
                    break;
                case 12:
                    boolean z19 = message.arg1 != 0;
                    this.zzI = z19;
                    if (!this.zzs.zzu(this.zzz.zza, z19)) {
                        zzS(true);
                    }
                    zzE(false);
                    break;
                case 13:
                    boolean z20 = message.arg1 != 0;
                    AtomicBoolean atomicBoolean = (AtomicBoolean) message.obj;
                    if (this.zzJ != z20) {
                        this.zzJ = z20;
                        if (!z20) {
                            zzln[] zzlnVarArr7 = this.zzb;
                            int length10 = zzlnVarArr7.length;
                            for (int i21 = 0; i21 < 2; i21++) {
                                zzln zzlnVar6 = zzlnVarArr7[i21];
                                if (!zzag(zzlnVar6) && this.zzc.remove(zzlnVar6)) {
                                    zzlnVar6.zzI();
                                }
                            }
                        }
                    }
                    if (atomicBoolean != null) {
                        synchronized (this) {
                            atomicBoolean.set(true);
                            notifyAll();
                        }
                    }
                    break;
                case 14:
                    zzlj zzljVar = (zzlj) message.obj;
                    if (zzljVar.zzb() == this.zzl) {
                        zzam(zzljVar);
                        int i22 = this.zzz.zze;
                        if (i22 == 3 || i22 == 2) {
                            this.zzj.zzi(2);
                        }
                    } else {
                        this.zzj.zzc(15, zzljVar).zza();
                    }
                    break;
                case 15:
                    final zzlj zzljVar2 = (zzlj) message.obj;
                    Looper looperZzb = zzljVar2.zzb();
                    if (looperZzb.getThread().isAlive()) {
                        this.zzr.zzd(looperZzb, null).zzh(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzjy
                            @Override // java.lang.Runnable
                            public final void run() {
                                zzkh.zzr(zzljVar2);
                            }
                        });
                    } else {
                        zzdt.zzf("TAG", "Trying to send message on a dead thread.");
                        zzljVar2.zzh(false);
                    }
                    break;
                case 16:
                    zzG((zzbj) message.obj, false);
                    break;
                case 17:
                    zzkb zzkbVar = (zzkb) message.obj;
                    this.zzA.zza(1);
                    if (zzkbVar.zzb != -1) {
                        this.zzL = new zzkf(new zzll(zzkbVar.zza, zzkbVar.zzd), zzkbVar.zzb, zzkbVar.zzc);
                    }
                    zzF(this.zzt.zzn(zzkbVar.zza, zzkbVar.zzd), false);
                    break;
                case 18:
                    zzkb zzkbVar2 = (zzkb) message.obj;
                    int iZza = message.arg1;
                    this.zzA.zza(1);
                    zzlf zzlfVar = this.zzt;
                    if (iZza == -1) {
                        iZza = zzlfVar.zza();
                    }
                    zzF(zzlfVar.zzk(iZza, zzkbVar2.zza, zzkbVar2.zzd), false);
                    break;
                case 19:
                    zzkc zzkcVar = (zzkc) message.obj;
                    this.zzA.zza(1);
                    zzlf zzlfVar2 = this.zzt;
                    int i23 = zzkcVar.zza;
                    zzF(zzlfVar2.zzl(0, 0, 0, null), false);
                    break;
                case 20:
                    int i24 = message.arg1;
                    int i25 = message.arg2;
                    zzwj zzwjVar = (zzwj) message.obj;
                    this.zzA.zza(1);
                    zzF(this.zzt.zzm(i24, i25, zzwjVar), false);
                    break;
                case 21:
                    zzwj zzwjVar2 = (zzwj) message.obj;
                    this.zzA.zza(1);
                    zzF(this.zzt.zzo(zzwjVar2), false);
                    break;
                case 22:
                    zzF(this.zzt.zzb(), true);
                    break;
                case 23:
                    this.zzC = message.arg1 != 0;
                    zzO();
                    if (this.zzD && this.zzs.zzf() != this.zzs.zze()) {
                        zzS(true);
                        zzE(false);
                    }
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    zzM();
                    break;
                case 26:
                    zzM();
                    break;
                case 27:
                    int i26 = message.arg1;
                    int i27 = message.arg2;
                    List list = (List) message.obj;
                    this.zzA.zza(1);
                    zzF(this.zzt.zzc(i26, i27, list), false);
                    break;
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                    zziq zziqVar = (zziq) message.obj;
                    this.zzS = zziqVar;
                    this.zzs.zzn(this.zzz.zza, zziqVar);
                    break;
                case 29:
                    this.zzA.zza(1);
                    zzN(false, false, false, true);
                    this.zzh.zzc(this.zzv);
                    zzV(true != this.zzz.zza.zzo() ? 2 : 4);
                    this.zzt.zzg(this.zzi.zze());
                    this.zzj.zzi(2);
                    break;
            }
        } catch (zzbh e3) {
            zzD(e3, e3.zzb == 1 ? true != e3.zza ? 3003 : 3001 : 1000);
        } catch (zzge e4) {
            zzD(e4, e4.zza);
        } catch (zzig e5) {
            zzig zzigVarZza = e5;
            if (zzigVarZza.zzc == 1 && (zzkqVarZzf = this.zzs.zzf()) != null) {
                zzigVarZza = zzigVarZza.zza(zzkqVarZzf.zzf.zza);
            }
            if (zzigVarZza.zzi && (this.zzQ == null || (i3 = zzigVarZza.zza) == 5004 || i3 == 5003)) {
                zzdt.zzg("ExoPlayerImplInternal", "Recoverable renderer error", zzigVarZza);
                zzig zzigVar = this.zzQ;
                if (zzigVar != null) {
                    zzigVar.addSuppressed(zzigVarZza);
                    zzigVarZza = this.zzQ;
                } else {
                    this.zzQ = zzigVarZza;
                }
                zzdm zzdmVar = this.zzj;
                zzdmVar.zzk(zzdmVar.zzc(25, zzigVarZza));
            } else {
                zzig zzigVar2 = this.zzQ;
                if (zzigVar2 != null) {
                    zzigVar2.addSuppressed(zzigVarZza);
                    zzigVarZza = this.zzQ;
                }
                zzig zzigVar3 = zzigVarZza;
                zzdt.zzd("ExoPlayerImplInternal", "Playback error", zzigVar3);
                if (zzigVar3.zzc == 1) {
                    zzkt zzktVar = this.zzs;
                    if (zzktVar.zze() != zzktVar.zzf()) {
                        while (true) {
                            zzkt zzktVar2 = this.zzs;
                            if (zzktVar2.zze() == zzktVar2.zzf()) {
                                break;
                            }
                            this.zzs.zza();
                        }
                        zzkq zzkqVarZze6 = this.zzs.zze();
                        zzkqVarZze6.getClass();
                        zzJ();
                        zzkr zzkrVar2 = zzkqVarZze6.zzf;
                        zzur zzurVar8 = zzkrVar2.zza;
                        long j16 = zzkrVar2.zzb;
                        this.zzz = zzz(zzurVar8, j16, zzkrVar2.zzc, j16, true, 0);
                    }
                }
                z2 = true;
                zzX(true, false);
                this.zzz = this.zzz.zzd(zzigVar3);
            }
            zzJ();
            return z2;
        } catch (zzri e6) {
            zzD(e6, e6.zza);
        } catch (zztr e7) {
            zzD(e7, 1002);
        } catch (IOException e8) {
            zzD(e8, 2000);
        } catch (RuntimeException e9) {
            zzig zzigVarZzd = zzig.zzd(e9, ((e9 instanceof IllegalStateException) || (e9 instanceof IllegalArgumentException)) ? 1004 : 1000);
            zzdt.zzd("ExoPlayerImplInternal", "Playback error", zzigVarZzd);
            zzX(true, false);
            this.zzz = this.zzz.zzd(zzigVarZzd);
        }
        z2 = true;
        zzJ();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzie
    public final void zza(zzbj zzbjVar) {
        this.zzj.zzc(16, zzbjVar).zza();
    }

    public final Looper zzc() {
        return this.zzl;
    }

    final /* synthetic */ Boolean zze() {
        return Boolean.valueOf(this.zzB);
    }

    final /* synthetic */ void zzf(int i3, boolean z2) {
        this.zzw.zzI(i3, this.zzb[i3].zzb(), z2);
    }

    @Override // com.google.android.gms.internal.ads.zzwh
    public final /* bridge */ /* synthetic */ void zzg(zzwi zzwiVar) {
        this.zzj.zzc(9, (zzup) zzwiVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzle
    public final void zzh() {
        this.zzj.zzf(2);
        this.zzj.zzi(22);
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    public final void zzi(zzup zzupVar) {
        this.zzj.zzc(8, zzupVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzyi
    public final void zzj() {
        this.zzj.zzi(10);
    }

    public final void zzk() {
        this.zzj.zzb(29).zza();
    }

    public final void zzl(zzbv zzbvVar, int i3, long j3) {
        this.zzj.zzc(3, new zzkf(zzbvVar, i3, j3)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzlh
    public final synchronized void zzm(zzlj zzljVar) {
        if (!this.zzB && this.zzl.getThread().isAlive()) {
            this.zzj.zzc(14, zzljVar).zza();
            return;
        }
        zzdt.zzf("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        zzljVar.zzh(false);
    }

    public final void zzn(boolean z2, int i3, int i4) {
        this.zzj.zzd(1, z2 ? 1 : 0, i3 | (i4 << 4)).zza();
    }

    public final void zzo() {
        this.zzj.zzb(6).zza();
    }

    public final synchronized boolean zzp() {
        if (!this.zzB && this.zzl.getThread().isAlive()) {
            this.zzj.zzi(7);
            zzae(new zzjw(this), this.zzu);
            return this.zzB;
        }
        return true;
    }

    public final void zzq(List list, int i3, long j3, zzwj zzwjVar) {
        this.zzj.zzc(17, new zzkb(list, zzwjVar, i3, j3, null)).zza();
    }
}
