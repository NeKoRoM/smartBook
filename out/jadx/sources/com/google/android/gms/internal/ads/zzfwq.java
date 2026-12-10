package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes13.dex */
public final class zzfwq {
    public static int zza(int i3, int i4, String str) {
        String strZzb;
        if (i3 >= 0 && i3 < i4) {
            return i3;
        }
        if (i3 < 0) {
            strZzb = zzfxf.zzb("%s (%s) must not be negative", "index", Integer.valueOf(i3));
        } else {
            if (i4 < 0) {
                throw new IllegalArgumentException("negative size: " + i4);
            }
            strZzb = zzfxf.zzb("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IndexOutOfBoundsException(strZzb);
    }

    public static int zzb(int i3, int i4, String str) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(zzm(i3, i4, "index"));
        }
        return i3;
    }

    public static Object zzc(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    public static Object zzd(@CheckForNull Object obj, String str, @CheckForNull Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(zzfxf.zzb(str, obj2));
    }

    public static void zze(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    public static void zzf(boolean z2, @CheckForNull Object obj) {
        if (!z2) {
            throw new IllegalArgumentException((String) obj);
        }
    }

    public static void zzg(boolean z2, String str, char c3) {
        if (!z2) {
            throw new IllegalArgumentException(zzfxf.zzb(str, Character.valueOf(c3)));
        }
    }

    public static void zzh(boolean z2, String str, long j3) {
        if (!z2) {
            throw new IllegalArgumentException(zzfxf.zzb(str, Long.valueOf(j3)));
        }
    }

    public static void zzi(boolean z2, String str, int i3, int i4) {
        if (!z2) {
            throw new IllegalArgumentException(zzfxf.zzb(str, Integer.valueOf(i3), Integer.valueOf(i4)));
        }
    }

    public static void zzj(int i3, int i4, int i5) {
        String strZzm;
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            if (i3 < 0 || i3 > i5) {
                strZzm = zzm(i3, i5, "start index");
            } else {
                strZzm = (i4 < 0 || i4 > i5) ? zzm(i4, i5, "end index") : zzfxf.zzb("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strZzm);
        }
    }

    public static void zzk(boolean z2) {
        if (!z2) {
            throw new IllegalStateException();
        }
    }

    public static void zzl(boolean z2, @CheckForNull Object obj) {
        if (!z2) {
            throw new IllegalStateException((String) obj);
        }
    }

    private static String zzm(int i3, int i4, String str) {
        if (i3 < 0) {
            return zzfxf.zzb("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return zzfxf.zzb("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException("negative size: " + i4);
    }
}
