package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadg {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final float zzi;
    public final int zzj;

    @Nullable
    public final String zzk;

    @Nullable
    public final zzfm zzl;

    private zzadg(List list, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f3, int i12, @Nullable String str, @Nullable zzfm zzfmVar) {
        this.zza = list;
        this.zzb = i3;
        this.zzc = i6;
        this.zzd = i7;
        this.zze = i8;
        this.zzf = i9;
        this.zzg = i10;
        this.zzh = i11;
        this.zzi = f3;
        this.zzj = i12;
        this.zzk = str;
        this.zzl = zzfmVar;
    }

    public static zzadg zza(zzed zzedVar) throws zzbh {
        return zzc(zzedVar, false, null);
    }

    public static zzadg zzb(zzed zzedVar, zzfm zzfmVar) throws zzbh {
        return zzc(zzedVar, true, zzfmVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static zzadg zzc(zzed zzedVar, boolean z2, @Nullable zzfm zzfmVar) throws zzbh {
        int i3;
        int i4;
        zzfi zzfiVar;
        int i5 = 4;
        try {
            if (z2) {
                zzedVar.zzM(4);
            } else {
                zzedVar.zzM(21);
            }
            int iZzm = zzedVar.zzm() & 3;
            int iZzm2 = zzedVar.zzm();
            int iZzd = zzedVar.zzd();
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < iZzm2; i8++) {
                zzedVar.zzM(1);
                int iZzq = zzedVar.zzq();
                for (int i9 = 0; i9 < iZzq; i9++) {
                    int iZzq2 = zzedVar.zzq();
                    i7 += iZzq2 + 4;
                    zzedVar.zzM(iZzq2);
                }
            }
            zzedVar.zzL(iZzd);
            byte[] bArr = new byte[i7];
            zzfm zzfmVar2 = zzfmVar;
            int i10 = 0;
            int i11 = 0;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            float f3 = 1.0f;
            int i20 = -1;
            String strZzd = null;
            while (i10 < iZzm2) {
                int iZzm3 = zzedVar.zzm() & 63;
                int iZzq3 = zzedVar.zzq();
                zzfm zzfmVarZzd = zzfmVar2;
                int i21 = 0;
                while (i21 < iZzq3) {
                    int iZzq4 = zzedVar.zzq();
                    int i22 = iZzm2;
                    System.arraycopy(zzfp.zza, i6, bArr, i11, i5);
                    int i23 = i11 + 4;
                    System.arraycopy(zzedVar.zzN(), zzedVar.zzd(), bArr, i23, iZzq4);
                    int i24 = 32;
                    if (iZzm3 == 32) {
                        if (i21 == 0) {
                            zzfmVarZzd = zzfp.zzd(bArr, i23, i23 + iZzq4);
                            i3 = iZzq3;
                            iZzm3 = iZzm3;
                            i21 = 0;
                        }
                        i11 = i23 + iZzq4;
                        zzedVar.zzM(iZzq4);
                        i21++;
                        iZzm2 = i22;
                        iZzq3 = i3;
                        iZzm3 = iZzm3;
                        i5 = 4;
                        i6 = 0;
                    } else {
                        i24 = iZzm3;
                    }
                    i3 = iZzq3;
                    int i25 = 8;
                    if (i24 != 33) {
                        iZzm3 = iZzm3;
                        if (i24 == 39 && i21 == 0) {
                            int i26 = i11 + 6;
                            int i27 = (i23 + iZzq4) - 1;
                            while (true) {
                                byte b3 = bArr[i27];
                                if (b3 != 0) {
                                    if (b3 != 0 && i27 > i26) {
                                        zzfq zzfqVar = new zzfq(bArr, i26, i27 + 1);
                                        while (true) {
                                            if (zzfqVar.zzg(16)) {
                                                int iZza = zzfqVar.zza(i25);
                                                int i28 = 0;
                                                while (iZza == 255) {
                                                    i28 += 255;
                                                    iZza = zzfqVar.zza(i25);
                                                }
                                                int i29 = i28 + iZza;
                                                int iZza2 = zzfqVar.zza(i25);
                                                int i30 = 0;
                                                while (iZza2 == 255) {
                                                    i30 += 255;
                                                    iZza2 = zzfqVar.zza(8);
                                                }
                                                int i31 = i30 + iZza2;
                                                if (i31 != 0 && zzfqVar.zzg(i31)) {
                                                    if (i29 == 176) {
                                                        int iZzc = zzfqVar.zzc();
                                                        boolean zZzh = zzfqVar.zzh();
                                                        int iZzc2 = zZzh ? zzfqVar.zzc() : 0;
                                                        int iZzc3 = zzfqVar.zzc();
                                                        int i32 = 0;
                                                        int iZzc4 = -1;
                                                        int iZzc5 = -1;
                                                        int i33 = -1;
                                                        int iZza3 = -1;
                                                        int i34 = -1;
                                                        int iZza4 = -1;
                                                        while (true) {
                                                            if (i32 <= iZzc3) {
                                                                iZzc4 = zzfqVar.zzc();
                                                                iZzc5 = zzfqVar.zzc();
                                                                i4 = i21;
                                                                int iZza5 = zzfqVar.zza(6);
                                                                if (iZza5 != 63) {
                                                                    iZza3 = zzfqVar.zza(iZza5 == 0 ? Math.max(0, iZzc - 30) : Math.max(0, (iZza5 + iZzc) - 31));
                                                                    if (zZzh) {
                                                                        int iZza6 = zzfqVar.zza(6);
                                                                        if (iZza6 != 63) {
                                                                            iZza4 = zzfqVar.zza(iZza6 == 0 ? Math.max(0, iZzc2 - 30) : Math.max(0, (iZza6 + iZzc2) - 31));
                                                                            i34 = iZza6;
                                                                        }
                                                                    } else {
                                                                        zZzh = zZzh;
                                                                    }
                                                                    if (zzfqVar.zzh()) {
                                                                        zzfqVar.zzf(10);
                                                                    }
                                                                    i32++;
                                                                    i33 = iZza5;
                                                                    i21 = i4;
                                                                    zZzh = zZzh;
                                                                    i12 = i12;
                                                                }
                                                                zzfiVar = null;
                                                            } else {
                                                                i4 = i21;
                                                                i12 = i12;
                                                                zzfiVar = new zzfi(iZzc, iZzc2, iZzc3 + 1, iZzc4, iZzc5, i33, iZza3, i34, iZza4);
                                                            }
                                                        }
                                                    } else {
                                                        i25 = 8;
                                                    }
                                                }
                                                i12 = i12;
                                                zzfiVar = null;
                                            }
                                        }
                                    }
                                    if (zzfiVar == null && zzfmVarZzd != null) {
                                        if (zzfiVar.zza == ((zzfc) zzfmVarZzd.zza.get(0)).zzb) {
                                            i21 = i4;
                                            i12 = i12;
                                            i19 = 4;
                                        } else {
                                            i21 = i4;
                                            i12 = i12;
                                            i19 = 5;
                                        }
                                    }
                                } else if (i27 > i26) {
                                    i27--;
                                }
                                i4 = i21;
                                i12 = i12;
                                zzfiVar = null;
                                if (zzfiVar == null) {
                                }
                            }
                        } else {
                            i4 = i21;
                            i12 = i12;
                        }
                        i21 = i4;
                        i12 = i12;
                    } else if (i21 == 0) {
                        zzfj zzfjVarZzc = zzfp.zzc(bArr, i23, i23 + iZzq4, zzfmVarZzd);
                        int i35 = zzfjVarZzc.zzd;
                        int i36 = zzfjVarZzc.zze;
                        int i37 = zzfjVarZzc.zzb + 8;
                        int i38 = zzfjVarZzc.zzc + 8;
                        int i39 = zzfjVarZzc.zzh;
                        int i40 = zzfjVarZzc.zzi;
                        int i41 = zzfjVarZzc.zzj;
                        float f4 = zzfjVarZzc.zzf;
                        int i42 = zzfjVarZzc.zzg;
                        zzfe zzfeVar = zzfjVarZzc.zza;
                        if (zzfeVar != null) {
                            strZzd = zzdd.zzd(zzfeVar.zza, zzfeVar.zzb, zzfeVar.zzc, zzfeVar.zzd, zzfeVar.zze, zzfeVar.zzf);
                        }
                        i12 = i35;
                        i13 = i36;
                        i20 = i42;
                        i18 = i41;
                        i16 = i39;
                        f3 = f4;
                        i17 = i40;
                        i15 = i38;
                        i14 = i37;
                    } else {
                        iZzm3 = iZzm3;
                        i4 = i21;
                        i12 = i12;
                        i21 = i4;
                        i12 = i12;
                    }
                    i11 = i23 + iZzq4;
                    zzedVar.zzM(iZzq4);
                    i21++;
                    iZzm2 = i22;
                    iZzq3 = i3;
                    iZzm3 = iZzm3;
                    i5 = 4;
                    i6 = 0;
                }
                i10++;
                zzfmVar2 = zzfmVarZzd;
                i5 = 4;
                i6 = 0;
            }
            return new zzadg(i7 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iZzm + 1, i12, i13, i14, i15, i16, i17, i18, i19, f3, i20, strZzd, zzfmVar2);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw zzbh.zza("Error parsing".concat(true != z2 ? "HEVC config" : "L-HEVC config"), e3);
        }
    }
}
