package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzyg extends zzyj {
    protected abstract Pair zzd(zzyf zzyfVar, int[][][] iArr, int[] iArr2, zzur zzurVar, zzbv zzbvVar) throws zzig;

    @Override // com.google.android.gms.internal.ads.zzyj
    public final zzyk zzo(zzlq[] zzlqVarArr, zzwr zzwrVar, zzur zzurVar, zzbv zzbvVar) throws zzig {
        boolean z2;
        int[] iArr;
        int[] iArr2 = new int[3];
        zzbw[][] zzbwVarArr = new zzbw[3][];
        int[][][] iArr3 = new int[3][][];
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = zzwrVar.zzb;
            zzbwVarArr[i3] = new zzbw[i4];
            iArr3[i3] = new int[i4][];
        }
        int i5 = 2;
        int[] iArr4 = new int[2];
        for (int i6 = 0; i6 < 2; i6++) {
            iArr4[i6] = zzlqVarArr[i6].zze();
        }
        int i7 = 0;
        while (i7 < zzwrVar.zzb) {
            zzbw zzbwVarZzb = zzwrVar.zzb(i7);
            int i8 = zzbwVarZzb.zzc;
            int i9 = 0;
            int i10 = 2;
            int i11 = 0;
            boolean z3 = true;
            while (i9 < i5) {
                zzlq zzlqVar = zzlqVarArr[i9];
                int iMax = 0;
                for (int i12 = 0; i12 < zzbwVarZzb.zza; i12++) {
                    iMax = Math.max(iMax, zzlqVar.zzY(zzbwVarZzb.zzb(i12)) & 7);
                }
                boolean z4 = iArr2[i9] == 0;
                if (iMax > i11) {
                    z3 = z4;
                    i10 = i9;
                    i11 = iMax;
                } else if (iMax == i11 && i8 == 5 && !z3 && z4) {
                    i10 = i9;
                    i11 = iMax;
                    z3 = true;
                }
                i9++;
                i5 = 2;
            }
            if (i10 == i5) {
                iArr = new int[zzbwVarZzb.zza];
            } else {
                zzlq zzlqVar2 = zzlqVarArr[i10];
                int[] iArr5 = new int[zzbwVarZzb.zza];
                for (int i13 = 0; i13 < zzbwVarZzb.zza; i13++) {
                    iArr5[i13] = zzlqVar2.zzY(zzbwVarZzb.zzb(i13));
                }
                iArr = iArr5;
            }
            int i14 = iArr2[i10];
            zzbwVarArr[i10][i14] = zzbwVarZzb;
            iArr3[i10][i14] = iArr;
            iArr2[i10] = i14 + 1;
            i7++;
            i5 = 2;
        }
        zzwr[] zzwrVarArr = new zzwr[2];
        String[] strArr = new String[2];
        int[] iArr6 = new int[2];
        int i15 = 0;
        for (int i16 = 2; i15 < i16; i16 = 2) {
            int i17 = iArr2[i15];
            zzwrVarArr[i15] = new zzwr((zzbw[]) zzen.zzO(zzbwVarArr[i15], i17));
            iArr3[i15] = (int[][]) zzen.zzO(iArr3[i15], i17);
            strArr[i15] = zzlqVarArr[i15].zzU();
            iArr6[i15] = zzlqVarArr[i15].zzb();
            i15++;
        }
        zzyf zzyfVar = new zzyf(strArr, iArr6, zzwrVarArr, iArr4, iArr3, new zzwr((zzbw[]) zzen.zzO(zzbwVarArr[2], iArr2[2])));
        Pair pairZzd = zzd(zzyfVar, iArr3, iArr4, zzurVar, zzbvVar);
        zzyh[] zzyhVarArr = (zzyh[]) pairZzd.second;
        List[] listArr = new List[zzyhVarArr.length];
        for (int i18 = 0; i18 < zzyhVarArr.length; i18++) {
            zzyh zzyhVar = zzyhVarArr[i18];
            listArr[i18] = zzyhVar != null ? zzfzo.zzo(zzyhVar) : zzfzo.zzn();
        }
        zzfzl zzfzlVar = new zzfzl();
        int i19 = 0;
        for (int i20 = 2; i19 < i20; i20 = 2) {
            zzwr zzwrVarZzd = zzyfVar.zzd(i19);
            List list = listArr[i19];
            for (int i21 = 0; i21 < zzwrVarZzd.zzb; i21++) {
                zzbw zzbwVarZzb2 = zzwrVarZzd.zzb(i21);
                boolean z5 = zzyfVar.zza(i19, i21, false) != 0;
                int i22 = zzbwVarZzb2.zza;
                int[] iArr7 = new int[i22];
                boolean[] zArr = new boolean[i22];
                for (int i23 = 0; i23 < zzbwVarZzb2.zza; i23++) {
                    iArr7[i23] = zzyfVar.zzb(i19, i21, i23) & 7;
                    int i24 = 0;
                    while (true) {
                        if (i24 >= list.size()) {
                            z2 = false;
                            break;
                        }
                        zzyh zzyhVar2 = (zzyh) list.get(i24);
                        if (zzyhVar2.zze().equals(zzbwVarZzb2) && zzyhVar2.zzb(i23) != -1) {
                            z2 = true;
                            break;
                        }
                        i24++;
                    }
                    zArr[i23] = z2;
                }
                zzfzlVar.zzf(new zzcc(zzbwVarZzb2, z5, iArr7, zArr));
            }
            i19++;
        }
        zzwr zzwrVarZze = zzyfVar.zze();
        for (int i25 = 0; i25 < zzwrVarZze.zzb; i25++) {
            zzbw zzbwVarZzb3 = zzwrVarZze.zzb(i25);
            int[] iArr8 = new int[zzbwVarZzb3.zza];
            Arrays.fill(iArr8, 0);
            zzfzlVar.zzf(new zzcc(zzbwVarZzb3, false, iArr8, new boolean[zzbwVarZzb3.zza]));
        }
        return new zzyk((zzlr[]) pairZzd.first, (zzyd[]) pairZzd.second, new zzcd(zzfzlVar.zzi()), zzyfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzyj
    public final void zzp(@Nullable Object obj) {
    }
}
