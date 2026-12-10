package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
final class zzvs implements zzup, zzacu, zzyy, zzzc, zzwd {
    private static final Map zzb;
    private static final zzad zzc;
    private zzadq zzA;
    private long zzB;
    private boolean zzC;
    private boolean zzE;
    private boolean zzF;
    private int zzG;
    private boolean zzH;
    private long zzI;
    private boolean zzK;
    private int zzL;
    private boolean zzM;
    private boolean zzN;
    private final zzys zzO;
    private final Uri zzd;
    private final zzgd zze;
    private final zzrp zzf;
    private final zzva zzg;
    private final zzrk zzh;
    private final zzvo zzi;
    private final long zzj;
    private final long zzk;
    private final zzvh zzm;

    @Nullable
    private zzuo zzr;

    @Nullable
    private zzafv zzs;
    private boolean zzv;
    private boolean zzw;
    private boolean zzx;
    private boolean zzy;
    private zzvr zzz;
    private final zzzg zzl = new zzzg("ProgressiveMediaPeriod");
    private final zzdf zzn = new zzdf(zzdc.zza);
    private final Runnable zzo = new Runnable() { // from class: com.google.android.gms.internal.ads.zzvj
        @Override // java.lang.Runnable
        public final void run() {
            this.zza.zzU();
        }
    };
    private final Runnable zzp = new Runnable() { // from class: com.google.android.gms.internal.ads.zzvk
        @Override // java.lang.Runnable
        public final void run() {
            this.zza.zzE();
        }
    };
    private final Handler zzq = zzen.zzy(null);
    private zzvq[] zzu = new zzvq[0];
    private zzwf[] zzt = new zzwf[0];
    private long zzJ = C16907C.TIME_UNSET;
    private int zzD = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        zzb = Collections.unmodifiableMap(map);
        zzab zzabVar = new zzab();
        zzabVar.zzL("icy");
        zzabVar.zzZ("application/x-icy");
        zzc = zzabVar.zzaf();
    }

    public zzvs(Uri uri, zzgd zzgdVar, zzvh zzvhVar, zzrp zzrpVar, zzrk zzrkVar, zzyw zzywVar, zzva zzvaVar, zzvo zzvoVar, zzys zzysVar, @Nullable String str, int i3, long j3) {
        this.zzd = uri;
        this.zze = zzgdVar;
        this.zzf = zzrpVar;
        this.zzh = zzrkVar;
        this.zzg = zzvaVar;
        this.zzi = zzvoVar;
        this.zzO = zzysVar;
        this.zzj = i3;
        this.zzm = zzvhVar;
        this.zzk = j3;
    }

    static /* bridge */ /* synthetic */ void zzC(final zzvs zzvsVar) {
        zzvsVar.zzq.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzvi
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzF();
            }
        });
    }

    private final int zzQ() {
        int iZzd = 0;
        for (zzwf zzwfVar : this.zzt) {
            iZzd += zzwfVar.zzd();
        }
        return iZzd;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    private final long zzR(boolean z2) {
        int i3 = 0;
        long jMax = Long.MIN_VALUE;
        while (true) {
            zzwf[] zzwfVarArr = this.zzt;
            if (i3 >= zzwfVarArr.length) {
                return jMax;
            }
            if (z2) {
                jMax = Math.max(jMax, zzwfVarArr[i3].zzh());
            } else {
                zzvr zzvrVar = this.zzz;
                zzvrVar.getClass();
                if (zzvrVar.zzc[i3]) {
                    jMax = Math.max(jMax, zzwfVarArr[i3].zzh());
                }
            }
            i3++;
        }
    }

    private final zzadx zzS(zzvq zzvqVar) {
        int length = this.zzt.length;
        for (int i3 = 0; i3 < length; i3++) {
            if (zzvqVar.equals(this.zzu[i3])) {
                return this.zzt[i3];
            }
        }
        if (this.zzv) {
            zzdt.zzf("ProgressiveMediaPeriod", "Extractor added new track (id=" + zzvqVar.zza + ") after finishing tracks.");
            return new zzacm();
        }
        zzwf zzwfVar = new zzwf(this.zzO, this.zzf, this.zzh);
        zzwfVar.zzu(this);
        int i4 = length + 1;
        zzvq[] zzvqVarArr = (zzvq[]) Arrays.copyOf(this.zzu, i4);
        zzvqVarArr[length] = zzvqVar;
        int i5 = zzen.zza;
        this.zzu = zzvqVarArr;
        zzwf[] zzwfVarArr = (zzwf[]) Arrays.copyOf(this.zzt, i4);
        zzwfVarArr[length] = zzwfVar;
        this.zzt = zzwfVarArr;
        return zzwfVar;
    }

    @EnsuresNonNull
    private final void zzT() {
        zzdb.zzf(this.zzw);
        this.zzz.getClass();
        this.zzA.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzU() {
        int i3;
        if (this.zzN || this.zzw || !this.zzv || this.zzA == null) {
            return;
        }
        for (zzwf zzwfVar : this.zzt) {
            if (zzwfVar.zzi() == null) {
                return;
            }
        }
        this.zzn.zzc();
        int length = this.zzt.length;
        zzbw[] zzbwVarArr = new zzbw[length];
        boolean[] zArr = new boolean[length];
        for (int i4 = 0; i4 < length; i4++) {
            zzad zzadVarZzi = this.zzt[i4].zzi();
            zzadVarZzi.getClass();
            String str = zzadVarZzi.zzo;
            boolean zZzg = zzbg.zzg(str);
            boolean z2 = zZzg || zzbg.zzi(str);
            zArr[i4] = z2;
            this.zzx = z2 | this.zzx;
            this.zzy = this.zzk != C16907C.TIME_UNSET && length == 1 && zzbg.zzh(str);
            zzafv zzafvVar = this.zzs;
            if (zzafvVar != null) {
                if (zZzg || this.zzu[i4].zzb) {
                    zzbd zzbdVar = zzadVarZzi.zzl;
                    zzbd zzbdVar2 = zzbdVar == null ? new zzbd(C16907C.TIME_UNSET, zzafvVar) : zzbdVar.zzc(zzafvVar);
                    zzab zzabVarZzb = zzadVarZzi.zzb();
                    zzabVarZzb.zzS(zzbdVar2);
                    zzadVarZzi = zzabVarZzb.zzaf();
                }
                if (zZzg && zzadVarZzi.zzh == -1 && zzadVarZzi.zzi == -1 && (i3 = zzafvVar.zza) != -1) {
                    zzab zzabVarZzb2 = zzadVarZzi.zzb();
                    zzabVarZzb2.zzy(i3);
                    zzadVarZzi = zzabVarZzb2.zzaf();
                }
            }
            zzbwVarArr[i4] = new zzbw(Integer.toString(i4), zzadVarZzi.zzc(this.zzf.zza(zzadVarZzi)));
        }
        this.zzz = new zzvr(new zzwr(zzbwVarArr), zArr);
        if (this.zzy && this.zzB == C16907C.TIME_UNSET) {
            this.zzB = this.zzk;
            this.zzA = new zzvm(this, this.zzA);
        }
        this.zzi.zza(this.zzB, this.zzA.zzh(), this.zzC);
        this.zzw = true;
        zzuo zzuoVar = this.zzr;
        zzuoVar.getClass();
        zzuoVar.zzi(this);
    }

    private final void zzV(int i3) {
        zzT();
        zzvr zzvrVar = this.zzz;
        boolean[] zArr = zzvrVar.zzd;
        if (zArr[i3]) {
            return;
        }
        zzad zzadVarZzb = zzvrVar.zza.zzb(i3).zzb(0);
        this.zzg.zzc(new zzun(1, zzbg.zzb(zzadVarZzb.zzo), zzadVarZzb, 0, null, zzen.zzv(this.zzI), C16907C.TIME_UNSET));
        zArr[i3] = true;
    }

    private final void zzW(int i3) {
        zzT();
        boolean[] zArr = this.zzz.zzb;
        if (this.zzK && zArr[i3] && !this.zzt[i3].zzx(false)) {
            this.zzJ = 0L;
            this.zzK = false;
            this.zzF = true;
            this.zzI = 0L;
            this.zzL = 0;
            for (zzwf zzwfVar : this.zzt) {
                zzwfVar.zzp(false);
            }
            zzuo zzuoVar = this.zzr;
            zzuoVar.getClass();
            zzuoVar.zzg(this);
        }
    }

    private final void zzX() {
        zzvn zzvnVar = new zzvn(this, this.zzd, this.zze, this.zzm, this, this.zzn);
        if (this.zzw) {
            zzdb.zzf(zzY());
            long j3 = this.zzB;
            if (j3 != C16907C.TIME_UNSET && this.zzJ > j3) {
                this.zzM = true;
                this.zzJ = C16907C.TIME_UNSET;
                return;
            }
            zzadq zzadqVar = this.zzA;
            zzadqVar.getClass();
            zzvn.zzf(zzvnVar, zzadqVar.zzg(this.zzJ).zza.zzc, this.zzJ);
            for (zzwf zzwfVar : this.zzt) {
                zzwfVar.zzt(this.zzJ);
            }
            this.zzJ = C16907C.TIME_UNSET;
        }
        this.zzL = zzQ();
        long jZza = this.zzl.zza(zzvnVar, this, zzyw.zza(this.zzD));
        this.zzg.zzg(new zzui(zzvnVar.zzb, zzvnVar.zzl, jZza), new zzun(1, -1, null, 0, null, zzen.zzv(zzvnVar.zzk), zzen.zzv(this.zzB)));
    }

    private final boolean zzY() {
        return this.zzJ != C16907C.TIME_UNSET;
    }

    private final boolean zzZ() {
        return this.zzF || zzY();
    }

    static /* bridge */ /* synthetic */ long zzr(zzvs zzvsVar, boolean z2) {
        return zzvsVar.zzR(true);
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final void zzD() {
        this.zzv = true;
        this.zzq.post(this.zzo);
    }

    final /* synthetic */ void zzE() {
        if (this.zzN) {
            return;
        }
        zzuo zzuoVar = this.zzr;
        zzuoVar.getClass();
        zzuoVar.zzg(this);
    }

    final /* synthetic */ void zzF() {
        this.zzH = true;
    }

    final /* synthetic */ void zzG(zzadq zzadqVar) {
        this.zzA = this.zzs == null ? zzadqVar : new zzadp(C16907C.TIME_UNSET, 0L);
        this.zzB = zzadqVar.zza();
        boolean z2 = false;
        if (!this.zzH && zzadqVar.zza() == C16907C.TIME_UNSET) {
            z2 = true;
        }
        this.zzC = z2;
        this.zzD = true == z2 ? 7 : 1;
        if (this.zzw) {
            this.zzi.zza(this.zzB, zzadqVar.zzh(), this.zzC);
        } else {
            zzU();
        }
    }

    final void zzH() throws IOException {
        this.zzl.zzi(zzyw.zza(this.zzD));
    }

    final void zzI(int i3) throws IOException {
        this.zzt[i3].zzm();
        zzH();
    }

    @Override // com.google.android.gms.internal.ads.zzyy
    public final /* bridge */ /* synthetic */ void zzJ(zzzb zzzbVar, long j3, long j4, boolean z2) {
        zzvn zzvnVar = (zzvn) zzzbVar;
        zzhc zzhcVar = zzvnVar.zzd;
        zzui zzuiVar = new zzui(zzvnVar.zzb, zzvnVar.zzl, zzhcVar.zzh(), zzhcVar.zzi(), j3, j4, zzhcVar.zzg());
        long unused = zzvnVar.zzb;
        this.zzg.zzd(zzuiVar, new zzun(1, -1, null, 0, null, zzen.zzv(zzvnVar.zzk), zzen.zzv(this.zzB)));
        if (z2) {
            return;
        }
        for (zzwf zzwfVar : this.zzt) {
            zzwfVar.zzp(false);
        }
        if (this.zzG > 0) {
            zzuo zzuoVar = this.zzr;
            zzuoVar.getClass();
            zzuoVar.zzg(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzyy
    public final /* bridge */ /* synthetic */ void zzK(zzzb zzzbVar, long j3, long j4) {
        zzadq zzadqVar;
        zzvn zzvnVar = (zzvn) zzzbVar;
        if (this.zzB == C16907C.TIME_UNSET && (zzadqVar = this.zzA) != null) {
            boolean zZzh = zzadqVar.zzh();
            long jZzR = zzR(true);
            long j5 = jZzR == Long.MIN_VALUE ? 0L : jZzR + 10000;
            this.zzB = j5;
            this.zzi.zza(j5, zZzh, this.zzC);
        }
        zzhc zzhcVar = zzvnVar.zzd;
        zzui zzuiVar = new zzui(zzvnVar.zzb, zzvnVar.zzl, zzhcVar.zzh(), zzhcVar.zzi(), j3, j4, zzhcVar.zzg());
        long unused = zzvnVar.zzb;
        this.zzg.zze(zzuiVar, new zzun(1, -1, null, 0, null, zzen.zzv(zzvnVar.zzk), zzen.zzv(this.zzB)));
        this.zzM = true;
        zzuo zzuoVar = this.zzr;
        zzuoVar.getClass();
        zzuoVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzzc
    public final void zzL() {
        for (zzwf zzwfVar : this.zzt) {
            zzwfVar.zzo();
        }
        this.zzm.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzwd
    public final void zzM(zzad zzadVar) {
        this.zzq.post(this.zzo);
    }

    public final void zzN() {
        if (this.zzw) {
            for (zzwf zzwfVar : this.zzt) {
                zzwfVar.zzn();
            }
        }
        this.zzl.zzj(this);
        this.zzq.removeCallbacksAndMessages(null);
        this.zzr = null;
        this.zzN = true;
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final void zzO(final zzadq zzadqVar) {
        this.zzq.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzvl
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzG(zzadqVar);
            }
        });
    }

    final boolean zzP(int i3) {
        return !zzZ() && this.zzt[i3].zzx(this.zzM);
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zza(long j3, zzls zzlsVar) {
        zzT();
        if (!this.zzA.zzh()) {
            return 0L;
        }
        zzado zzadoVarZzg = this.zzA.zzg(j3);
        zzadr zzadrVar = zzadoVarZzg.zza;
        zzadr zzadrVar2 = zzadoVarZzg.zzb;
        long j4 = zzlsVar.zzc;
        if (j4 == 0) {
            if (zzlsVar.zzd == 0) {
                return j3;
            }
            j4 = 0;
        }
        long j5 = zzadrVar.zzb;
        int i3 = zzen.zza;
        long j6 = j3 - j4;
        long j7 = zzlsVar.zzd;
        long j8 = j3 + j7;
        long j9 = j3 ^ j8;
        long j10 = j7 ^ j8;
        if (((j3 ^ j4) & (j3 ^ j6)) < 0) {
            j6 = Long.MIN_VALUE;
        }
        if ((j9 & j10) < 0) {
            j8 = Long.MAX_VALUE;
        }
        boolean z2 = j6 <= j5 && j5 <= j8;
        long j11 = zzadrVar2.zzb;
        boolean z3 = j6 <= j11 && j11 <= j8;
        if (z2 && z3) {
            if (Math.abs(j5 - j3) > Math.abs(j11 - j3)) {
                return j11;
            }
        } else if (!z2) {
            return z3 ? j11 : j6;
        }
        return j5;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzb() {
        long jZzR;
        zzT();
        if (this.zzM || this.zzG == 0) {
            return Long.MIN_VALUE;
        }
        if (zzY()) {
            return this.zzJ;
        }
        if (this.zzx) {
            int length = this.zzt.length;
            jZzR = Long.MAX_VALUE;
            for (int i3 = 0; i3 < length; i3++) {
                zzvr zzvrVar = this.zzz;
                if (zzvrVar.zzb[i3] && zzvrVar.zzc[i3] && !this.zzt[i3].zzw()) {
                    jZzR = Math.min(jZzR, this.zzt[i3].zzh());
                }
            }
        } else {
            jZzR = Long.MAX_VALUE;
        }
        if (jZzR == Long.MAX_VALUE) {
            jZzR = zzR(false);
        }
        return jZzR == Long.MIN_VALUE ? this.zzI : jZzR;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzd() {
        if (!this.zzF) {
            return C16907C.TIME_UNSET;
        }
        if (!this.zzM && zzQ() <= this.zzL) {
            return C16907C.TIME_UNSET;
        }
        this.zzF = false;
        return this.zzI;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[LOOP:1: B:31:0x006b->B:32:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[LOOP:2: B:35:0x0082->B:36:0x0084, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x0068, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x007b, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.zzup
    public final long zze(long j3) {
        zzzg zzzgVar;
        int i3;
        zzT();
        boolean[] zArr = this.zzz.zzb;
        if (true != this.zzA.zzh()) {
            j3 = 0;
        }
        this.zzF = false;
        this.zzI = j3;
        if (zzY()) {
            this.zzJ = j3;
            return j3;
        }
        if (this.zzD == 7 || (!this.zzM && !this.zzl.zzl())) {
            this.zzK = false;
            this.zzJ = j3;
            this.zzM = false;
            zzzgVar = this.zzl;
            if (zzzgVar.zzl()) {
                zzzgVar.zzh();
                while (i3 < r2) {
                    zzwfVar.zzp(false);
                }
                break;
            }
            while (i < r2) {
                zzwfVar.zzk();
            }
            this.zzl.zzg();
            break;
        }
        int length = this.zzt.length;
        for (int i4 = 0; i4 < length; i4++) {
            zzwf zzwfVar = this.zzt[i4];
            if (!(this.zzy ? zzwfVar.zzy(zzwfVar.zza()) : zzwfVar.zzz(j3, false)) && (zArr[i4] || !this.zzx)) {
                this.zzK = false;
                this.zzJ = j3;
                this.zzM = false;
                zzzgVar = this.zzl;
                if (zzzgVar.zzl()) {
                    zzzgVar.zzh();
                    for (zzwf zzwfVar2 : this.zzt) {
                        zzwfVar2.zzp(false);
                    }
                    break;
                    break;
                }
                for (zzwf zzwfVar3 : this.zzt) {
                    zzwfVar3.zzk();
                }
                this.zzl.zzg();
                break;
            }
        }
        return j3;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final long zzf(zzyd[] zzydVarArr, boolean[] zArr, zzwg[] zzwgVarArr, boolean[] zArr2, long j3) {
        zzyd zzydVar;
        zzT();
        zzvr zzvrVar = this.zzz;
        zzwr zzwrVar = zzvrVar.zza;
        boolean[] zArr3 = zzvrVar.zzc;
        int i3 = this.zzG;
        int i4 = 0;
        for (int i5 = 0; i5 < zzydVarArr.length; i5++) {
            zzwg zzwgVar = zzwgVarArr[i5];
            if (zzwgVar != null && (zzydVarArr[i5] == null || !zArr[i5])) {
                int i6 = ((zzvp) zzwgVar).zzb;
                zzdb.zzf(zArr3[i6]);
                this.zzG--;
                zArr3[i6] = false;
                zzwgVarArr[i5] = null;
            }
        }
        boolean z2 = !this.zzE ? j3 == 0 || this.zzy : i3 != 0;
        for (int i7 = 0; i7 < zzydVarArr.length; i7++) {
            if (zzwgVarArr[i7] == null && (zzydVar = zzydVarArr[i7]) != null) {
                zzdb.zzf(zzydVar.zzc() == 1);
                zzdb.zzf(zzydVar.zza(0) == 0);
                int iZza = zzwrVar.zza(zzydVar.zze());
                zzdb.zzf(!zArr3[iZza]);
                this.zzG++;
                zArr3[iZza] = true;
                zzwgVarArr[i7] = new zzvp(this, iZza);
                zArr2[i7] = true;
                if (!z2) {
                    zzwf zzwfVar = this.zzt[iZza];
                    z2 = (zzwfVar.zzb() == 0 || zzwfVar.zzz(j3, true)) ? false : true;
                }
            }
        }
        if (this.zzG == 0) {
            this.zzK = false;
            this.zzF = false;
            if (this.zzl.zzl()) {
                zzwf[] zzwfVarArr = this.zzt;
                int length = zzwfVarArr.length;
                while (i4 < length) {
                    zzwfVarArr[i4].zzk();
                    i4++;
                }
                this.zzl.zzg();
            } else {
                this.zzM = false;
                for (zzwf zzwfVar2 : this.zzt) {
                    zzwfVar2.zzp(false);
                }
            }
        } else if (z2) {
            j3 = zze(j3);
            while (i4 < zzwgVarArr.length) {
                if (zzwgVarArr[i4] != null) {
                    zArr2[i4] = true;
                }
                i4++;
            }
        }
        this.zzE = true;
        return j3;
    }

    final int zzg(int i3, zzkj zzkjVar, zzhm zzhmVar, int i4) {
        if (zzZ()) {
            return -3;
        }
        zzV(i3);
        int iZze = this.zzt[i3].zze(zzkjVar, zzhmVar, i4, this.zzM);
        if (iZze == -3) {
            zzW(i3);
        }
        return iZze;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final zzwr zzh() {
        zzT();
        return this.zzz.zza;
    }

    final int zzi(int i3, long j3) {
        if (zzZ()) {
            return 0;
        }
        zzV(i3);
        zzwf zzwfVar = this.zzt[i3];
        int iZzc = zzwfVar.zzc(j3, this.zzM);
        zzwfVar.zzv(iZzc);
        if (iZzc != 0) {
            return iZzc;
        }
        zzW(i3);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzj(long j3, boolean z2) {
        if (this.zzy) {
            return;
        }
        zzT();
        if (zzY()) {
            return;
        }
        boolean[] zArr = this.zzz.zzc;
        int length = this.zzt.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.zzt[i3].zzj(j3, false, zArr[i3]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzk() throws IOException {
        zzH();
        if (this.zzM && !this.zzw) {
            throw zzbh.zza("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzup
    public final void zzl(zzuo zzuoVar, long j3) {
        this.zzr = zzuoVar;
        this.zzn.zze();
        zzX();
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final void zzm(long j3) {
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzo(zzko zzkoVar) {
        if (this.zzM) {
            return false;
        }
        zzzg zzzgVar = this.zzl;
        if (zzzgVar.zzk() || this.zzK) {
            return false;
        }
        if (this.zzw && this.zzG == 0) {
            return false;
        }
        boolean zZze = this.zzn.zze();
        if (zzzgVar.zzl()) {
            return zZze;
        }
        zzX();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzup, com.google.android.gms.internal.ads.zzwi
    public final boolean zzp() {
        return this.zzl.zzl() && this.zzn.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzyy
    public final /* bridge */ /* synthetic */ zzyz zzu(zzzb zzzbVar, long j3, long j4, IOException iOException, int i3) {
        long jMin;
        zzyz zzyzVarZzb;
        zzadq zzadqVar;
        zzvn zzvnVar = (zzvn) zzzbVar;
        zzhc zzhcVar = zzvnVar.zzd;
        zzui zzuiVar = new zzui(zzvnVar.zzb, zzvnVar.zzl, zzhcVar.zzh(), zzhcVar.zzi(), j3, j4, zzhcVar.zzg());
        long unused = zzvnVar.zzk;
        int i4 = zzen.zza;
        if ((iOException instanceof zzbh) || (iOException instanceof FileNotFoundException) || (iOException instanceof zzgt) || (iOException instanceof zzze)) {
            jMin = -9223372036854775807L;
            break;
        }
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i3 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof zzge) && ((zzge) cause).zza == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == C16907C.TIME_UNSET) {
            zzyzVarZzb = zzzg.zzb;
        } else {
            int iZzQ = zzQ();
            boolean z2 = iZzQ > this.zzL;
            if (this.zzH || !((zzadqVar = this.zzA) == null || zzadqVar.zza() == C16907C.TIME_UNSET)) {
                this.zzL = iZzQ;
            } else {
                boolean z3 = this.zzw;
                if (!z3 || zzZ()) {
                    this.zzF = z3;
                    this.zzI = 0L;
                    this.zzL = 0;
                    for (zzwf zzwfVar : this.zzt) {
                        zzwfVar.zzp(false);
                    }
                    zzvn.zzf(zzvnVar, 0L, 0L);
                } else {
                    this.zzK = true;
                    zzyzVarZzb = zzzg.zza;
                }
            }
            zzyzVarZzb = zzzg.zzb(z2, jMin);
        }
        boolean zZzc = zzyzVarZzb.zzc();
        this.zzg.zzf(zzuiVar, new zzun(1, -1, null, 0, null, zzen.zzv(zzvnVar.zzk), zzen.zzv(this.zzB)), iOException, true ^ zZzc);
        if (!zZzc) {
            long unused2 = zzvnVar.zzb;
        }
        return zzyzVarZzb;
    }

    final zzadx zzv() {
        return zzS(new zzvq(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final zzadx zzw(int i3, int i4) {
        return zzS(new zzvq(i3, false));
    }
}
