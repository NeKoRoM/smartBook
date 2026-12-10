package com.google.android.gms.internal.mlkit_language_id_bundled;

/* JADX INFO: loaded from: classes2.dex */
public final class zbc {
    public static int zba(int i3, int i4, String str) {
        String strZba;
        if (i3 >= 0 && i3 < i4) {
            return i3;
        }
        if (i3 < 0) {
            strZba = zbd.zba("%s (%s) must not be negative", "index", Integer.valueOf(i3));
        } else {
            if (i4 < 0) {
                throw new IllegalArgumentException("negative size: " + i4);
            }
            strZba = zbd.zba("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IndexOutOfBoundsException(strZba);
    }

    public static int zbb(int i3, int i4, String str) {
        if (i3 < 0 || i3 > i4) {
            throw new IndexOutOfBoundsException(zbd(i3, i4, "index"));
        }
        return i3;
    }

    public static void zbc(int i3, int i4, int i5) {
        String strZbd;
        if (i3 < 0 || i4 < i3 || i4 > i5) {
            if (i3 < 0 || i3 > i5) {
                strZbd = zbd(i3, i5, "start index");
            } else {
                strZbd = (i4 < 0 || i4 > i5) ? zbd(i4, i5, "end index") : zbd.zba("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strZbd);
        }
    }

    private static String zbd(int i3, int i4, String str) {
        if (i3 < 0) {
            return zbd.zba("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return zbd.zba("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException("negative size: " + i4);
    }
}
