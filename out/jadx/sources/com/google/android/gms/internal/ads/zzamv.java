package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes13.dex */
public final class zzamv implements zzamm {
    private final zzanq zza;
    private String zzb;
    private zzadx zzc;
    private zzamu zzd;
    private boolean zze;
    private long zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzane zzg = new zzane(32, 128);
    private final zzane zzh = new zzane(33, 128);
    private final zzane zzi = new zzane(34, 128);
    private final zzane zzj = new zzane(39, 128);
    private final zzane zzk = new zzane(40, 128);
    private long zzm = C16907C.TIME_UNSET;
    private final zzed zzn = new zzed();

    public zzamv(zzanq zzanqVar) {
        this.zza = zzanqVar;
    }

    @RequiresNonNull
    private final void zzf(byte[] bArr, int i3, int i4) {
        this.zzd.zzc(bArr, i3, i4);
        if (!this.zze) {
            this.zzg.zza(bArr, i3, i4);
            this.zzh.zza(bArr, i3, i4);
            this.zzi.zza(bArr, i3, i4);
        }
        this.zzj.zza(bArr, i3, i4);
        this.zzk.zza(bArr, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0154  */
    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zza(zzed zzedVar) {
        zzdb.zzb(this.zzc);
        int i3 = zzen.zza;
        while (zzedVar.zzb() > 0) {
            int iZzd = zzedVar.zzd();
            int iZze = zzedVar.zze();
            byte[] bArrZzN = zzedVar.zzN();
            this.zzl += (long) zzedVar.zzb();
            this.zzc.zzq(zzedVar, zzedVar.zzb());
            while (iZzd < iZze) {
                int iZza = zzfp.zza(bArrZzN, iZzd, iZze, this.zzf);
                if (iZza == iZze) {
                    zzf(bArrZzN, iZzd, iZze);
                    return;
                }
                int i4 = iZza + 3;
                int i5 = bArrZzN[i4] & 126;
                int i6 = iZza - iZzd;
                if (i6 > 0) {
                    zzf(bArrZzN, iZzd, iZza);
                }
                int i7 = iZze - iZza;
                long j3 = this.zzl - ((long) i7);
                int i8 = i6 < 0 ? -i6 : 0;
                long j4 = this.zzm;
                this.zzd.zzb(j3, i7, this.zze);
                if (!this.zze) {
                    this.zzg.zzd(i8);
                    this.zzh.zzd(i8);
                    this.zzi.zzd(i8);
                    zzane zzaneVar = this.zzg;
                    if (zzaneVar.zze()) {
                        zzane zzaneVar2 = this.zzh;
                        if (zzaneVar2.zze()) {
                            zzane zzaneVar3 = this.zzi;
                            if (zzaneVar3.zze()) {
                                String str = this.zzb;
                                int i9 = zzaneVar.zzb;
                                byte[] bArr = new byte[zzaneVar2.zzb + i9 + zzaneVar3.zzb];
                                System.arraycopy(zzaneVar.zza, 0, bArr, 0, i9);
                                System.arraycopy(zzaneVar2.zza, 0, bArr, zzaneVar.zzb, zzaneVar2.zzb);
                                System.arraycopy(zzaneVar3.zza, 0, bArr, zzaneVar.zzb + zzaneVar2.zzb, zzaneVar3.zzb);
                                String strZzd = null;
                                zzfj zzfjVarZzc = zzfp.zzc(zzaneVar2.zza, 3, zzaneVar2.zzb, null);
                                zzfe zzfeVar = zzfjVarZzc.zza;
                                if (zzfeVar != null) {
                                    int i10 = zzfeVar.zzf;
                                    int[] iArr = zzfeVar.zze;
                                    strZzd = zzdd.zzd(zzfeVar.zza, zzfeVar.zzb, zzfeVar.zzc, zzfeVar.zzd, iArr, i10);
                                }
                                zzab zzabVar = new zzab();
                                zzabVar.zzL(str);
                                zzabVar.zzZ("video/hevc");
                                zzabVar.zzA(strZzd);
                                zzabVar.zzae(zzfjVarZzc.zzd);
                                zzabVar.zzJ(zzfjVarZzc.zze);
                                zzk zzkVar = new zzk();
                                zzkVar.zzc(zzfjVarZzc.zzh);
                                zzkVar.zzb(zzfjVarZzc.zzi);
                                zzkVar.zzd(zzfjVarZzc.zzj);
                                zzkVar.zzf(zzfjVarZzc.zzb + 8);
                                zzkVar.zza(zzfjVarZzc.zzc + 8);
                                zzabVar.zzB(zzkVar.zzg());
                                zzabVar.zzV(zzfjVarZzc.zzf);
                                zzabVar.zzR(zzfjVarZzc.zzg);
                                zzabVar.zzM(Collections.singletonList(bArr));
                                zzad zzadVarZzaf = zzabVar.zzaf();
                                this.zzc.zzl(zzadVarZzaf);
                                zzfwq.zzk(zzadVarZzaf.zzq != -1);
                                this.zza.zze(zzadVarZzaf.zzq);
                                this.zze = true;
                            }
                        }
                    }
                }
                if (this.zzj.zzd(i8)) {
                    zzane zzaneVar4 = this.zzj;
                    this.zzn.zzJ(this.zzj.zza, zzfp.zzb(zzaneVar4.zza, zzaneVar4.zzb));
                    this.zzn.zzM(5);
                    this.zza.zza(j4, this.zzn);
                }
                if (this.zzk.zzd(i8)) {
                    zzane zzaneVar5 = this.zzk;
                    this.zzn.zzJ(this.zzk.zza, zzfp.zzb(zzaneVar5.zza, zzaneVar5.zzb));
                    this.zzn.zzM(5);
                    this.zza.zza(j4, this.zzn);
                }
                int i11 = i5 >> 1;
                this.zzd.zze(j3, i7, i11, this.zzm, this.zze);
                if (!this.zze) {
                    this.zzg.zzc(i11);
                    this.zzh.zzc(i11);
                    this.zzi.zzc(i11);
                }
                this.zzj.zzc(i11);
                this.zzk.zzc(i11);
                iZzd = i4;
                iZze = iZze;
                bArrZzN = bArrZzN;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        zzaoaVar.zzc();
        this.zzb = zzaoaVar.zzb();
        zzadx zzadxVarZzw = zzacuVar.zzw(zzaoaVar.zza(), 2);
        this.zzc = zzadxVarZzw;
        this.zzd = new zzamu(zzadxVarZzw);
        this.zza.zzb(zzacuVar, zzaoaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzc(boolean z2) {
        zzdb.zzb(this.zzc);
        int i3 = zzen.zza;
        if (z2) {
            this.zza.zzc();
            this.zzd.zza(this.zzl);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzd(long j3, int i3) {
        this.zzm = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zze() {
        this.zzl = 0L;
        this.zzm = C16907C.TIME_UNSET;
        zzfp.zzh(this.zzf);
        this.zzg.zzb();
        this.zzh.zzb();
        this.zzi.zzb();
        this.zzj.zzb();
        this.zzk.zzb();
        this.zza.zzc();
        zzamu zzamuVar = this.zzd;
        if (zzamuVar != null) {
            zzamuVar.zzd();
        }
    }
}
