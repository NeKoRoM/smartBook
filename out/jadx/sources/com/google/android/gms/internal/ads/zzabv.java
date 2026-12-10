package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class zzabv {
    public final List zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final int zzj;
    public final float zzk;

    @Nullable
    public final String zzl;

    private zzabv(List list, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f3, @Nullable String str) {
        this.zza = list;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
        this.zzg = i8;
        this.zzh = i9;
        this.zzi = i10;
        this.zzj = i11;
        this.zzk = f3;
        this.zzl = str;
    }

    public static zzabv zza(zzed zzedVar) throws zzbh {
        String strZzc;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f3;
        try {
            zzedVar.zzM(4);
            int iZzm = zzedVar.zzm() & 3;
            int i11 = iZzm + 1;
            if (i11 == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iZzm2 = zzedVar.zzm() & 31;
            for (int i12 = 0; i12 < iZzm2; i12++) {
                arrayList.add(zzb(zzedVar));
            }
            int iZzm3 = zzedVar.zzm();
            for (int i13 = 0; i13 < iZzm3; i13++) {
                arrayList.add(zzb(zzedVar));
            }
            if (iZzm2 > 0) {
                zzfo zzfoVarZzf = zzfp.zzf((byte[]) arrayList.get(0), iZzm + 2, ((byte[]) arrayList.get(0)).length);
                int i14 = zzfoVarZzf.zze;
                int i15 = zzfoVarZzf.zzf;
                int i16 = zzfoVarZzf.zzh + 8;
                int i17 = zzfoVarZzf.zzi + 8;
                int i18 = zzfoVarZzf.zzj;
                int i19 = zzfoVarZzf.zzk;
                int i20 = zzfoVarZzf.zzl;
                int i21 = zzfoVarZzf.zzm;
                float f4 = zzfoVarZzf.zzg;
                strZzc = zzdd.zzc(zzfoVarZzf.zza, zzfoVarZzf.zzb, zzfoVarZzf.zzc);
                i9 = i20;
                i10 = i21;
                f3 = f4;
                i6 = i17;
                i7 = i18;
                i8 = i19;
                i3 = i14;
                i4 = i15;
                i5 = i16;
            } else {
                strZzc = null;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = -1;
                i8 = -1;
                i9 = -1;
                i10 = 16;
                f3 = 1.0f;
            }
            return new zzabv(arrayList, i11, i3, i4, i5, i6, i7, i8, i9, i10, f3, strZzc);
        } catch (ArrayIndexOutOfBoundsException e3) {
            throw zzbh.zza("Error parsing AVC config", e3);
        }
    }

    private static byte[] zzb(zzed zzedVar) {
        int iZzq = zzedVar.zzq();
        int iZzd = zzedVar.zzd();
        zzedVar.zzM(iZzq);
        return zzdd.zze(zzedVar.zzN(), iZzd, iZzq);
    }
}
