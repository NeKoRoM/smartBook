package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;
import okio.internal.Buffer;

/* JADX INFO: loaded from: classes5.dex */
public final class zzgcr extends zzgcs {
    static /* bridge */ /* synthetic */ int zza(int[] iArr, int i3, int i4, int i5) {
        while (i4 < i5) {
            if (iArr[i4] == i3) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public static int zzb(long j3) {
        int i3 = (int) j3;
        zzfwq.zzh(((long) i3) == j3, "Out of range: %s", j3);
        return i3;
    }

    public static int zzc(int i3, int i4, int i5) {
        zzfwq.zzi(true, "min (%s) must be less than or equal to max (%s)", i4, 1073741823);
        return Math.min(Math.max(i3, i4), 1073741823);
    }

    public static int zzd(byte[] bArr) {
        int length = bArr.length;
        zzfwq.zzi(length >= 4, "array too small: %s < %s", length, 4);
        return (bArr[3] & 255) | (bArr[0] << Ascii.CAN) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    public static int zze(long j3) {
        if (j3 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j3 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j3;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a  */
    @CheckForNull
    public static Integer zzf(String str, int i3) {
        Long lValueOf;
        str.getClass();
        if (!str.isEmpty()) {
            char cCharAt = str.charAt(0);
            int i4 = cCharAt == '-' ? 1 : 0;
            if (i4 != str.length()) {
                int i5 = i4 + 1;
                int iZza = zzgct.zza(str.charAt(i4));
                if (iZza >= 0 && iZza < 10) {
                    long j3 = -iZza;
                    while (true) {
                        if (i5 >= str.length()) {
                            if (cCharAt != '-') {
                                if (j3 != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j3);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j3);
                            break;
                        }
                        int i6 = i5 + 1;
                        int iZza2 = zzgct.zza(str.charAt(i5));
                        if (iZza2 >= 0 && iZza2 < 10 && j3 >= Buffer.OVERFLOW_ZONE) {
                            long j4 = j3 * 10;
                            long j5 = iZza2;
                            if (j4 >= Long.MIN_VALUE + j5) {
                                j3 = j4 - j5;
                                i5 = i6;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                break;
            }
            lValueOf = null;
            break;
        }
        lValueOf = null;
        break;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    public static List zzg(int... iArr) {
        int length = iArr.length;
        return length == 0 ? Collections.emptyList() : new zzgcq(iArr, 0, length);
    }

    public static int[] zzh(Collection collection) {
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            Object obj = array[i3];
            obj.getClass();
            iArr[i3] = ((Number) obj).intValue();
        }
        return iArr;
    }
}
