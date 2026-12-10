package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class zzfp {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final float[] zzb = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object zzc = new Object();
    private static int[] zzd = new int[10];

    public static int zza(byte[] bArr, int i3, int i4, boolean[] zArr) {
        int i5 = i4 - i3;
        zzdb.zzf(i5 >= 0);
        if (i5 == 0) {
            return i4;
        }
        if (zArr[0]) {
            zzh(zArr);
            return i3 - 3;
        }
        if (i5 > 1 && zArr[1] && bArr[i3] == 1) {
            zzh(zArr);
            return i3 - 2;
        }
        if (i5 > 2 && zArr[2] && bArr[i3] == 0 && bArr[i3 + 1] == 1) {
            zzh(zArr);
            return i3 - 1;
        }
        int i6 = i4 - 1;
        int i7 = i3 + 2;
        while (i7 < i6) {
            byte b3 = bArr[i7];
            if ((b3 & 254) == 0) {
                int i8 = i7 - 2;
                if (bArr[i8] == 0 && bArr[i7 - 1] == 0 && b3 == 1) {
                    zzh(zArr);
                    return i8;
                }
                i7 = i8;
            }
            i7 += 3;
        }
        zArr[0] = i5 <= 2 ? !(i5 != 2 ? !(zArr[1] && bArr[i6] == 1) : !(zArr[2] && bArr[i4 + (-2)] == 0 && bArr[i6] == 1)) : bArr[i4 + (-3)] == 0 && bArr[i4 + (-2)] == 0 && bArr[i6] == 1;
        zArr[1] = i5 <= 1 ? zArr[2] && bArr[i6] == 0 : bArr[i4 + (-2)] == 0 && bArr[i6] == 0;
        zArr[2] = bArr[i6] == 0;
        return i4;
    }

    public static int zzb(byte[] bArr, int i3) {
        int i4;
        synchronized (zzc) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < i3) {
                while (true) {
                    try {
                        if (i5 >= i3 - 2) {
                            i5 = i3;
                            break;
                        }
                        int i7 = i5 + 1;
                        if (bArr[i5] == 0 && bArr[i7] == 0 && bArr[i5 + 2] == 3) {
                            break;
                        }
                        i5 = i7;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i5 < i3) {
                    int[] iArr = zzd;
                    int length = iArr.length;
                    if (length <= i6) {
                        zzd = Arrays.copyOf(iArr, length + length);
                    }
                    zzd[i6] = i5;
                    i5 += 3;
                    i6++;
                }
            }
            i4 = i3 - i6;
            int i8 = 0;
            int i9 = 0;
            for (int i10 = 0; i10 < i6; i10++) {
                int i11 = zzd[i10] - i8;
                System.arraycopy(bArr, i8, bArr, i9, i11);
                int i12 = i9 + i11;
                int i13 = i12 + 1;
                bArr[i12] = 0;
                i9 = i12 + 2;
                bArr[i13] = 0;
                i8 += i11 + 3;
            }
            System.arraycopy(bArr, i8, bArr, i9, i4 - i9);
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Multi-variable type inference failed */
    public static zzfj zzc(byte[] bArr, int i3, int i4, @Nullable zzfm zzfmVar) {
        boolean z2;
        int i5;
        int iZzc;
        int iZzc2;
        int i6;
        int i7;
        int iZzc3;
        int iMax;
        int i8;
        int iZzb;
        float f3;
        int i9;
        int i10;
        int i11;
        zzfl zzflVar;
        int i12;
        int iZza;
        int i13;
        int i14;
        zzfh zzfhVar;
        zzfd zzfdVarZzl = zzl(new zzfq(bArr, i3, i4));
        zzfq zzfqVar = new zzfq(bArr, i3 + 2, i4);
        zzfqVar.zzf(4);
        int iZza2 = zzfqVar.zza(3);
        if (zzfdVarZzl.zzb == 0 || iZza2 != 7) {
            z2 = false;
        } else {
            iZza2 = 7;
            z2 = true;
        }
        int i15 = (zzfmVar == null || zzfmVar.zza.isEmpty()) ? 0 : ((zzfc) zzfmVar.zza.get(Math.min(zzfdVarZzl.zzb, zzfmVar.zza.size() - 1))).zza;
        zzfe zzfeVarZzm = null;
        if (!z2) {
            zzfqVar.zze();
            zzfeVarZzm = zzm(zzfqVar, true, iZza2, null);
        } else if (zzfmVar != null) {
            zzff zzffVar = zzfmVar.zzb;
            int i16 = zzffVar.zzb[i15];
            if (zzffVar.zza.size() > i16) {
                zzfeVarZzm = (zzfe) zzfmVar.zzb.zza.get(i16);
            }
        }
        int iZzc4 = zzfqVar.zzc();
        if (z2) {
            int iZza3 = zzfqVar.zzh() ? zzfqVar.zza(8) : -1;
            if (zzfmVar == null || (zzfhVar = zzfmVar.zzc) == null) {
                i7 = 0;
                i6 = 0;
                iZzc2 = 0;
                iZzc3 = 0;
                iZzc = 0;
            } else {
                if (iZza3 == -1) {
                    iZza3 = zzfhVar.zzb[i15];
                }
                if (iZza3 == -1 || zzfhVar.zza.size() <= iZza3) {
                    i7 = 0;
                    i6 = 0;
                    iZzc2 = 0;
                    iZzc3 = 0;
                    iZzc = 0;
                } else {
                    zzfg zzfgVar = (zzfg) zzfmVar.zzc.zza.get(iZza3);
                    int i17 = zzfgVar.zza;
                    int i18 = zzfgVar.zzd;
                    iZzc = zzfgVar.zze;
                    int i19 = zzfgVar.zzb;
                    i7 = i18;
                    i6 = i17;
                    iZzc3 = zzfgVar.zzc;
                    iZzc2 = i19;
                }
            }
        } else {
            int iZzc5 = zzfqVar.zzc();
            if (iZzc5 == 3) {
                zzfqVar.zze();
                i5 = 3;
            } else {
                i5 = iZzc5;
            }
            int iZzc6 = zzfqVar.zzc();
            iZzc = zzfqVar.zzc();
            if (zzfqVar.zzh()) {
                int iZzc7 = zzfqVar.zzc();
                int iZzc8 = zzfqVar.zzc();
                int iZzc9 = zzfqVar.zzc();
                int iZzc10 = zzfqVar.zzc();
                iZzc6 = zzk(iZzc6, i5, iZzc7, iZzc8);
                iZzc = zzj(iZzc, i5, iZzc9, iZzc10);
            }
            iZzc2 = zzfqVar.zzc();
            i6 = iZzc5;
            i7 = iZzc6;
            iZzc3 = zzfqVar.zzc();
        }
        int iZzc11 = zzfqVar.zzc();
        if (z2) {
            iMax = -1;
        } else {
            int i20 = true != zzfqVar.zzh() ? iZza2 : 0;
            iMax = -1;
            while (i20 <= iZza2) {
                zzfqVar.zzc();
                iMax = Math.max(zzfqVar.zzc(), iMax);
                zzfqVar.zzc();
                i20++;
                iZza2 = iZza2;
            }
        }
        zzfqVar.zzc();
        zzfqVar.zzc();
        zzfqVar.zzc();
        zzfqVar.zzc();
        zzfqVar.zzc();
        zzfqVar.zzc();
        if (zzfqVar.zzh()) {
            int i21 = 6;
            if (z2 && zzfqVar.zzh()) {
                zzfqVar.zzf(6);
            } else if (zzfqVar.zzh()) {
                int i22 = 0;
                for (int i23 = 4; i22 < i23; i23 = 4) {
                    int i24 = 0;
                    while (i24 < i21) {
                        if (zzfqVar.zzh()) {
                            int iMin = Math.min(64, 1 << ((i22 + i22) + 4));
                            if (i22 > 1) {
                                zzfqVar.zzb();
                            }
                            for (int i25 = 0; i25 < iMin; i25++) {
                                zzfqVar.zzb();
                            }
                            i14 = 3;
                        } else {
                            zzfqVar.zzc();
                            i14 = 3;
                        }
                        i24 += i22 == i14 ? 3 : 1;
                        i7 = i7;
                        iMax = iMax;
                        i21 = 6;
                    }
                    i22++;
                    i21 = 6;
                }
            }
        }
        int i26 = i7;
        int i27 = iMax;
        zzfqVar.zzf(2);
        if (zzfqVar.zzh()) {
            zzfqVar.zzf(8);
            zzfqVar.zzc();
            zzfqVar.zzc();
            zzfqVar.zze();
        }
        int iZzc12 = zzfqVar.zzc();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i28 = -1;
        int i29 = -1;
        int i30 = 0;
        while (i30 < iZzc12) {
            if (i30 == 0 || !zzfqVar.zzh()) {
                int iZzc13 = zzfqVar.zzc();
                int iZzc14 = zzfqVar.zzc();
                iArr = new int[iZzc13];
                int i31 = 0;
                while (i31 < iZzc13) {
                    iArr[i31] = (i31 > 0 ? iArr[i31 - 1] : 0) - (zzfqVar.zzc() + 1);
                    zzfqVar.zze();
                    i31++;
                }
                int[] iArr2 = new int[iZzc14];
                int i32 = 0;
                while (i32 < iZzc14) {
                    iArr2[i32] = (i32 > 0 ? iArr2[i32 - 1] : 0) + zzfqVar.zzc() + 1;
                    zzfqVar.zze();
                    i32++;
                }
                i29 = iZzc14;
                iArrCopyOf = iArr2;
                i28 = iZzc13;
            } else {
                int i33 = i28 + i29;
                boolean zZzh = zzfqVar.zzh();
                boolean z3 = true;
                int iZzc15 = zzfqVar.zzc() + 1;
                int i34 = 1 - ((zZzh ? 1 : 0) + (zZzh ? 1 : 0));
                int i35 = i33 + 1;
                boolean[] zArr = new boolean[i35];
                int i36 = 0;
                while (i36 <= i33) {
                    if (zzfqVar.zzh()) {
                        zArr[i36] = z3;
                    } else {
                        zArr[i36] = zzfqVar.zzh();
                    }
                    i36++;
                    z3 = true;
                }
                int i37 = i29 - 1;
                int[] iArr3 = new int[i35];
                int[] iArr4 = new int[i35];
                int i38 = 0;
                while (true) {
                    i13 = i34 * iZzc15;
                    if (i37 < 0) {
                        break;
                    }
                    int i39 = iArrCopyOf[i37] + i13;
                    if (i39 < 0 && zArr[i28 + i37]) {
                        iArr3[i38] = i39;
                        i38++;
                    }
                    i37--;
                }
                if (i13 < 0 && zArr[i33]) {
                    iArr3[i38] = i13;
                    i38++;
                }
                int i40 = i38;
                for (int i41 = 0; i41 < i28; i41++) {
                    int i42 = iArr[i41] + i13;
                    if (i42 < 0 && zArr[i41]) {
                        iArr3[i40] = i42;
                        i40++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr3, i40);
                int i43 = 0;
                for (int i44 = i28 - 1; i44 >= 0; i44--) {
                    int i45 = iArr[i44] + i13;
                    if (i45 > 0 && zArr[i44]) {
                        iArr4[i43] = i45;
                        i43++;
                    }
                }
                if (i13 > 0 && zArr[i33]) {
                    iArr4[i43] = i13;
                    i43++;
                }
                int i46 = i43;
                for (int i47 = 0; i47 < i29; i47++) {
                    int i48 = iArrCopyOf[i47] + i13;
                    if (i48 > 0 && zArr[i28 + i47]) {
                        iArr4[i46] = i48;
                        i46++;
                    }
                }
                i29 = i46;
                iArrCopyOf = Arrays.copyOf(iArr4, i46);
                iArr = iArrCopyOf2;
                i28 = i40;
            }
            i30++;
            iZzc12 = iZzc12;
            zzfeVarZzm = zzfeVarZzm;
            zzfdVarZzl = zzfdVarZzl;
            iZzc3 = iZzc3;
            iZzc2 = iZzc2;
            i6 = i6;
        }
        zzfd zzfdVar = zzfdVarZzl;
        int i49 = i6;
        int i50 = iZzc2;
        int i51 = iZzc3;
        zzfe zzfeVar = zzfeVarZzm;
        if (zzfqVar.zzh()) {
            int iZzc16 = zzfqVar.zzc();
            for (int i52 = 0; i52 < iZzc16; i52++) {
                zzfqVar.zzf(iZzc11 + 5);
            }
        }
        zzfqVar.zzf(2);
        float f4 = 1.0f;
        if (zzfqVar.zzh()) {
            if (zzfqVar.zzh()) {
                int iZza4 = zzfqVar.zza(8);
                if (iZza4 == 255) {
                    int iZza5 = zzfqVar.zza(16);
                    int iZza6 = zzfqVar.zza(16);
                    if (iZza5 != 0 && iZza6 != 0) {
                        f4 = iZza5 / iZza6;
                    }
                } else if (iZza4 < 17) {
                    f4 = zzb[iZza4];
                } else {
                    zzdt.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza4);
                }
            }
            if (zzfqVar.zzh()) {
                zzfqVar.zze();
            }
            if (zzfqVar.zzh()) {
                zzfqVar.zzf(3);
                i11 = true != zzfqVar.zzh() ? 2 : 1;
                if (zzfqVar.zzh()) {
                    int iZza7 = zzfqVar.zza(8);
                    int iZza8 = zzfqVar.zza(8);
                    zzfqVar.zzf(8);
                    iZza = zzm.zza(iZza7);
                    iZzb = zzm.zzb(iZza8);
                } else {
                    iZzb = -1;
                    iZza = -1;
                }
            } else if (zzfmVar == null || (zzflVar = zzfmVar.zzd) == null || zzflVar.zza.size() <= (i12 = zzflVar.zzb[i15])) {
                iZzb = -1;
                i11 = -1;
                iZza = -1;
            } else {
                zzfk zzfkVar = (zzfk) zzfmVar.zzd.zza.get(i12);
                iZza = zzfkVar.zza;
                int i53 = zzfkVar.zzb;
                iZzb = zzfkVar.zzc;
                i11 = i53;
            }
            if (zzfqVar.zzh()) {
                zzfqVar.zzc();
                zzfqVar.zzc();
            }
            zzfqVar.zze();
            if (zzfqVar.zzh()) {
                iZzc += iZzc;
            }
            i10 = i11;
            i9 = iZza;
            i8 = iZzc;
            f3 = f4;
        } else {
            i8 = iZzc;
            iZzb = -1;
            f3 = 1.0f;
            i9 = -1;
            i10 = -1;
        }
        return new zzfj(zzfdVar, zzfeVar, i49, i50, i51, iZzc4, i26, i8, f3, i27, i9, i10, iZzb);
    }

    /* JADX WARN: Code duplicated, block: B:444:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0123  */
    /* JADX WARN: Code duplicated, block: B:69:0x0137  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0144  */
    /* JADX WARN: Multi-variable type inference failed */
    public static zzfm zzd(byte[] bArr, int i3, int i4) {
        int i5;
        int[] iArr;
        int i6;
        zzfl zzflVar;
        boolean z2;
        int iZza;
        int iZza2;
        int iZza3;
        int iZza4;
        int i7;
        int i8;
        int i9;
        int[] iArr2;
        int i10;
        boolean[][] zArr;
        int i11;
        boolean[][] zArr2;
        int[] iArr3;
        int i12;
        int i13;
        boolean z3;
        boolean zZzh;
        int i14;
        int i15;
        int i16;
        int iZzc;
        int i17;
        int i18;
        int i19;
        boolean z4;
        boolean z5;
        zzfq zzfqVar = new zzfq(bArr, i3, i4);
        zzfd zzfdVarZzl = zzl(zzfqVar);
        zzfqVar.zzf(4);
        boolean zZzh2 = zzfqVar.zzh();
        boolean zZzh3 = zzfqVar.zzh();
        int iZza5 = zzfqVar.zza(6);
        int i20 = iZza5 + 1;
        int iZza6 = zzfqVar.zza(3);
        zzfqVar.zzf(17);
        int i21 = 1;
        zzfe zzfeVarZzm = zzm(zzfqVar, true, iZza6, null);
        int i22 = 0;
        for (int i23 = true != zzfqVar.zzh() ? iZza6 : 0; i23 <= iZza6; i23++) {
            zzfqVar.zzc();
            zzfqVar.zzc();
            zzfqVar.zzc();
        }
        int iZza7 = zzfqVar.zza(6);
        int iZzc2 = zzfqVar.zzc() + 1;
        zzff zzffVar = new zzff(zzfzo.zzo(zzfeVarZzm), new int[1]);
        boolean z6 = i20 >= 2 && iZzc2 >= 2;
        boolean z7 = zZzh2 && zZzh3;
        int i24 = iZza7 + 1;
        if (!z6 || !z7 || i24 < i20) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iZzc2, i24);
        int[] iArr5 = new int[iZzc2];
        int[] iArr6 = new int[iZzc2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        while (i21 < iZzc2) {
            int i25 = 0;
            while (i22 <= iZza7) {
                if (zzfqVar.zzh()) {
                    iArr4[i21][i25] = i22;
                    iArr6[i21] = i22;
                    i25++;
                }
                iArr5[i21] = i25;
                i22++;
            }
            i21++;
            i22 = 0;
        }
        if (zzfqVar.zzh()) {
            zzfqVar.zzf(64);
            if (zzfqVar.zzh()) {
                zzfqVar.zzc();
            }
            int iZzc3 = zzfqVar.zzc();
            for (int i26 = 0; i26 < iZzc3; i26++) {
                zzfqVar.zzc();
                if (i26 == 0 || zzfqVar.zzh()) {
                    boolean zZzh4 = zzfqVar.zzh();
                    boolean zZzh5 = zzfqVar.zzh();
                    z5 = zZzh4;
                    z4 = zZzh5;
                    if (zZzh4 || zZzh5) {
                        zZzh = zzfqVar.zzh();
                        if (zZzh) {
                            zzfqVar.zzf(19);
                        }
                        zzfqVar.zzf(8);
                        if (zZzh) {
                            zzfqVar.zzf(4);
                        }
                        zzfqVar.zzf(15);
                        i15 = zZzh4;
                        i14 = zZzh5;
                    }
                    i16 = 0;
                    while (i16 <= iZza6) {
                        if (!zzfqVar.zzh() || zzfqVar.zzh()) {
                            zzfqVar.zzc();
                        } else {
                            if (zzfqVar.zzh()) {
                                iZzc = 0;
                            }
                            i17 = i15 + i14;
                            int[][] iArr7 = iArr4;
                            i18 = 0;
                            while (i18 < i17) {
                                int i27 = i17;
                                for (i19 = 0; i19 <= iZzc; i19++) {
                                    zzfqVar.zzc();
                                    zzfqVar.zzc();
                                    if (zZzh) {
                                        zzfqVar.zzc();
                                        zzfqVar.zzc();
                                    }
                                    zzfqVar.zze();
                                }
                                i18++;
                                i17 = i27;
                            }
                            i16++;
                            iArr6 = iArr6;
                            iZzc3 = iZzc3;
                            iArr4 = iArr7;
                        }
                        iZzc = zzfqVar.zzc();
                        i17 = i15 + i14;
                        int[][] iArr8 = iArr4;
                        i18 = 0;
                        while (i18 < i17) {
                            int i28 = i17;
                            while (i19 <= iZzc) {
                                zzfqVar.zzc();
                                zzfqVar.zzc();
                                if (zZzh) {
                                    zzfqVar.zzc();
                                    zzfqVar.zzc();
                                }
                                zzfqVar.zze();
                            }
                            i18++;
                            i17 = i28;
                        }
                        i16++;
                        iArr6 = iArr6;
                        iZzc3 = iZzc3;
                        iArr4 = iArr8;
                    }
                } else {
                    z5 = false;
                    z4 = false;
                }
                zZzh = false;
                i15 = z5;
                i14 = z4;
                i16 = 0;
                while (i16 <= iZza6) {
                    if (zzfqVar.zzh()) {
                        zzfqVar.zzc();
                        iZzc = zzfqVar.zzc();
                    } else {
                        zzfqVar.zzc();
                        iZzc = zzfqVar.zzc();
                    }
                    i17 = i15 + i14;
                    int[][] iArr9 = iArr4;
                    i18 = 0;
                    while (i18 < i17) {
                        int i29 = i17;
                        while (i19 <= iZzc) {
                            zzfqVar.zzc();
                            zzfqVar.zzc();
                            if (zZzh) {
                                zzfqVar.zzc();
                                zzfqVar.zzc();
                            }
                            zzfqVar.zze();
                        }
                        i18++;
                        i17 = i29;
                    }
                    i16++;
                    iArr6 = iArr6;
                    iZzc3 = iZzc3;
                    iArr4 = iArr9;
                }
            }
        }
        int[][] iArr10 = iArr4;
        int[] iArr11 = iArr6;
        if (!zzfqVar.zzh()) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        zzfqVar.zzd();
        zzfe zzfeVarZzm2 = zzm(zzfqVar, false, iZza6, zzfeVarZzm);
        boolean zZzh6 = zzfqVar.zzh();
        boolean[] zArr3 = new boolean[16];
        int i30 = 0;
        for (int i31 = 0; i31 < 16; i31++) {
            boolean zZzh7 = zzfqVar.zzh();
            zArr3[i31] = zZzh7;
            if (zZzh7) {
                i30++;
            }
        }
        if (i30 == 0 || !zArr3[1]) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        int i32 = i30 + 1;
        int[] iArr12 = new int[i30];
        for (int i33 = 0; i33 < i30 - (zZzh6 ? 1 : 0); i33++) {
            iArr12[i33] = zzfqVar.zza(3);
        }
        int[] iArr13 = new int[i32];
        if (zZzh6) {
            for (int i34 = 1; i34 < i30; i34++) {
                for (int i35 = 0; i35 < i34; i35++) {
                    iArr13[i34] = iArr13[i34] + iArr12[i35] + 1;
                }
            }
            iArr13[i30] = 6;
        }
        int[][] iArr14 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i20, i30);
        int[] iArr15 = new int[i20];
        iArr15[0] = 0;
        boolean zZzh8 = zzfqVar.zzh();
        int i36 = 1;
        while (i36 < i20) {
            if (zZzh8) {
                iArr15[i36] = zzfqVar.zza(6);
            } else {
                iArr15[i36] = i36;
            }
            if (zZzh6) {
                z3 = zZzh6 ? 1 : 0;
                int i37 = 0;
                while (i37 < i30) {
                    int i38 = i37 + 1;
                    iArr14[i36][i37] = (iArr15[i36] & ((1 << iArr13[i38]) - 1)) >> iArr13[i37];
                    i37 = i38;
                }
            } else {
                int i39 = 0;
                while (i39 < i30) {
                    iArr14[i36][i39] = zzfqVar.zza(iArr12[i39] + 1);
                    i39++;
                    zZzh6 = zZzh6 ? 1 : 0;
                }
                z3 = zZzh6;
            }
            i36++;
            zZzh6 = z3;
        }
        int[] iArr16 = new int[i24];
        int i40 = 1;
        for (int i41 = 0; i41 < i20; i41++) {
            iArr16[iArr15[i41]] = -1;
            int i42 = 0;
            int i43 = 0;
            while (i42 < 16) {
                if (zArr3[i42]) {
                    i12 = 1;
                    if (i42 == 1) {
                        iArr16[iArr15[i41]] = iArr14[i41][i43];
                        i13 = 1;
                    } else {
                        i13 = i42;
                    }
                    i43++;
                    i42 = i13;
                } else {
                    i12 = 1;
                }
                i42 += i12;
            }
            if (i41 > 0) {
                int i44 = 0;
                while (true) {
                    if (i44 >= i41) {
                        i40++;
                        break;
                    }
                    if (iArr16[iArr15[i41]] == iArr16[iArr15[i44]]) {
                        break;
                    }
                    i44++;
                }
            }
        }
        int iZza8 = zzfqVar.zza(4);
        if (i40 < 2 || iZza8 == 0) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        int[] iArr17 = new int[i40];
        for (int i45 = 0; i45 < i40; i45++) {
            iArr17[i45] = zzfqVar.zza(iZza8);
        }
        int[] iArr18 = new int[i24];
        for (int i46 = 0; i46 < i20; i46++) {
            iArr18[Math.min(iArr15[i46], iZza7)] = i46;
        }
        zzfzl zzfzlVar = new zzfzl();
        int i47 = 0;
        while (i47 <= iZza7) {
            int[] iArr19 = iArr16;
            int iMin = Math.min(iArr16[i47], i40 - 1);
            zzfzlVar.zzf(new zzfc(iArr18[i47], iMin >= 0 ? iArr17[iMin] : -1));
            i47++;
            iArr16 = iArr19;
        }
        zzfzo zzfzoVarZzi = zzfzlVar.zzi();
        if (((zzfc) zzfzoVarZzi.get(0)).zzb == -1) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        int i48 = 1;
        while (true) {
            if (i48 > iZza7) {
                i5 = -1;
                i48 = -1;
                break;
            }
            i5 = -1;
            if (((zzfc) zzfzoVarZzi.get(i48)).zzb != -1) {
                break;
            }
            i48++;
        }
        if (i48 == i5) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        Class cls = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls, i20, i20);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls, i20, i20);
        for (int i49 = 1; i49 < i20; i49++) {
            for (int i50 = 0; i50 < i49; i50++) {
                boolean[] zArr6 = zArr4[i49];
                boolean[] zArr7 = zArr5[i49];
                boolean zZzh9 = zzfqVar.zzh();
                zArr7[i50] = zZzh9;
                zArr6[i50] = zZzh9;
            }
        }
        for (int i51 = 1; i51 < i20; i51++) {
            for (int i52 = 0; i52 < iZza5; i52++) {
                for (int i53 = 0; i53 < i51; i53++) {
                    boolean[] zArr8 = zArr5[i51];
                    if (zArr8[i53] && zArr5[i53][i52]) {
                        zArr8[i52] = true;
                        break;
                    }
                }
            }
        }
        int[] iArr20 = new int[i24];
        for (int i54 = 0; i54 < i20; i54++) {
            int i55 = 0;
            for (int i56 = 0; i56 < i54; i56++) {
                i55 += zArr4[i54][i56] ? 1 : 0;
            }
            iArr20[iArr15[i54]] = i55;
        }
        int i57 = 0;
        for (int i58 = 0; i58 < i20; i58++) {
            if (iArr20[iArr15[i58]] == 0) {
                i57++;
            }
        }
        if (i57 > 1) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        int[] iArr21 = new int[i20];
        int i59 = iZzc2;
        int[] iArr22 = new int[i59];
        if (zzfqVar.zzh()) {
            int i60 = 0;
            while (i60 < i20) {
                iArr21[i60] = zzfqVar.zza(3);
                i60++;
                iArr15 = iArr15;
            }
            iArr = iArr15;
            i6 = iZza6;
        } else {
            iArr = iArr15;
            i6 = iZza6;
            Arrays.fill(iArr21, 0, i20, i6);
        }
        int i61 = 0;
        while (i61 < i59) {
            int i62 = i48;
            boolean[][] zArr9 = zArr5;
            int[] iArr23 = iArr20;
            int iMax = 0;
            for (int i63 = 0; i63 < iArr5[i61]; i63++) {
                iMax = Math.max(iMax, iArr21[((zzfc) zzfzoVarZzi.get(iArr10[i61][i63])).zza]);
            }
            iArr22[i61] = iMax + 1;
            i61++;
            zArr5 = zArr9;
            iArr20 = iArr23;
            i48 = i62;
        }
        int i64 = i48;
        boolean[][] zArr10 = zArr5;
        int[] iArr24 = iArr20;
        if (zzfqVar.zzh()) {
            int i65 = 0;
            while (i65 < iZza5) {
                int i66 = i65 + 1;
                for (int i67 = i66; i67 < i20; i67++) {
                    if (zArr4[i67][i65]) {
                        zzfqVar.zzf(3);
                    }
                }
                i65 = i66;
            }
        }
        zzfqVar.zze();
        int iZzc4 = zzfqVar.zzc() + 1;
        zzfzl zzfzlVar2 = new zzfzl();
        zzfzlVar2.zzf(zzfeVarZzm);
        if (iZzc4 > 1) {
            zzfe zzfeVarZzm3 = zzfeVarZzm2;
            zzfzlVar2.zzf(zzfeVarZzm3);
            for (int i68 = 2; i68 < iZzc4; i68++) {
                zzfeVarZzm3 = zzm(zzfqVar, zzfqVar.zzh(), i6, zzfeVarZzm3);
                zzfzlVar2.zzf(zzfeVarZzm3);
            }
        }
        zzfzo zzfzoVarZzi2 = zzfzlVar2.zzi();
        int iZzc5 = zzfqVar.zzc() + i59;
        if (iZzc5 > i59) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        int iZza9 = zzfqVar.zza(2);
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iZzc5, i24);
        int[] iArr25 = new int[iZzc5];
        int[] iArr26 = new int[iZzc5];
        int i69 = 0;
        while (i69 < i59) {
            int i70 = i59;
            iArr25[i69] = 0;
            int i71 = iArr11[i69];
            iArr26[i69] = i71;
            if (iZza9 == 0) {
                zArr2 = zArr4;
                i11 = i20;
                iArr3 = iArr22;
                Arrays.fill(zArr11[i69], 0, iArr5[i69], true);
                iArr25[i69] = iArr5[i69];
            } else {
                i11 = i20;
                zArr2 = zArr4;
                iArr3 = iArr22;
                if (iZza9 == 1) {
                    for (int i72 = 0; i72 < iArr5[i69]; i72++) {
                        zArr11[i69][i72] = iArr10[i69][i72] == i71;
                    }
                    iArr25[i69] = 1;
                } else {
                    zArr11[0][0] = true;
                    iArr25[0] = 1;
                }
                i69++;
                i59 = i70;
                zArr4 = zArr2;
                iArr22 = iArr3;
                i20 = i11;
            }
            i69++;
            i59 = i70;
            zArr4 = zArr2;
            iArr22 = iArr3;
            i20 = i11;
        }
        int i73 = i20;
        boolean[][] zArr12 = zArr4;
        int[] iArr27 = iArr22;
        int i74 = i59;
        int[] iArr28 = new int[i24];
        int i75 = 2;
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iZzc5, i24);
        int i76 = 0;
        int i77 = 1;
        while (i77 < iZzc5) {
            if (iZza9 == i75) {
                for (int i78 = 0; i78 < iArr5[i77]; i78++) {
                    zArr11[i77][i78] = zzfqVar.zzh();
                    int i79 = iArr25[i77];
                    boolean z8 = zArr11[i77][i78];
                    iArr25[i77] = i79 + (z8 ? 1 : 0);
                    if (z8) {
                        iArr26[i77] = iArr10[i77][i78];
                    }
                }
            }
            if (i76 != 0) {
                i7 = iZza9;
                i8 = i64;
            } else if (iArr10[i77][0] == 0 && zArr11[i77][0]) {
                i76 = 0;
                int i80 = 1;
                while (i80 < iArr5[i77]) {
                    int i81 = iZza9;
                    int i82 = i64;
                    if (iArr10[i77][i80] == i82 && zArr11[i77][i82]) {
                        i76 = i77;
                    }
                    i80++;
                    i64 = i82;
                    iZza9 = i81;
                }
                i7 = iZza9;
                i8 = i64;
            } else {
                i7 = iZza9;
                i8 = i64;
                i76 = 0;
            }
            int i83 = 0;
            while (i83 < iArr5[i77]) {
                if (iZzc4 > 1) {
                    zArr13[i77][i83] = zArr11[i77][i83];
                    iArr2 = iArr26;
                    i10 = i8;
                    i9 = iZzc4;
                    int iZza10 = zzgch.zza(iZzc4, RoundingMode.CEILING);
                    if (zArr13[i77][i83]) {
                        zArr = zArr11;
                        break;
                    }
                    int i84 = ((zzfc) zzfzoVarZzi.get(iArr10[i77][i83])).zza;
                    int i85 = 0;
                    while (true) {
                        if (i85 >= i83) {
                            zArr = zArr11;
                            break;
                        }
                        zArr = zArr11;
                        if (zArr10[i84][((zzfc) zzfzoVarZzi.get(iArr10[i77][i85])).zza]) {
                            zArr13[i77][i83] = true;
                            break;
                        }
                        i85++;
                        zArr11 = zArr;
                    }
                    if (zArr13[i77][i83]) {
                        if (i76 <= 0 || i77 != i76) {
                            zzfqVar.zzf(iZza10);
                        } else {
                            iArr28[i83] = zzfqVar.zza(iZza10);
                        }
                    }
                } else {
                    i9 = iZzc4;
                    iArr2 = iArr26;
                    i10 = i8;
                    zArr = zArr11;
                }
                i83++;
                iArr26 = iArr2;
                i8 = i10;
                iZzc4 = i9;
                zArr11 = zArr;
            }
            int i86 = iZzc4;
            int[] iArr29 = iArr26;
            i64 = i8;
            boolean[][] zArr14 = zArr11;
            if (iArr25[i77] == 1 && iArr24[iArr29[i77]] > 0) {
                zzfqVar.zze();
            }
            i77++;
            iArr26 = iArr29;
            iZza9 = i7;
            iZzc4 = i86;
            zArr11 = zArr14;
            i75 = 2;
        }
        if (i76 == 0) {
            return new zzfm(zzfdVarZzl, null, zzffVar, null, null);
        }
        int iZzc6 = zzfqVar.zzc();
        int i87 = iZzc6 + 1;
        zzfzl zzfzlVarZzi = zzfzo.zzi(i87);
        int[] iArr30 = new int[i73];
        int i88 = 0;
        while (i88 < i87) {
            int iZza11 = zzfqVar.zza(16);
            int iZza12 = zzfqVar.zza(16);
            if (zzfqVar.zzh()) {
                iZza2 = zzfqVar.zza(2);
                if (iZza2 == 3) {
                    zzfqVar.zze();
                }
                iZza3 = zzfqVar.zza(4);
                iZza4 = zzfqVar.zza(4);
            } else {
                iZza2 = 0;
                iZza3 = 0;
                iZza4 = 0;
            }
            if (zzfqVar.zzh()) {
                int iZzc7 = zzfqVar.zzc();
                int iZzc8 = zzfqVar.zzc();
                int iZzc9 = zzfqVar.zzc();
                int iZzc10 = zzfqVar.zzc();
                iZza11 = zzk(iZza11, iZza2, iZzc7, iZzc8);
                iZza12 = zzj(iZza12, iZza2, iZzc9, iZzc10);
            }
            zzfzlVarZzi.zzf(new zzfg(iZza2, iZza3, iZza4, iZza11, iZza12));
            i88++;
            zzfzoVarZzi = zzfzoVarZzi;
            zzfdVarZzl = zzfdVarZzl;
            iArr28 = iArr28;
        }
        zzfd zzfdVar = zzfdVarZzl;
        zzfzo zzfzoVar = zzfzoVarZzi;
        int[] iArr31 = iArr28;
        if (i87 <= 1 || !zzfqVar.zzh()) {
            for (int i89 = 1; i89 < i73; i89++) {
                iArr30[i89] = Math.min(i89, iZzc6);
            }
        } else {
            int iZza13 = zzgch.zza(i87, RoundingMode.CEILING);
            for (int i90 = 1; i90 < i73; i90++) {
                iArr30[i90] = zzfqVar.zza(iZza13);
            }
        }
        zzfh zzfhVar = new zzfh(zzfzlVarZzi.zzi(), iArr30);
        zzfqVar.zzf(2);
        for (int i91 = 1; i91 < i73; i91++) {
            if (iArr24[iArr[i91]] == 0) {
                zzfqVar.zze();
            }
        }
        for (int i92 = 1; i92 < iZzc5; i92++) {
            boolean zZzh10 = zzfqVar.zzh();
            int i93 = 0;
            while (i93 < iArr27[i92]) {
                if ((i93 <= 0 || !zZzh10) ? i93 == 0 : zzfqVar.zzh()) {
                    for (int i94 = 0; i94 < iArr5[i92]; i94++) {
                        if (zArr13[i92][i94]) {
                            zzfqVar.zzc();
                        }
                    }
                    zzfqVar.zzc();
                    zzfqVar.zzc();
                }
                i93++;
            }
        }
        int iZzc11 = zzfqVar.zzc() + 2;
        if (zzfqVar.zzh()) {
            zzfqVar.zzf(iZzc11);
        } else {
            for (int i95 = 1; i95 < i73; i95++) {
                for (int i96 = 0; i96 < i95; i96++) {
                    if (zArr12[i95][i96]) {
                        zzfqVar.zzf(iZzc11);
                    }
                }
            }
        }
        int iZzc12 = zzfqVar.zzc();
        for (int i97 = 1; i97 <= iZzc12; i97++) {
            zzfqVar.zzf(8);
        }
        if (zzfqVar.zzh()) {
            zzfqVar.zzd();
            if (zzfqVar.zzh() || zzfqVar.zzh()) {
                zzfqVar.zze();
            }
            boolean zZzh11 = zzfqVar.zzh();
            boolean zZzh12 = zzfqVar.zzh();
            if (zZzh11 || zZzh12) {
                for (int i98 = 0; i98 < i74; i98++) {
                    for (int i99 = 0; i99 < iArr27[i98]; i99++) {
                        boolean zZzh13 = zZzh11 ? zzfqVar.zzh() : false;
                        boolean zZzh14 = zZzh12 ? zzfqVar.zzh() : false;
                        if (zZzh13) {
                            zzfqVar.zzf(32);
                        }
                        if (zZzh14) {
                            zzfqVar.zzf(18);
                        }
                    }
                }
            }
            boolean zZzh15 = zzfqVar.zzh();
            if (zZzh15) {
                z2 = true;
                iZza = zzfqVar.zza(4) + 1;
            } else {
                z2 = true;
                iZza = i73;
            }
            zzfzl zzfzlVarZzi2 = zzfzo.zzi(iZza);
            int[] iArr32 = new int[i73];
            int i100 = 0;
            while (i100 < iZza) {
                zzfqVar.zzf(3);
                int i101 = z2 != zzfqVar.zzh() ? 2 : 1;
                int iZza14 = zzm.zza(zzfqVar.zza(8));
                int iZzb = zzm.zzb(zzfqVar.zza(8));
                zzfqVar.zzf(8);
                zzfzlVarZzi2.zzf(new zzfk(iZza14, i101, iZzb));
                i100++;
                z2 = true;
            }
            if (zZzh15 && iZza > 1) {
                for (int i102 = 0; i102 < i73; i102++) {
                    iArr32[i102] = zzfqVar.zza(4);
                }
            }
            zzflVar = new zzfl(zzfzlVarZzi2.zzi(), iArr32);
        } else {
            zzflVar = null;
        }
        return new zzfm(zzfdVar, zzfzoVar, new zzff(zzfzoVarZzi2, iArr31), zzfhVar, zzflVar);
    }

    public static zzfn zze(byte[] bArr, int i3, int i4) {
        zzfq zzfqVar = new zzfq(bArr, 4, i4);
        int iZzc = zzfqVar.zzc();
        int iZzc2 = zzfqVar.zzc();
        zzfqVar.zze();
        return new zzfn(iZzc, iZzc2, zzfqVar.zzh());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01db  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:114:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ff A[PHI: r19
      0x01ff: PHI (r19v4 int) = (r19v2 int), (r19v6 int) binds: [B:107:0x01d0, B:114:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0207  */
    /* JADX WARN: Code duplicated, block: B:121:0x0213  */
    /* JADX WARN: Code duplicated, block: B:124:0x021e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0227  */
    /* JADX WARN: Code duplicated, block: B:130:0x022e  */
    /* JADX WARN: Code duplicated, block: B:133:0x023a  */
    /* JADX WARN: Code duplicated, block: B:135:0x025a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0261  */
    /* JADX WARN: Code duplicated, block: B:141:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:63:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0139  */
    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d A[PHI: r2
      0x016d: PHI (r2v24 int) = (r2v4 int), (r2v3 int) binds: [B:86:0x0173, B:82:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:85:0x0171 A[PHI: r2
      0x0171: PHI (r2v4 int) = (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v25 int) binds: [B:72:0x0154, B:74:0x0158, B:76:0x015c, B:78:0x0160, B:80:0x0164, B:83:0x016a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Code duplicated, block: B:94:0x018f  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a3  */
    /* JADX WARN: Instruction removed from duplicated block: B:102:0x01ac, please report this as an issue */
    public static zzfo zzf(byte[] bArr, int i3, int i4) {
        int iZzc;
        int i5;
        boolean zZzh;
        int iZzc2;
        int iZzc3;
        int i6;
        int i7;
        int i8;
        int i9;
        int iZzb;
        int i10;
        int iZzc4;
        boolean z2;
        boolean zZzh2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        float f3;
        int i18;
        int i19;
        int iZzb2;
        float f4;
        boolean zZzh3;
        boolean zZzh4;
        int i20;
        int iZza;
        int iZza2;
        int i21;
        int i22;
        zzfq zzfqVar = new zzfq(bArr, i3, i4);
        int iZza3 = zzfqVar.zza(8);
        int iZza4 = zzfqVar.zza(8);
        int iZza5 = zzfqVar.zza(8);
        int iZzc5 = zzfqVar.zzc();
        if (iZza3 == 100 || iZza3 == 110 || iZza3 == 122 || iZza3 == 244 || iZza3 == 44 || iZza3 == 83 || iZza3 == 86 || iZza3 == 118 || iZza3 == 128) {
            iZzc = zzfqVar.zzc();
            if (iZzc == 3) {
                zZzh = zzfqVar.zzh();
                i5 = 3;
            } else {
                i5 = iZzc;
                zZzh = false;
            }
            iZzc2 = zzfqVar.zzc();
            iZzc3 = zzfqVar.zzc();
            zzfqVar.zze();
            if (zzfqVar.zzh()) {
                if (i5 != 3) {
                    i6 = 8;
                } else {
                    i6 = 12;
                }
                for (i7 = 0; i7 < i6; i7++) {
                    if (!zzfqVar.zzh()) {
                        if (i7 < 6) {
                            i8 = 16;
                        } else {
                            i8 = 64;
                        }
                        iZzb = 8;
                        i10 = 8;
                        for (i9 = 0; i9 < i8; i9++) {
                            if (iZzb != 0) {
                                iZzb = ((i10 + zzfqVar.zzb()) + 256) % 256;
                            }
                            if (iZzb != 0) {
                                i10 = iZzb;
                            }
                        }
                    }
                }
            }
        } else if (iZza3 == 138) {
            iZza3 = TsExtractor.TS_STREAM_TYPE_DTS;
            iZzc = zzfqVar.zzc();
            if (iZzc == 3) {
                zZzh = zzfqVar.zzh();
                i5 = 3;
            } else {
                i5 = iZzc;
                zZzh = false;
            }
            iZzc2 = zzfqVar.zzc();
            iZzc3 = zzfqVar.zzc();
            zzfqVar.zze();
            if (zzfqVar.zzh()) {
                if (i5 != 3) {
                    i6 = 8;
                } else {
                    i6 = 12;
                }
                while (i7 < i6) {
                    if (!zzfqVar.zzh()) {
                        if (i7 < 6) {
                            i8 = 16;
                        } else {
                            i8 = 64;
                        }
                        iZzb = 8;
                        i10 = 8;
                        while (i9 < i8) {
                            if (iZzb != 0) {
                                iZzb = ((i10 + zzfqVar.zzb()) + 256) % 256;
                            }
                            if (iZzb != 0) {
                                i10 = iZzb;
                            }
                        }
                    }
                }
            }
        } else {
            iZzc = 1;
            zZzh = false;
            iZzc2 = 0;
            iZzc3 = 0;
        }
        int iZzc6 = zzfqVar.zzc() + 4;
        int iZzc7 = zzfqVar.zzc();
        if (iZzc7 != 0) {
            if (iZzc7 == 1) {
                boolean zZzh5 = zzfqVar.zzh();
                zzfqVar.zzb();
                zzfqVar.zzb();
                long jZzc = zzfqVar.zzc();
                for (int i23 = 0; i23 < jZzc; i23++) {
                    zzfqVar.zzc();
                }
                z2 = zZzh5;
                iZzc7 = 1;
                iZzc4 = 0;
            } else {
                iZzc4 = 0;
            }
            int iZzc8 = zzfqVar.zzc();
            zzfqVar.zze();
            int iZzc9 = zzfqVar.zzc() + 1;
            int iZzc10 = zzfqVar.zzc() + 1;
            zZzh2 = zzfqVar.zzh();
            i11 = 2 - (zZzh2 ? 1 : 0);
            if (!zZzh2) {
                zzfqVar.zze();
            }
            zzfqVar.zze();
            i12 = iZzc9 * 16;
            i13 = iZzc10 * i11 * 16;
            if (zzfqVar.zzh()) {
                int iZzc11 = zzfqVar.zzc();
                int iZzc12 = zzfqVar.zzc();
                int iZzc13 = zzfqVar.zzc();
                int iZzc14 = zzfqVar.zzc();
                if (iZzc == 0) {
                    i21 = 1;
                } else {
                    if (iZzc == 3) {
                        i21 = 1;
                    } else {
                        i21 = 2;
                    }
                    if (iZzc == 1) {
                        i22 = 2;
                    } else {
                        i22 = 1;
                    }
                    i11 *= i22;
                }
                i12 -= (iZzc11 + iZzc12) * i21;
                i13 -= (iZzc13 + iZzc14) * i11;
            }
            int i24 = i12;
            int i25 = i13;
            if (iZza3 != 44 || iZza3 == 86 || iZza3 == 100 || iZza3 == 110 || iZza3 == 122) {
                if ((iZza4 & 16) != 0) {
                    i14 = iZza3;
                    i15 = 0;
                } else {
                    i14 = iZza3;
                    i15 = 16;
                }
            } else if (iZza3 == 244) {
                iZza3 = 244;
                if ((iZza4 & 16) != 0) {
                    i14 = iZza3;
                    i15 = 0;
                } else {
                    i14 = iZza3;
                    i15 = 16;
                }
            } else {
                i14 = iZza3;
                i15 = 16;
            }
            i16 = -1;
            if (zzfqVar.zzh()) {
                if (zzfqVar.zzh()) {
                    iZza = zzfqVar.zza(8);
                    if (iZza == 255) {
                        iZza2 = zzfqVar.zza(16);
                        int iZza6 = zzfqVar.zza(16);
                        if (iZza2 != 0 || iZza6 == 0) {
                            f4 = 1.0f;
                        } else {
                            f4 = iZza2 / iZza6;
                        }
                    } else if (iZza < 17) {
                        f4 = zzb[iZza];
                    } else {
                        zzdt.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza);
                        f4 = 1.0f;
                    }
                } else {
                    f4 = 1.0f;
                }
                if (zzfqVar.zzh()) {
                    zzfqVar.zze();
                }
                if (zzfqVar.zzh()) {
                    zzfqVar.zzf(3);
                    i20 = true != zzfqVar.zzh() ? 2 : 1;
                    if (zzfqVar.zzh()) {
                        int iZza7 = zzfqVar.zza(8);
                        int iZza8 = zzfqVar.zza(8);
                        zzfqVar.zzf(8);
                        int iZza9 = zzm.zza(iZza7);
                        iZzb2 = zzm.zzb(iZza8);
                        i18 = iZza9;
                        i16 = i20;
                    } else {
                        i16 = i20;
                        i18 = -1;
                        iZzb2 = -1;
                    }
                } else {
                    i18 = -1;
                    iZzb2 = -1;
                }
                if (zzfqVar.zzh()) {
                    zzfqVar.zzc();
                    zzfqVar.zzc();
                }
                if (zzfqVar.zzh()) {
                    zzfqVar.zzf(65);
                }
                zZzh3 = zzfqVar.zzh();
                if (zZzh3) {
                    zzn(zzfqVar);
                }
                zZzh4 = zzfqVar.zzh();
                if (zZzh4) {
                    zzn(zzfqVar);
                }
                if (zZzh3 || zZzh4) {
                    zzfqVar.zze();
                }
                zzfqVar.zze();
                if (zzfqVar.zzh()) {
                    zzfqVar.zze();
                    zzfqVar.zzc();
                    zzfqVar.zzc();
                    zzfqVar.zzc();
                    zzfqVar.zzc();
                    int iZzc15 = zzfqVar.zzc();
                    zzfqVar.zzc();
                    i17 = iZzc15;
                } else {
                    i17 = i15;
                }
                i19 = i16;
                f3 = f4;
            } else {
                i17 = i15;
                f3 = 1.0f;
                i18 = -1;
                i19 = -1;
                iZzb2 = -1;
            }
            return new zzfo(i14, iZza4, iZza5, iZzc5, iZzc8, i24, i25, f3, iZzc2, iZzc3, zZzh, zZzh2, iZzc6, iZzc7, iZzc4, z2, i18, i19, iZzb2, i17);
        }
        iZzc4 = zzfqVar.zzc() + 4;
        z2 = false;
        int iZzc16 = zzfqVar.zzc();
        zzfqVar.zze();
        int iZzc17 = zzfqVar.zzc() + 1;
        int iZzc18 = zzfqVar.zzc() + 1;
        zZzh2 = zzfqVar.zzh();
        i11 = 2 - (zZzh2 ? 1 : 0);
        if (!zZzh2) {
            zzfqVar.zze();
        }
        zzfqVar.zze();
        i12 = iZzc17 * 16;
        i13 = iZzc18 * i11 * 16;
        if (zzfqVar.zzh()) {
            int iZzc19 = zzfqVar.zzc();
            int iZzc110 = zzfqVar.zzc();
            int iZzc111 = zzfqVar.zzc();
            int iZzc112 = zzfqVar.zzc();
            if (iZzc == 0) {
                i21 = 1;
            } else {
                if (iZzc == 3) {
                    i21 = 1;
                } else {
                    i21 = 2;
                }
                if (iZzc == 1) {
                    i22 = 2;
                } else {
                    i22 = 1;
                }
                i11 *= i22;
            }
            i12 -= (iZzc19 + iZzc110) * i21;
            i13 -= (iZzc111 + iZzc112) * i11;
        }
        int i26 = i12;
        int i27 = i13;
        if (iZza3 != 44) {
            if ((iZza4 & 16) != 0) {
                i14 = iZza3;
                i15 = 0;
            } else {
                i14 = iZza3;
                i15 = 16;
            }
        } else if ((iZza4 & 16) != 0) {
            i14 = iZza3;
            i15 = 0;
        } else {
            i14 = iZza3;
            i15 = 16;
        }
        i16 = -1;
        if (zzfqVar.zzh()) {
            if (zzfqVar.zzh()) {
                f4 = 1.0f;
            } else {
                iZza = zzfqVar.zza(8);
                if (iZza == 255) {
                    iZza2 = zzfqVar.zza(16);
                    int iZza10 = zzfqVar.zza(16);
                    if (iZza2 != 0) {
                        f4 = 1.0f;
                    } else {
                        f4 = 1.0f;
                    }
                } else if (iZza < 17) {
                    f4 = zzb[iZza];
                } else {
                    zzdt.zzf("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iZza);
                    f4 = 1.0f;
                }
            }
            if (zzfqVar.zzh()) {
                zzfqVar.zze();
            }
            if (zzfqVar.zzh()) {
                zzfqVar.zzf(3);
                if (true != zzfqVar.zzh()) {
                }
                if (zzfqVar.zzh()) {
                    int iZza11 = zzfqVar.zza(8);
                    int iZza12 = zzfqVar.zza(8);
                    zzfqVar.zzf(8);
                    int iZza13 = zzm.zza(iZza11);
                    iZzb2 = zzm.zzb(iZza12);
                    i18 = iZza13;
                    i16 = i20;
                } else {
                    i16 = i20;
                    i18 = -1;
                    iZzb2 = -1;
                }
            } else {
                i18 = -1;
                iZzb2 = -1;
            }
            if (zzfqVar.zzh()) {
                zzfqVar.zzc();
                zzfqVar.zzc();
            }
            if (zzfqVar.zzh()) {
                zzfqVar.zzf(65);
            }
            zZzh3 = zzfqVar.zzh();
            if (zZzh3) {
                zzn(zzfqVar);
            }
            zZzh4 = zzfqVar.zzh();
            if (zZzh4) {
                zzn(zzfqVar);
            }
            if (zZzh3) {
                zzfqVar.zze();
            } else {
                zzfqVar.zze();
            }
            zzfqVar.zze();
            if (zzfqVar.zzh()) {
                zzfqVar.zze();
                zzfqVar.zzc();
                zzfqVar.zzc();
                zzfqVar.zzc();
                zzfqVar.zzc();
                int iZzc113 = zzfqVar.zzc();
                zzfqVar.zzc();
                i17 = iZzc113;
            } else {
                i17 = i15;
            }
            i19 = i16;
            f3 = f4;
        } else {
            i17 = i15;
            f3 = 1.0f;
            i18 = -1;
            i19 = -1;
            iZzb2 = -1;
        }
        return new zzfo(i14, iZza4, iZza5, iZzc5, iZzc16, i26, i27, f3, iZzc2, iZzc3, zZzh, zZzh2, iZzc6, iZzc7, iZzc4, z2, i18, i19, iZzb2, i17);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static String zzg(List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            byte[] bArr = (byte[]) list.get(i3);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                zzfzl zzfzlVar = new zzfzl();
                int i4 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i4 >= length2) {
                        break;
                    }
                    int iZza = zza(bArr, i4, length2, zArr);
                    if (iZza != length2) {
                        zzfzlVar.zzf(Integer.valueOf(iZza));
                    }
                    i4 = iZza + 3;
                }
                zzfzo zzfzoVarZzi = zzfzlVar.zzi();
                for (int i5 = 0; i5 < zzfzoVarZzi.size(); i5++) {
                    if (((Integer) zzfzoVarZzi.get(i5)).intValue() + 3 < length) {
                        zzfq zzfqVar = new zzfq(bArr, ((Integer) zzfzoVarZzi.get(i5)).intValue() + 3, length);
                        zzfd zzfdVarZzl = zzl(zzfqVar);
                        if (zzfdVarZzl.zza == 33 && zzfdVarZzl.zzb == 0) {
                            zzfqVar.zzf(4);
                            int iZza2 = zzfqVar.zza(3);
                            zzfqVar.zze();
                            zzfe zzfeVarZzm = zzm(zzfqVar, true, iZza2, null);
                            return zzdd.zzd(zzfeVarZzm.zza, zzfeVarZzm.zzb, zzfeVarZzm.zzc, zzfeVarZzm.zzd, zzfeVarZzm.zze, zzfeVarZzm.zzf);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static void zzh(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static boolean zzi(byte b3) {
        if (((b3 & 96) >> 5) != 0) {
            return true;
        }
        int i3 = b3 & Ascii.f52492US;
        return (i3 == 1 || i3 == 9 || i3 == 14) ? false : true;
    }

    private static int zzj(int i3, int i4, int i5, int i6) {
        return i3 - ((i4 == 1 ? 2 : 1) * (i5 + i6));
    }

    private static int zzk(int i3, int i4, int i5, int i6) {
        int i7 = 2;
        if (i4 != 1 && i4 != 2) {
            i7 = 1;
        }
        return i3 - (i7 * (i5 + i6));
    }

    private static zzfd zzl(zzfq zzfqVar) {
        zzfqVar.zze();
        return new zzfd(zzfqVar.zza(6), zzfqVar.zza(6), zzfqVar.zza(3) - 1);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[SYNTHETIC] */
    private static zzfe zzm(zzfq zzfqVar, boolean z2, int i3, @Nullable zzfe zzfeVar) {
        int[] iArr;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean zZzh;
        int iZza;
        int i7;
        int i8;
        int[] iArr2 = new int[6];
        if (!z2) {
            if (zzfeVar != null) {
                int i9 = zzfeVar.zza;
                zZzh = zzfeVar.zzb;
                iZza = zzfeVar.zzc;
                i7 = zzfeVar.zzd;
                iArr2 = zzfeVar.zze;
                i4 = i9;
            } else {
                iArr = iArr2;
                i4 = 0;
                z3 = false;
                i5 = 0;
                i6 = 0;
            }
            int iZza2 = zzfqVar.zza(8);
            i8 = 0;
            for (int i10 = 0; i10 < i3; i10++) {
                if (zzfqVar.zzh()) {
                    i8 += 88;
                }
                if (zzfqVar.zzh()) {
                    i8 += 8;
                }
            }
            zzfqVar.zzf(i8);
            if (i3 > 0) {
                int i11 = 8 - i3;
                zzfqVar.zzf(i11 + i11);
            }
            return new zzfe(i4, z3, i5, i6, iArr, iZza2);
        }
        int iZza3 = zzfqVar.zza(2);
        zZzh = zzfqVar.zzh();
        iZza = zzfqVar.zza(5);
        i7 = 0;
        for (int i12 = 0; i12 < 32; i12++) {
            if (zzfqVar.zzh()) {
                i7 |= 1 << i12;
            }
        }
        for (int i13 = 0; i13 < 6; i13++) {
            iArr2[i13] = zzfqVar.zza(8);
        }
        i4 = iZza3;
        iArr = iArr2;
        z3 = zZzh;
        i5 = iZza;
        i6 = i7;
        int iZza4 = zzfqVar.zza(8);
        i8 = 0;
        while (i10 < i3) {
            if (zzfqVar.zzh()) {
                i8 += 88;
            }
            if (zzfqVar.zzh()) {
                i8 += 8;
            }
        }
        zzfqVar.zzf(i8);
        if (i3 > 0) {
            int i14 = 8 - i3;
            zzfqVar.zzf(i14 + i14);
        }
        return new zzfe(i4, z3, i5, i6, iArr, iZza4);
    }

    private static void zzn(zzfq zzfqVar) {
        int iZzc = zzfqVar.zzc() + 1;
        zzfqVar.zzf(8);
        for (int i3 = 0; i3 < iZzc; i3++) {
            zzfqVar.zzc();
            zzfqVar.zzc();
            zzfqVar.zze();
        }
        zzfqVar.zzf(20);
    }
}
