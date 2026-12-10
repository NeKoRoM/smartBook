package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes7.dex */
final class zznf {
    private static final zznh zzwt;

    static {
        zzwt = (zznd.zzfd() && zznd.zzfe() && !zzix.zzbr()) ? new zznk() : new zzni();
    }

    static int zza(CharSequence charSequence) {
        int length = charSequence.length();
        int i3 = 0;
        int i4 = 0;
        while (i4 < length && charSequence.charAt(i4) < 128) {
            i4++;
        }
        int i5 = length;
        while (i4 < length) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt >= 2048) {
                int length2 = charSequence.length();
                while (i4 < length2) {
                    char cCharAt2 = charSequence.charAt(i4);
                    if (cCharAt2 < 2048) {
                        i3 += (127 - cCharAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i4) < 65536) {
                                throw new zznj(i4, length2);
                            }
                            i4++;
                        }
                    }
                    i4++;
                }
                i5 += i3;
                break;
            }
            i5 += (127 - cCharAt) >>> 31;
            i4++;
        }
        if (i5 >= length) {
            return i5;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(((long) i5) + 4294967296L);
        throw new IllegalArgumentException(sb.toString());
    }

    static int zza(CharSequence charSequence, byte[] bArr, int i3, int i4) {
        return zzwt.zzb(charSequence, bArr, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzay(int i3) {
        if (i3 > -12) {
            return -1;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzc(int i3, int i4, int i5) {
        if (i3 > -12 || i4 > -65 || i5 > -65) {
            return -1;
        }
        return (i3 ^ (i4 << 8)) ^ (i5 << 16);
    }

    public static boolean zzd(byte[] bArr) {
        return zzwt.zze(bArr, 0, bArr.length);
    }

    public static boolean zze(byte[] bArr, int i3, int i4) {
        return zzwt.zze(bArr, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzf(byte[] bArr, int i3, int i4) {
        byte b3 = bArr[i3 - 1];
        int i5 = i4 - i3;
        if (i5 == 0) {
            return zzay(b3);
        }
        if (i5 == 1) {
            return zzr(b3, bArr[i3]);
        }
        if (i5 == 2) {
            return zzc(b3, bArr[i3], bArr[i3 + 1]);
        }
        throw new AssertionError();
    }

    static String zzg(byte[] bArr, int i3, int i4) throws zzkq {
        return zzwt.zzg(bArr, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzr(int i3, int i4) {
        if (i3 > -12 || i4 > -65) {
            return -1;
        }
        return i3 ^ (i4 << 8);
    }
}
