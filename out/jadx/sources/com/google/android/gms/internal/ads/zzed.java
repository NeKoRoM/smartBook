package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
public final class zzed {
    private static final char[] zza = {'\r', '\n'};
    private static final char[] zzb = {'\n'};
    private static final zzfzt zzc = zzfzt.zzr(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    private byte[] zzd;
    private int zze;
    private int zzf;

    public zzed() {
        this.zzd = zzen.zzf;
    }

    public zzed(int i3) {
        this.zzd = new byte[i3];
        this.zzf = i3;
    }

    public zzed(byte[] bArr) {
        this.zzd = bArr;
        this.zzf = bArr.length;
    }

    public zzed(byte[] bArr, int i3) {
        this.zzd = bArr;
        this.zzf = i3;
    }

    private final char zzO(Charset charset, char[] cArr) {
        int iZzP = zzP(charset);
        if (iZzP != 0) {
            int i3 = iZzP >> 16;
            for (char c3 : cArr) {
                char c4 = (char) i3;
                if (c3 == c4) {
                    this.zze += (char) iZzP;
                    return c4;
                }
            }
        }
        return (char) 0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x004b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    private final int zzP(Charset charset) {
        byte bZza;
        int i3;
        int i4;
        char cZzb;
        int i5;
        int i6;
        int i7 = 1;
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) {
            int i8 = this.zzf;
            int i9 = this.zze;
            if (i8 - i9 > 0) {
                bZza = (byte) zzgco.zza(this.zzd[i9] & 255);
            } else {
                if (!charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                    i3 = this.zzf;
                    i4 = this.zze;
                    if (i3 - i4 >= 2) {
                        byte[] bArr = this.zzd;
                        cZzb = zzgco.zzb(bArr[i4], bArr[i4 + 1]);
                    } else {
                        if (charset.equals(StandardCharsets.UTF_16LE)) {
                            return 0;
                        }
                        i5 = this.zzf;
                        i6 = this.zze;
                        if (i5 - i6 >= 2) {
                            return 0;
                        }
                        byte[] bArr2 = this.zzd;
                        cZzb = zzgco.zzb(bArr2[i6 + 1], bArr2[i6]);
                    }
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        return 0;
                    }
                    i5 = this.zzf;
                    i6 = this.zze;
                    if (i5 - i6 >= 2) {
                        return 0;
                    }
                    byte[] bArr3 = this.zzd;
                    cZzb = zzgco.zzb(bArr3[i6 + 1], bArr3[i6]);
                }
                bZza = (byte) cZzb;
                i7 = 2;
            }
        } else {
            if (charset.equals(StandardCharsets.UTF_16)) {
                i3 = this.zzf;
                i4 = this.zze;
                if (i3 - i4 >= 2) {
                    byte[] bArr4 = this.zzd;
                    cZzb = zzgco.zzb(bArr4[i4], bArr4[i4 + 1]);
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        return 0;
                    }
                    i5 = this.zzf;
                    i6 = this.zze;
                    if (i5 - i6 >= 2) {
                        return 0;
                    }
                    byte[] bArr5 = this.zzd;
                    cZzb = zzgco.zzb(bArr5[i6 + 1], bArr5[i6]);
                }
            } else {
                i3 = this.zzf;
                i4 = this.zze;
                if (i3 - i4 >= 2) {
                    byte[] bArr6 = this.zzd;
                    cZzb = zzgco.zzb(bArr6[i4], bArr6[i4 + 1]);
                } else {
                    if (charset.equals(StandardCharsets.UTF_16LE)) {
                        return 0;
                    }
                    i5 = this.zzf;
                    i6 = this.zze;
                    if (i5 - i6 >= 2) {
                        return 0;
                    }
                    byte[] bArr7 = this.zzd;
                    cZzb = zzgco.zzb(bArr7[i6 + 1], bArr7[i6]);
                }
            }
            bZza = (byte) cZzb;
            i7 = 2;
        }
        return (zzgco.zza(bZza) << 16) + i7;
    }

    public final String zzA(int i3) {
        if (i3 == 0) {
            return "";
        }
        int i4 = this.zze;
        int i5 = (i4 + i3) - 1;
        String strZzC = zzen.zzC(this.zzd, i4, (i5 >= this.zzf || this.zzd[i5] != 0) ? i3 : i3 - 1);
        this.zze += i3;
        return strZzC;
    }

    public final String zzB(int i3, Charset charset) {
        byte[] bArr = this.zzd;
        int i4 = this.zze;
        String str = new String(bArr, i4, i3, charset);
        this.zze = i4 + i3;
        return str;
    }

    @Nullable
    public final Charset zzC() {
        int i3 = this.zzf;
        int i4 = this.zze;
        int i5 = i3 - i4;
        if (i5 >= 3) {
            byte[] bArr = this.zzd;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.zze = i4 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (i5 < 2) {
            return null;
        }
        byte[] bArr2 = this.zzd;
        byte b3 = bArr2[i4];
        if (b3 == -2) {
            if (bArr2[i4 + 1] != -1) {
                return null;
            }
            this.zze = i4 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b3 != -1 || bArr2[i4 + 1] != -2) {
            return null;
        }
        this.zze = i4 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final short zzD() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        this.zze = i3 + 2;
        return (short) (((bArr[i4] & 255) << 8) | i5);
    }

    public final short zzE() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        this.zze = i3 + 2;
        return (short) ((bArr[i4] & 255) | (i5 << 8));
    }

    public final void zzF(int i3) {
        byte[] bArr = this.zzd;
        if (i3 > bArr.length) {
            this.zzd = Arrays.copyOf(bArr, i3);
        }
    }

    public final void zzG(zzec zzecVar, int i3) {
        zzH(zzecVar.zza, 0, i3);
        zzecVar.zzl(0);
    }

    public final void zzH(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.zzd, this.zze, bArr, i3, i4);
        this.zze += i4;
    }

    public final void zzI(int i3) {
        byte[] bArr = this.zzd;
        if (bArr.length < i3) {
            bArr = new byte[i3];
        }
        zzJ(bArr, i3);
    }

    public final void zzJ(byte[] bArr, int i3) {
        this.zzd = bArr;
        this.zzf = i3;
        this.zze = 0;
    }

    public final void zzK(int i3) {
        boolean z2 = false;
        if (i3 >= 0 && i3 <= this.zzd.length) {
            z2 = true;
        }
        zzdb.zzd(z2);
        this.zzf = i3;
    }

    public final void zzL(int i3) {
        boolean z2 = false;
        if (i3 >= 0 && i3 <= this.zzf) {
            z2 = true;
        }
        zzdb.zzd(z2);
        this.zze = i3;
    }

    public final void zzM(int i3) {
        zzL(this.zze + i3);
    }

    public final byte[] zzN() {
        return this.zzd;
    }

    public final char zza(Charset charset) {
        zzdb.zze(zzc.contains(charset), "Unsupported charset: ".concat(String.valueOf(charset)));
        return (char) (zzP(charset) >> 16);
    }

    public final int zzb() {
        return this.zzf - this.zze;
    }

    public final int zzc() {
        return this.zzd.length;
    }

    public final int zzd() {
        return this.zze;
    }

    public final int zze() {
        return this.zzf;
    }

    public final int zzf() {
        return this.zzd[this.zze] & 255;
    }

    public final int zzg() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.zze = i6;
        int i7 = bArr[i4] & 255;
        int i8 = i3 + 3;
        this.zze = i8;
        int i9 = bArr[i6] & 255;
        this.zze = i3 + 4;
        return (bArr[i8] & 255) | (i5 << 24) | (i7 << 16) | (i9 << 8);
    }

    public final int zzh() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.zze = i6;
        int i7 = bArr[i4] & 255;
        this.zze = i3 + 3;
        return (bArr[i6] & 255) | ((i5 << 24) >> 8) | (i7 << 8);
    }

    public final int zzi() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.zze = i6;
        int i7 = bArr[i4] & 255;
        int i8 = i3 + 3;
        this.zze = i8;
        int i9 = bArr[i6] & 255;
        this.zze = i3 + 4;
        return ((bArr[i8] & 255) << 24) | (i7 << 8) | i5 | (i9 << 16);
    }

    public final int zzj() {
        int iZzi = zzi();
        if (iZzi >= 0) {
            return iZzi;
        }
        throw new IllegalStateException("Top bit not zero: " + iZzi);
    }

    public final int zzk() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        this.zze = i3 + 2;
        return ((bArr[i4] & 255) << 8) | i5;
    }

    public final int zzl() {
        return (zzm() << 21) | (zzm() << 14) | (zzm() << 7) | zzm();
    }

    public final int zzm() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        this.zze = i3 + 1;
        return bArr[i3] & 255;
    }

    public final int zzn() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        this.zze = i3 + 2;
        int i6 = bArr[i4] & 255;
        this.zze = i3 + 4;
        return i6 | (i5 << 8);
    }

    public final int zzo() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.zze = i6;
        int i7 = bArr[i4] & 255;
        this.zze = i3 + 3;
        return (bArr[i6] & 255) | (i5 << 16) | (i7 << 8);
    }

    public final int zzp() {
        int iZzg = zzg();
        if (iZzg >= 0) {
            return iZzg;
        }
        throw new IllegalStateException("Top bit not zero: " + iZzg);
    }

    public final int zzq() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        int i5 = bArr[i3] & 255;
        this.zze = i3 + 2;
        return (bArr[i4] & 255) | (i5 << 8);
    }

    public final long zzr() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        long j3 = bArr[i3];
        int i5 = i3 + 2;
        this.zze = i5;
        long j4 = bArr[i4];
        int i6 = i3 + 3;
        this.zze = i6;
        long j5 = bArr[i5];
        int i7 = i3 + 4;
        this.zze = i7;
        long j6 = bArr[i6];
        int i8 = i3 + 5;
        this.zze = i8;
        long j7 = bArr[i7];
        int i9 = i3 + 6;
        this.zze = i9;
        long j8 = bArr[i8];
        int i10 = i3 + 7;
        this.zze = i10;
        long j9 = bArr[i9];
        this.zze = i3 + 8;
        long j10 = j8 & 255;
        return ((((long) bArr[i10]) & 255) << 56) | ((j9 & 255) << 48) | ((j4 & 255) << 8) | (j3 & 255) | ((j5 & 255) << 16) | ((j6 & 255) << 24) | ((j7 & 255) << 32) | (j10 << 40);
    }

    public final long zzs() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        long j3 = bArr[i3];
        int i5 = i3 + 2;
        this.zze = i5;
        long j4 = bArr[i4];
        int i6 = i3 + 3;
        this.zze = i6;
        long j5 = bArr[i5];
        this.zze = i3 + 4;
        return ((((long) bArr[i6]) & 255) << 24) | (j3 & 255) | ((j4 & 255) << 8) | ((j5 & 255) << 16);
    }

    public final long zzt() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        long j3 = bArr[i3];
        int i5 = i3 + 2;
        this.zze = i5;
        long j4 = bArr[i4];
        int i6 = i3 + 3;
        this.zze = i6;
        long j5 = bArr[i5];
        int i7 = i3 + 4;
        this.zze = i7;
        long j6 = bArr[i6];
        int i8 = i3 + 5;
        this.zze = i8;
        long j7 = bArr[i7];
        int i9 = i3 + 6;
        this.zze = i9;
        long j8 = bArr[i8];
        int i10 = i3 + 7;
        this.zze = i10;
        long j9 = bArr[i9];
        this.zze = i3 + 8;
        return (((long) bArr[i10]) & 255) | ((j3 & 255) << 56) | ((j4 & 255) << 48) | ((j5 & 255) << 40) | ((j6 & 255) << 32) | ((j7 & 255) << 24) | ((j8 & 255) << 16) | ((j9 & 255) << 8);
    }

    public final long zzu() {
        byte[] bArr = this.zzd;
        int i3 = this.zze;
        int i4 = i3 + 1;
        this.zze = i4;
        long j3 = bArr[i3];
        int i5 = i3 + 2;
        this.zze = i5;
        long j4 = bArr[i4];
        int i6 = i3 + 3;
        this.zze = i6;
        long j5 = bArr[i5];
        this.zze = i3 + 4;
        return (((long) bArr[i6]) & 255) | ((j3 & 255) << 24) | ((j4 & 255) << 16) | ((j5 & 255) << 8);
    }

    public final long zzv() {
        long j3 = 0;
        for (int i3 = 0; i3 < 9; i3++) {
            if (this.zze == this.zzf) {
                throw new IllegalStateException("Attempting to read a byte over the limit.");
            }
            long jZzm = zzm();
            j3 |= (127 & jZzm) << (i3 * 7);
            if ((jZzm & 128) == 0) {
                break;
            }
        }
        return j3;
    }

    public final long zzw() {
        long jZzt = zzt();
        if (jZzt >= 0) {
            return jZzt;
        }
        throw new IllegalStateException("Top bit not zero: " + jZzt);
    }

    public final long zzx() {
        int i3;
        int i4;
        long j3 = this.zzd[this.zze];
        int i5 = 7;
        while (true) {
            i3 = 0;
            if (i5 < 0) {
                break;
            }
            int i6 = 1 << i5;
            if ((((long) i6) & j3) == 0) {
                if (i5 >= 6) {
                    if (i5 != 7) {
                        break;
                    }
                    i3 = 1;
                    break;
                }
                j3 &= (long) (i6 - 1);
                i3 = 7 - i5;
                break;
            }
            i5--;
        }
        if (i3 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j3);
        }
        for (i4 = 1; i4 < i3; i4++) {
            byte b3 = this.zzd[this.zze + i4];
            if ((b3 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j3);
            }
            j3 = (j3 << 6) | ((long) (b3 & Utf8.REPLACEMENT_BYTE));
        }
        this.zze += i3;
        return j3;
    }

    @Nullable
    public final String zzy(char c3) {
        int i3 = this.zzf;
        int i4 = this.zze;
        if (i3 - i4 == 0) {
            return null;
        }
        while (i4 < this.zzf && this.zzd[i4] != 0) {
            i4++;
        }
        byte[] bArr = this.zzd;
        int i5 = this.zze;
        String strZzC = zzen.zzC(bArr, i5, i4 - i5);
        this.zze = i4;
        if (i4 < this.zzf) {
            this.zze = i4 + 1;
        }
        return strZzC;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[SYNTHETIC] */
    @Nullable
    public final String zzz(Charset charset) {
        byte[] bArr;
        zzdb.zze(zzc.contains(charset), "Unsupported charset: ".concat(String.valueOf(charset)));
        if (this.zzf - this.zze == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            zzC();
        }
        int i3 = 1;
        if (!charset.equals(StandardCharsets.UTF_8) && !charset.equals(charset2)) {
            i3 = 2;
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                throw new IllegalArgumentException("Unsupported charset: ".concat(String.valueOf(charset)));
            }
        }
        int i4 = this.zze;
        while (true) {
            int i5 = this.zzf;
            if (i4 >= i5 - (i3 - 1)) {
                i4 = i5;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && zzen.zzL(this.zzd[i4])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.zzd;
                if (bArr2[i4] == 0 && zzen.zzL(bArr2[i4 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.zzd;
                    if (bArr[i4 + 1] == 0 && zzen.zzL(bArr[i4])) {
                        break;
                    }
                }
                i4 += i3;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.zzd;
                    if (bArr[i4 + 1] == 0) {
                        continue;
                    }
                }
                i4 += i3;
            }
        }
        String strZzB = zzB(i4 - this.zze, charset);
        if (this.zze != this.zzf && zzO(charset, zza) == '\r') {
            zzO(charset, zzb);
        }
        return strZzB;
    }
}
