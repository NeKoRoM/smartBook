package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacn {
    public final String zza;

    private zzacn(int i3, int i4, String str) {
        this.zza = str;
    }

    @Nullable
    public static zzacn zza(zzed zzedVar) {
        String str;
        zzedVar.zzM(2);
        int iZzm = zzedVar.zzm();
        int i3 = iZzm >> 1;
        int i4 = iZzm & 1;
        int iZzm2 = zzedVar.zzm() >> 3;
        if (i3 == 4 || i3 == 5 || i3 == 7) {
            str = "dvhe";
        } else if (i3 == 8) {
            str = "hev1";
        } else {
            if (i3 != 9) {
                return null;
            }
            str = "avc3";
        }
        int i5 = iZzm2 | (i4 << 5);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i3);
        sb.append(i5 >= 10 ? "." : ".0");
        sb.append(i5);
        return new zzacn(i3, i5, sb.toString());
    }
}
