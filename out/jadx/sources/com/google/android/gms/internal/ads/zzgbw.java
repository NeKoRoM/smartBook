package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
final class zzgbw {
    final int zza;
    final int zzb;
    final int zzc;
    final int zzd;
    private final String zze;
    private final char[] zzf;
    private final byte[] zzg;
    private final boolean[] zzh;
    private final boolean zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    zzgbw(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i3 = 0; i3 < cArr.length; i3++) {
            char c3 = cArr[i3];
            boolean z2 = true;
            zzfwq.zzg(c3 < 128, "Non-ASCII character: %s", c3);
            if (bArr[c3] != -1) {
                z2 = false;
            }
            zzfwq.zzg(z2, "Duplicate character: %s", c3);
            bArr[c3] = (byte) i3;
        }
        this(str, cArr, bArr, false);
    }

    private zzgbw(String str, char[] cArr, byte[] bArr, boolean z2) {
        this.zze = str;
        cArr.getClass();
        this.zzf = cArr;
        try {
            int length = cArr.length;
            int iZzc = zzgck.zzc(length, RoundingMode.UNNECESSARY);
            this.zzb = iZzc;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZzc);
            int i3 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzc = i3;
            this.zzd = iZzc >> iNumberOfTrailingZeros;
            this.zza = length - 1;
            this.zzg = bArr;
            boolean[] zArr = new boolean[i3];
            for (int i4 = 0; i4 < this.zzd; i4++) {
                zArr[zzgck.zzb(i4 * 8, this.zzb, RoundingMode.CEILING)] = true;
            }
            this.zzh = zArr;
            this.zzi = z2;
        } catch (ArithmeticException e3) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e3);
        }
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzgbw) {
            zzgbw zzgbwVar = (zzgbw) obj;
            if (this.zzi == zzgbwVar.zzi && Arrays.equals(this.zzf, zzgbwVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zzf) + (true != this.zzi ? 1237 : 1231);
    }

    public final String toString() {
        return this.zze;
    }

    final char zza(int i3) {
        return this.zzf[i3];
    }

    final int zzb(char c3) throws zzgbz {
        if (c3 > 127) {
            throw new zzgbz("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c3))));
        }
        byte b3 = this.zzg[c3];
        if (b3 != -1) {
            return b3;
        }
        if (c3 <= ' ' || c3 == 127) {
            throw new zzgbz("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c3))));
        }
        throw new zzgbz("Unrecognized character: " + c3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    final zzgbw zzc() {
        boolean z2;
        int i3 = 0;
        while (true) {
            char[] cArr = this.zzf;
            if (i3 >= cArr.length) {
                return this;
            }
            if (zzfwa.zze(cArr[i3])) {
                int i4 = 0;
                while (true) {
                    if (i4 >= cArr.length) {
                        z2 = false;
                        break;
                    }
                    if (zzfwa.zzd(cArr[i4])) {
                        z2 = true;
                        break;
                    }
                    i4++;
                }
                zzfwq.zzl(!z2, "Cannot call lowerCase() on a mixed-case alphabet");
                char[] cArr2 = new char[this.zzf.length];
                int i5 = 0;
                while (true) {
                    char[] cArr3 = this.zzf;
                    if (i5 >= cArr3.length) {
                        break;
                    }
                    char c3 = cArr3[i5];
                    if (zzfwa.zze(c3)) {
                        c3 ^= 32;
                    }
                    cArr2[i5] = (char) c3;
                    i5++;
                }
                zzgbw zzgbwVar = new zzgbw(this.zze.concat(".lowerCase()"), cArr2);
                if (!this.zzi || zzgbwVar.zzi) {
                    return zzgbwVar;
                }
                byte[] bArr = zzgbwVar.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                for (int i6 = 65; i6 <= 90; i6++) {
                    int i7 = i6 | 32;
                    byte[] bArr2 = zzgbwVar.zzg;
                    byte b3 = bArr2[i6];
                    byte b4 = bArr2[i7];
                    if (b3 == -1) {
                        bArrCopyOf[i6] = b4;
                    } else {
                        char c4 = (char) i6;
                        char c5 = (char) i7;
                        if (b4 != -1) {
                            throw new IllegalStateException(zzfxf.zzb("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                        }
                        bArrCopyOf[i7] = b3;
                    }
                }
                return new zzgbw(zzgbwVar.zze.concat(".ignoreCase()"), zzgbwVar.zzf, bArrCopyOf, true);
            }
            i3++;
        }
    }

    final boolean zzd(int i3) {
        return this.zzh[i3 % this.zzc];
    }

    public final boolean zze(char c3) {
        byte[] bArr = this.zzg;
        return bArr.length > 61 && bArr[61] != -1;
    }
}
