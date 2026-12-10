package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes14.dex */
public abstract class zzhw implements zzln, zzlq {
    private final int zzb;

    @Nullable
    private zzlr zzd;
    private int zze;
    private zzoj zzf;
    private zzdc zzg;
    private int zzh;

    @Nullable
    private zzwg zzi;

    @Nullable
    private zzad[] zzj;
    private long zzk;
    private long zzl;
    private boolean zzn;
    private boolean zzo;

    @Nullable
    @GuardedBy
    private zzlp zzq;
    private final Object zza = new Object();
    private final zzkj zzc = new zzkj();
    private long zzm = Long.MIN_VALUE;
    private zzbv zzp = zzbv.zza;

    public zzhw(int i3) {
        this.zzb = i3;
    }

    private final void zzZ(long j3, boolean z2) throws zzig {
        this.zzn = false;
        this.zzl = j3;
        this.zzm = j3;
        zzz(j3, z2);
    }

    protected void zzA() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzB() {
        zzlp zzlpVar;
        synchronized (this.zza) {
            zzlpVar = this.zzq;
        }
        if (zzlpVar != null) {
            zzlpVar.zza(this);
        }
    }

    protected void zzC() {
    }

    protected void zzD() throws zzig {
    }

    protected void zzE() {
    }

    protected void zzF(zzad[] zzadVarArr, long j3, long j4, zzur zzurVar) throws zzig {
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzG() {
        zzdb.zzf(this.zzh == 0);
        zzA();
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzH(zzad[] zzadVarArr, zzwg zzwgVar, long j3, long j4, zzur zzurVar) throws zzig {
        zzdb.zzf(!this.zzn);
        this.zzi = zzwgVar;
        if (this.zzm == Long.MIN_VALUE) {
            this.zzm = j3;
        }
        this.zzj = zzadVarArr;
        this.zzk = j4;
        zzF(zzadVarArr, j3, j4, zzurVar);
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzI() {
        zzdb.zzf(this.zzh == 0);
        zzkj zzkjVar = this.zzc;
        zzkjVar.zzb = null;
        zzkjVar.zza = null;
        zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzJ(long j3) throws zzig {
        zzZ(j3, false);
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzK() {
        this.zzn = true;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final void zzL(zzlp zzlpVar) {
        synchronized (this.zza) {
            this.zzq = zzlpVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public /* synthetic */ void zzM(float f3, float f4) {
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzN(zzbv zzbvVar) {
        if (Objects.equals(this.zzp, zzbvVar)) {
            return;
        }
        this.zzp = zzbvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzO() throws zzig {
        zzdb.zzf(this.zzh == 1);
        this.zzh = 2;
        zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzP() {
        zzdb.zzf(this.zzh == 2);
        this.zzh = 1;
        zzE();
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final boolean zzQ() {
        return this.zzm == Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final boolean zzR() {
        return this.zzn;
    }

    protected final boolean zzS() {
        if (zzQ()) {
            return this.zzn;
        }
        zzwg zzwgVar = this.zzi;
        zzwgVar.getClass();
        return zzwgVar.zze();
    }

    protected final zzad[] zzT() {
        zzad[] zzadVarArr = this.zzj;
        zzadVarArr.getClass();
        return zzadVarArr;
    }

    @Override // com.google.android.gms.internal.ads.zzln, com.google.android.gms.internal.ads.zzlq
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final int zzcV() {
        return this.zzh;
    }

    protected final int zzcW(zzkj zzkjVar, zzhm zzhmVar, int i3) {
        zzwg zzwgVar = this.zzi;
        zzwgVar.getClass();
        int iZza = zzwgVar.zza(zzkjVar, zzhmVar, i3);
        if (iZza == -4) {
            if (zzhmVar.zzf()) {
                this.zzm = Long.MIN_VALUE;
                return this.zzn ? -4 : -3;
            }
            long j3 = zzhmVar.zze + this.zzk;
            zzhmVar.zze = j3;
            this.zzm = Math.max(this.zzm, j3);
        } else if (iZza == -5) {
            zzad zzadVar = zzkjVar.zza;
            zzadVar.getClass();
            long j4 = zzadVar.zzt;
            if (j4 != Long.MAX_VALUE) {
                zzab zzabVarZzb = zzadVar.zzb();
                zzabVarZzb.zzad(j4 + this.zzk);
                zzkjVar.zza = zzabVarZzb.zzaf();
                return -5;
            }
        }
        return iZza;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final long zzcX() {
        return this.zzm;
    }

    protected final zzig zzcY(Throwable th, @Nullable zzad zzadVar, boolean z2, int i3) {
        int i4;
        if (zzadVar == null || this.zzo) {
            i4 = 4;
        } else {
            this.zzo = true;
            try {
                int iZzY = zzY(zzadVar) & 7;
                this.zzo = false;
                i4 = iZzY;
            } catch (zzig unused) {
                this.zzo = false;
                i4 = 4;
            } catch (Throwable th2) {
                this.zzo = false;
                throw th2;
            }
        }
        return zzig.zzb(th, zzU(), this.zze, zzadVar, i4, z2, i3);
    }

    protected final int zzd(long j3) {
        zzwg zzwgVar = this.zzi;
        zzwgVar.getClass();
        return zzwgVar.zzb(j3 - this.zzk);
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public int zze() throws zzig {
        return 0;
    }

    protected final long zzf() {
        return this.zzl;
    }

    protected final zzbv zzh() {
        return this.zzp;
    }

    protected final zzdc zzi() {
        zzdc zzdcVar = this.zzg;
        zzdcVar.getClass();
        return zzdcVar;
    }

    protected final zzkj zzk() {
        zzkj zzkjVar = this.zzc;
        zzkjVar.zzb = null;
        zzkjVar.zza = null;
        return zzkjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    @Nullable
    public zzkp zzl() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final zzlq zzm() {
        return this;
    }

    protected final zzlr zzn() {
        zzlr zzlrVar = this.zzd;
        zzlrVar.getClass();
        return zzlrVar;
    }

    protected final zzoj zzo() {
        zzoj zzojVar = this.zzf;
        zzojVar.getClass();
        return zzojVar;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    @Nullable
    public final zzwg zzp() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final void zzq() {
        synchronized (this.zza) {
            this.zzq = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzr() {
        zzdb.zzf(this.zzh == 1);
        zzkj zzkjVar = this.zzc;
        zzkjVar.zzb = null;
        zzkjVar.zza = null;
        this.zzh = 0;
        this.zzi = null;
        this.zzj = null;
        this.zzn = false;
        zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzs(zzlr zzlrVar, zzad[] zzadVarArr, zzwg zzwgVar, long j3, boolean z2, boolean z3, long j4, long j5, zzur zzurVar) throws zzig {
        zzdb.zzf(this.zzh == 0);
        this.zzd = zzlrVar;
        this.zzh = 1;
        zzy(z2, z3);
        zzH(zzadVarArr, zzwgVar, j4, j5, zzurVar);
        zzZ(j4, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public /* synthetic */ void zzt() {
    }

    @Override // com.google.android.gms.internal.ads.zzli
    public void zzu(int i3, @Nullable Object obj) throws zzig {
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzv(int i3, zzoj zzojVar, zzdc zzdcVar) {
        this.zze = i3;
        this.zzf = zzojVar;
        this.zzg = zzdcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public final void zzw() throws IOException {
        zzwg zzwgVar = this.zzi;
        zzwgVar.getClass();
        zzwgVar.zzd();
    }

    protected void zzx() {
        throw null;
    }

    protected void zzy(boolean z2, boolean z3) throws zzig {
    }

    protected void zzz(long j3, boolean z2) throws zzig {
        throw null;
    }
}
