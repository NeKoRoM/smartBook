package com.google.android.gms.internal.fido;

/* JADX INFO: loaded from: classes6.dex */
public final class zzam {
    public static int zza(int i3, int i4, String str) {
        String strZza;
        if (i3 >= 0 && i3 < i4) {
            return i3;
        }
        if (i3 < 0) {
            strZza = zzan.zza("%s (%s) must not be negative", "index", Integer.valueOf(i3));
        } else {
            if (i4 < 0) {
                throw new IllegalArgumentException("negative size: " + i4);
            }
            strZza = zzan.zza("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IndexOutOfBoundsException(strZza);
    }

    public static int zzb(int i3, int i4, String str) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(zzf(i3, i4, "index"));
        }
        return i3;
    }

    public static void zzc(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    public static void zzd(boolean z2, String str, char c3) {
        if (!z2) {
            throw new IllegalArgumentException(zzan.zza(str, Character.valueOf(c3)));
        }
    }

    public static void zze(int i3, int i4, int i5) {
        String strZzf;
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            if (i3 < 0 || i3 > i5) {
                strZzf = zzf(i3, i5, "start index");
            } else {
                strZzf = (i4 < 0 || i4 > i5) ? zzf(i4, i5, "end index") : zzan.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strZzf);
        }
    }

    private static String zzf(int i3, int i4, String str) {
        if (i3 < 0) {
            return zzan.zza("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return zzan.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException("negative size: " + i4);
    }
}
