package com.google.android.gms.internal.location;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes12.dex */
public final class zzbm {
    public static int zza(int i3, int i4, @NullableDecl String str) {
        String strZza;
        if (i3 >= 0 && i3 < i4) {
            return i3;
        }
        if (i3 < 0) {
            strZza = zzbn.zza("%s (%s) must not be negative", "index", Integer.valueOf(i3));
        } else {
            if (i4 < 0) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("negative size: ");
                sb.append(i4);
                throw new IllegalArgumentException(sb.toString());
            }
            strZza = zzbn.zza("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i3, int i4, @NullableDecl String str) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(zzd(i3, i4, "index"));
        }
        return i3;
    }

    public static void zzc(int i3, int i4, int i5) {
        String strZzd;
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            if (i3 < 0 || i3 > i5) {
                strZzd = zzd(i3, i5, "start index");
            } else {
                strZzd = (i4 < 0 || i4 > i5) ? zzd(i4, i5, "end index") : zzbn.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strZzd);
        }
    }

    private static String zzd(int i3, int i4, @NullableDecl String str) {
        if (i3 < 0) {
            return zzbn.zza("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return zzbn.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        StringBuilder sb = new StringBuilder(26);
        sb.append("negative size: ");
        sb.append(i4);
        throw new IllegalArgumentException(sb.toString());
    }
}
