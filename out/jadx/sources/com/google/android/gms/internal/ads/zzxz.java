package com.google.android.gms.internal.ads;

import java.util.Objects;
import okhttp3.internal.http2.Http2;

/* JADX INFO: loaded from: classes11.dex */
final class zzxz extends zzxw {
    private final boolean zze;
    private final zzxp zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final int zzm;
    private final boolean zzn;
    private final int zzo;
    private final boolean zzp;
    private final boolean zzq;
    private final int zzr;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:84:0x010c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0127  */
    public zzxz(int i3, zzbw zzbwVar, int i4, zzxp zzxpVar, int i5, int i6, boolean z2) {
        boolean z3;
        boolean z4;
        int i7;
        byte b3;
        boolean z5;
        zzad zzadVar;
        int i8;
        int i9;
        int i10;
        super(i3, zzbwVar, i4);
        this.zzf = zzxpVar;
        int i11 = 1;
        int i12 = true != zzxpVar.zzE ? 16 : 24;
        if (z2) {
            zzad zzadVar2 = this.zzd;
            int i13 = zzadVar2.zzu;
            float f3 = zzadVar2.zzw;
            if (f3 == -1.0f || f3 <= 2.1474836E9f) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        this.zze = z3;
        if (!z2 || (((i8 = (zzadVar = this.zzd).zzu) != -1 && i8 < 0) || ((i9 = zzadVar.zzv) != -1 && i9 < 0))) {
            z4 = false;
        } else {
            float f4 = zzadVar.zzw;
            if ((f4 == -1.0f || f4 >= 0.0f) && ((i10 = zzadVar.zzj) == -1 || i10 >= 0)) {
                z4 = true;
            } else {
                z4 = false;
            }
        }
        this.zzg = z4;
        this.zzh = zzlo.zza(i5, false);
        zzad zzadVar3 = this.zzd;
        float f5 = zzadVar3.zzw;
        this.zzi = f5 != -1.0f && f5 >= 10.0f;
        this.zzj = zzadVar3.zzj;
        this.zzk = zzadVar3.zza();
        this.zzm = zzyb.zzb(this.zzd.zzf, 0);
        int i14 = this.zzd.zzf;
        this.zzn = i14 == 0 || (i14 & 1) != 0;
        int i15 = 0;
        while (true) {
            if (i15 >= zzxpVar.zzl.size()) {
                i15 = Integer.MAX_VALUE;
                break;
            }
            String str = this.zzd.zzo;
            if (str != null && str.equals(zzxpVar.zzl.get(i15))) {
                break;
            } else {
                i15++;
            }
        }
        this.zzl = i15;
        this.zzp = (i5 & 384) == 128;
        this.zzq = (i5 & 64) == 64;
        zzad zzadVar4 = this.zzd;
        String str2 = zzadVar4.zzo;
        if (str2 == null) {
            i7 = 0;
        } else {
            i7 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    b3 = 0;
                    break;
                case "video/av01":
                    b3 = 1;
                    break;
                case "video/hevc":
                    b3 = 2;
                    break;
                case "video/avc":
                    b3 = 4;
                    break;
                case "video/x-vnd.on2.vp9":
                    b3 = 3;
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 == 0) {
                i7 = 5;
            } else if (b3 != 1) {
                if (b3 == 2) {
                    i7 = 3;
                } else if (b3 == 3) {
                    i7 = 2;
                } else if (b3 != 4) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
            }
        }
        this.zzr = i7;
        if ((zzadVar4.zzf & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            i11 = 0;
        } else {
            zzxp zzxpVar2 = this.zzf;
            if (!zzlo.zza(i5, zzxpVar2.zzN) || (!(z5 = this.zze) && !zzxpVar2.zzC)) {
                i11 = 0;
            } else if (zzlo.zza(i5, false) && this.zzg && z5 && zzadVar4.zzj != -1 && (i12 & i5) != 0) {
                i11 = 2;
            }
        }
        this.zzo = i11;
    }

    public static /* synthetic */ int zza(zzxz zzxzVar, zzxz zzxzVar2) {
        zzgaz zzgazVarZza = (zzxzVar.zze && zzxzVar.zzh) ? zzyb.zzc : zzyb.zzc.zza();
        zzfzd zzfzdVarZzj = zzfzd.zzj();
        boolean z2 = zzxzVar.zzf.zzy;
        return zzfzdVarZzj.zzc(Integer.valueOf(zzxzVar.zzk), Integer.valueOf(zzxzVar2.zzk), zzgazVarZza).zzc(Integer.valueOf(zzxzVar.zzj), Integer.valueOf(zzxzVar2.zzj), zzgazVarZza).zza();
    }

    public static /* synthetic */ int zzd(zzxz zzxzVar, zzxz zzxzVar2) {
        zzfzd zzfzdVarZzd = zzfzd.zzj().zzd(zzxzVar.zzh, zzxzVar2.zzh).zzb(zzxzVar.zzm, zzxzVar2.zzm).zzd(zzxzVar.zzn, zzxzVar2.zzn).zzd(zzxzVar.zzi, zzxzVar2.zzi).zzd(zzxzVar.zze, zzxzVar2.zze).zzd(zzxzVar.zzg, zzxzVar2.zzg).zzc(Integer.valueOf(zzxzVar.zzl), Integer.valueOf(zzxzVar2.zzl), zzgaz.zzc().zza()).zzd(zzxzVar.zzp, zzxzVar2.zzp).zzd(zzxzVar.zzq, zzxzVar2.zzq);
        if (zzxzVar.zzp && zzxzVar.zzq) {
            zzfzdVarZzd = zzfzdVarZzd.zzb(zzxzVar.zzr, zzxzVar2.zzr);
        }
        return zzfzdVarZzd.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final int zzb() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzxw
    public final /* bridge */ /* synthetic */ boolean zzc(zzxw zzxwVar) {
        zzxz zzxzVar = (zzxz) zzxwVar;
        if (!Objects.equals(this.zzd.zzo, zzxzVar.zzd.zzo)) {
            return false;
        }
        boolean z2 = this.zzf.zzF;
        return this.zzp == zzxzVar.zzp && this.zzq == zzxzVar.zzq;
    }
}
