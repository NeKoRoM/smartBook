package com.google.android.gms.internal.mlkit_translate;

import java.math.RoundingMode;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes6.dex */
final class zzam {
    final int zza;
    final int zzb;
    final int zzc;
    private final String zzd;
    private final char[] zze;
    private final byte[] zzf;
    private final boolean[] zzg;
    private final boolean zzh;

    /* JADX WARN: Illegal instructions before constructor call */
    zzam(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i3 = 0; i3 < cArr.length; i3++) {
            char c3 = cArr[i3];
            boolean z2 = true;
            zzf.zzd(c3 < 128, "Non-ASCII character: %s", c3);
            if (bArr[c3] != -1) {
                z2 = false;
            }
            zzf.zzd(z2, "Duplicate character: %s", c3);
            bArr[c3] = (byte) i3;
        }
        this(str, cArr, bArr, false);
    }

    private zzam(String str, char[] cArr, byte[] bArr, boolean z2) {
        this.zzd = str;
        cArr.getClass();
        this.zze = cArr;
        try {
            int iZzb = zzbj.zzb(cArr.length, RoundingMode.UNNECESSARY);
            this.zza = iZzb;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iZzb);
            int i3 = 1 << (3 - iNumberOfTrailingZeros);
            this.zzb = i3;
            this.zzc = iZzb >> iNumberOfTrailingZeros;
            this.zzf = bArr;
            boolean[] zArr = new boolean[i3];
            for (int i4 = 0; i4 < this.zzc; i4++) {
                zArr[zzbj.zza(i4 * 8, this.zza, RoundingMode.CEILING)] = true;
            }
            this.zzg = zArr;
            this.zzh = false;
        } catch (ArithmeticException e3) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e3);
        }
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zzam) {
            zzam zzamVar = (zzam) obj;
            boolean z2 = zzamVar.zzh;
            if (Arrays.equals(this.zze, zzamVar.zze)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zze) + 1237;
    }

    public final String toString() {
        return this.zzd;
    }

    final char zza(int i3) {
        return this.zze[i3];
    }

    final int zzb(char c3) throws zzao {
        if (c3 > 127) {
            throw new zzao("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c3))));
        }
        byte b3 = this.zzf[c3];
        if (b3 != -1) {
            return b3;
        }
        if (c3 <= ' ' || c3 == 127) {
            throw new zzao("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c3))));
        }
        throw new zzao("Unrecognized character: " + c3);
    }

    final boolean zzc(int i3) {
        return this.zzg[i3 % this.zzb];
    }

    public final boolean zzd(char c3) {
        return this.zzf[61] != -1;
    }
}
