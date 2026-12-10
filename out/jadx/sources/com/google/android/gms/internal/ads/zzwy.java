package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class zzwy extends zzxa {
    protected zzwy(zzbw zzbwVar, int[] iArr, int i3, zzyr zzyrVar, long j3, long j4, long j5, int i4, int i5, float f3, float f4, List list, zzdc zzdcVar) {
        super(zzbwVar, iArr, 0);
        zzfzo.zzl(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* bridge */ /* synthetic */ zzfzo zzf(zzyc[] zzycVarArr) {
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        char c3 = 0;
        int i5 = 0;
        while (true) {
            i3 = 2;
            i4 = 1;
            if (i5 >= 2) {
                break;
            }
            zzyc zzycVar = zzycVarArr[i5];
            if (zzycVar == null || zzycVar.zzb.length <= 1) {
                arrayList.add(null);
            } else {
                zzfzl zzfzlVar = new zzfzl();
                zzfzlVar.zzf(new zzww(0L, 0L));
                arrayList.add(zzfzlVar);
            }
            i5++;
        }
        long[][] jArr = new long[2][];
        for (int i6 = 0; i6 < 2; i6++) {
            zzyc zzycVar2 = zzycVarArr[i6];
            if (zzycVar2 == null) {
                jArr[i6] = new long[0];
            } else {
                jArr[i6] = new long[zzycVar2.zzb.length];
                int i7 = 0;
                while (true) {
                    int[] iArr = zzycVar2.zzb;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    long j3 = zzycVar2.zza.zzb(iArr[i7]).zzj;
                    long[] jArr2 = jArr[i6];
                    if (j3 == -1) {
                        j3 = 0;
                    }
                    jArr2[i7] = j3;
                    i7++;
                }
                Arrays.sort(jArr[i6]);
            }
        }
        int[] iArr2 = new int[2];
        long[] jArr3 = new long[2];
        for (int i8 = 0; i8 < 2; i8++) {
            long[] jArr4 = jArr[i8];
            jArr3[i8] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        zzg(arrayList, jArr3);
        zzfzz zzfzzVarZza = zzgau.zzc(zzgaz.zzc()).zzb(2).zza();
        int i9 = 0;
        while (i9 < i3) {
            int length = jArr[i9].length;
            if (length > i4) {
                double[] dArr = new double[length];
                int i10 = 0;
                while (true) {
                    long[] jArr5 = jArr[i9];
                    double dLog = 0.0d;
                    if (i10 >= jArr5.length) {
                        break;
                    }
                    long j4 = jArr5[i10];
                    if (j4 != -1) {
                        dLog = Math.log(j4);
                    }
                    dArr[i10] = dLog;
                    i10++;
                }
                int i11 = length - 1;
                double d3 = dArr[i11] - dArr[c3];
                int i12 = 0;
                while (i12 < i11) {
                    double d4 = dArr[i12];
                    i12++;
                    zzfzzVarZza.zzq(Double.valueOf(d3 == 0.0d ? 1.0d : (((d4 + dArr[i12]) * 0.5d) - dArr[c3]) / d3), Integer.valueOf(i9));
                    c3 = 0;
                }
            }
            i9++;
            c3 = 0;
            i3 = 2;
            i4 = 1;
        }
        zzfzo zzfzoVarZzl = zzfzo.zzl(zzfzzVarZza.zzr());
        for (int i13 = 0; i13 < zzfzoVarZzl.size(); i13++) {
            int iIntValue = ((Integer) zzfzoVarZzl.get(i13)).intValue();
            int i14 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i14;
            jArr3[iIntValue] = jArr[iIntValue][i14];
            zzg(arrayList, jArr3);
        }
        for (int i15 = 0; i15 < 2; i15++) {
            if (arrayList.get(i15) != null) {
                long j5 = jArr3[i15];
                jArr3[i15] = j5 + j5;
            }
        }
        zzg(arrayList, jArr3);
        zzfzl zzfzlVar2 = new zzfzl();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            zzfzl zzfzlVar3 = (zzfzl) arrayList.get(i16);
            zzfzlVar2.zzf(zzfzlVar3 == null ? zzfzo.zzn() : zzfzlVar3.zzi());
        }
        return zzfzlVar2.zzi();
    }

    private static void zzg(List list, long[] jArr) {
        long j3 = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            j3 += jArr[i3];
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            zzfzl zzfzlVar = (zzfzl) list.get(i4);
            if (zzfzlVar != null) {
                zzfzlVar.zzf(new zzww(j3, jArr[i4]));
            }
        }
    }
}
