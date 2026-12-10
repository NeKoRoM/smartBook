package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
final class zzgxs extends zzgxv {
    private final InputStream zze;
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    /* synthetic */ zzgxs(InputStream inputStream, int i3, zzgxu zzgxuVar) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        byte[] bArr = zzgzk.zzb;
        this.zze = inputStream;
        this.zzf = new byte[4096];
        this.zzg = 0;
        this.zzi = 0;
        this.zzk = 0;
    }

    private final List zzI(int i3) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i3 > 0) {
            int iMin = Math.min(i3, 4096);
            byte[] bArr = new byte[iMin];
            int i4 = 0;
            while (i4 < iMin) {
                int i5 = this.zze.read(bArr, i4, iMin - i4);
                if (i5 == -1) {
                    throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzk += i5;
                i4 += i5;
            }
            i3 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    private final void zzJ() {
        int i3 = this.zzg + this.zzh;
        this.zzg = i3;
        int i4 = this.zzk + i3;
        int i5 = this.zzl;
        if (i4 <= i5) {
            this.zzh = 0;
            return;
        }
        int i6 = i4 - i5;
        this.zzh = i6;
        this.zzg = i3 - i6;
    }

    private final void zzK(int i3) throws IOException {
        if (zzL(i3)) {
            return;
        }
        if (i3 <= (Integer.MAX_VALUE - this.zzk) - this.zzi) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzgzm("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    private final boolean zzL(int i3) throws IOException {
        int i4 = this.zzi;
        int i5 = i4 + i3;
        int i6 = this.zzg;
        if (i5 <= i6) {
            throw new IllegalStateException("refillBuffer() called when " + i3 + " bytes were already available in buffer");
        }
        int i7 = this.zzk;
        if (i3 > (Integer.MAX_VALUE - i7) - i4 || i7 + i4 + i3 > this.zzl) {
            return false;
        }
        if (i4 > 0) {
            if (i6 > i4) {
                byte[] bArr = this.zzf;
                System.arraycopy(bArr, i4, bArr, 0, i6 - i4);
            }
            i7 = this.zzk + i4;
            this.zzk = i7;
            i6 = this.zzg - i4;
            this.zzg = i6;
            this.zzi = 0;
        }
        try {
            int i8 = this.zze.read(this.zzf, i6, Math.min(4096 - i6, (Integer.MAX_VALUE - i7) - i6));
            if (i8 == 0 || i8 < -1 || i8 > 4096) {
                throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#read(byte[]) returned invalid result: " + i8 + "\nThe InputStream implementation is buggy.");
            }
            if (i8 <= 0) {
                return false;
            }
            this.zzg += i8;
            zzJ();
            if (this.zzg >= i3) {
                return true;
            }
            return zzL(i3);
        } catch (zzgzm e3) {
            e3.zza();
            throw e3;
        }
    }

    private final byte[] zzM(int i3, boolean z2) throws IOException {
        byte[] bArrZzN = zzN(i3);
        if (bArrZzN != null) {
            return bArrZzN;
        }
        int i4 = this.zzi;
        int i5 = this.zzg;
        int i6 = i5 - i4;
        this.zzk += i5;
        this.zzi = 0;
        this.zzg = 0;
        List<byte[]> listZzI = zzI(i3 - i6);
        byte[] bArr = new byte[i3];
        System.arraycopy(this.zzf, i4, bArr, 0, i6);
        for (byte[] bArr2 : listZzI) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i6, length);
            i6 += length;
        }
        return bArr;
    }

    private final byte[] zzN(int i3) throws IOException {
        if (i3 == 0) {
            return zzgzk.zzb;
        }
        int i4 = this.zzk;
        int i5 = this.zzi;
        int i6 = i4 + i5 + i3;
        if ((-2147483647) + i6 > 0) {
            throw new zzgzm("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i7 = this.zzl;
        if (i6 > i7) {
            zzC((i7 - i4) - i5);
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i8 = this.zzg - i5;
        int i9 = i3 - i8;
        if (i9 >= 4096) {
            try {
                if (i9 > this.zze.available()) {
                    return null;
                }
            } catch (zzgzm e3) {
                e3.zza();
                throw e3;
            }
        }
        byte[] bArr = new byte[i3];
        System.arraycopy(this.zzf, this.zzi, bArr, 0, i8);
        this.zzk += this.zzg;
        this.zzi = 0;
        this.zzg = 0;
        while (i8 < i3) {
            try {
                int i10 = this.zze.read(bArr, i8, i3 - i8);
                if (i10 == -1) {
                    throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzk += i10;
                i8 += i10;
            } catch (zzgzm e4) {
                e4.zza();
                throw e4;
            }
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final boolean zzA() throws IOException {
        return this.zzi == this.zzg && !zzL(1);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final boolean zzB() throws IOException {
        return zzq() != 0;
    }

    public final void zzC(int i3) throws IOException {
        int i4 = this.zzg;
        int i5 = this.zzi;
        int i6 = i4 - i5;
        if (i3 <= i6 && i3 >= 0) {
            this.zzi = i5 + i3;
            return;
        }
        if (i3 < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i7 = this.zzk;
        int i8 = i7 + i5;
        int i9 = this.zzl;
        if (i8 + i3 > i9) {
            zzC((i9 - i7) - i5);
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzk = i8;
        this.zzg = 0;
        this.zzi = 0;
        while (i6 < i3) {
            try {
                long j3 = i3 - i6;
                try {
                    long jSkip = this.zze.skip(j3);
                    if (jSkip < 0 || jSkip > j3) {
                        throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i6 += (int) jSkip;
                    }
                } catch (zzgzm e3) {
                    e3.zza();
                    throw e3;
                }
            } catch (Throwable th) {
                this.zzk += i6;
                zzJ();
                throw th;
            }
        }
        this.zzk += i6;
        zzJ();
        if (i6 >= i3) {
            return;
        }
        int i10 = this.zzg;
        int i11 = i10 - this.zzi;
        this.zzi = i10;
        zzK(1);
        while (true) {
            int i12 = i3 - i11;
            int i13 = this.zzg;
            if (i12 <= i13) {
                this.zzi = i12;
                return;
            } else {
                i11 += i13;
                this.zzi = i13;
                zzK(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzp());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzc() {
        return this.zzk + this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzd(int i3) throws zzgzm {
        if (i3 < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i4 = i3 + this.zzk + this.zzi;
        if (i4 < 0) {
            throw new zzgzm("Failed to parse the message.");
        }
        int i5 = this.zzl;
        if (i4 > i5) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = i4;
        zzJ();
        return i5;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zze() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzf() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzg() throws IOException {
        return zzi();
    }

    public final int zzh() throws IOException {
        int i3 = this.zzi;
        if (this.zzg - i3 < 4) {
            zzK(4);
            i3 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i3 + 4;
        int i4 = bArr[i3] & 255;
        int i5 = bArr[i3 + 1] & 255;
        int i6 = bArr[i3 + 2] & 255;
        return ((bArr[i3 + 3] & 255) << 24) | (i5 << 8) | i4 | (i6 << 16);
    }

    public final int zzi() throws IOException {
        int i3;
        int i4 = this.zzi;
        int i5 = this.zzg;
        if (i5 != i4) {
            byte[] bArr = this.zzf;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.zzi = i6;
                return b3;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b3;
                if (i8 < 0) {
                    i3 = i8 ^ (-128);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                    if (i10 >= 0) {
                        i3 = i10 ^ 16256;
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                        if (i12 < 0) {
                            i3 = (-2080896) ^ i12;
                        } else {
                            i9 = i4 + 5;
                            byte b4 = bArr[i11];
                            int i13 = (i12 ^ (b4 << Ascii.f52483FS)) ^ 266354560;
                            if (b4 < 0) {
                                i11 = i4 + 6;
                                if (bArr[i9] < 0) {
                                    i9 = i4 + 7;
                                    if (bArr[i11] < 0) {
                                        i11 = i4 + 8;
                                        if (bArr[i9] < 0) {
                                            i9 = i4 + 9;
                                            if (bArr[i11] < 0) {
                                                int i14 = i4 + 10;
                                                if (bArr[i9] >= 0) {
                                                    i7 = i14;
                                                    i3 = i13;
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = i13;
                            }
                            i3 = i13;
                        }
                        i7 = i11;
                    }
                    i7 = i9;
                }
                this.zzi = i7;
                return i3;
            }
        }
        return (int) zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzj() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzk() throws IOException {
        return zzgxv.zzD(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzj = 0;
            return 0;
        }
        int iZzi = zzi();
        this.zzj = iZzi;
        if ((iZzi >>> 3) != 0) {
            return iZzi;
        }
        throw new zzgzm("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final int zzm() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzn() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzo() throws IOException {
        return zzq();
    }

    public final long zzp() throws IOException {
        int i3 = this.zzi;
        if (this.zzg - i3 < 8) {
            zzK(8);
            i3 = this.zzi;
        }
        byte[] bArr = this.zzf;
        this.zzi = i3 + 8;
        long j3 = bArr[i3];
        long j4 = (((long) bArr[i3 + 1]) & 255) << 8;
        long j5 = bArr[i3 + 2];
        long j6 = bArr[i3 + 3];
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (j3 & 255) | j4 | ((j5 & 255) << 16) | ((j6 & 255) << 24) | ((bArr[i3 + 4] & 255) << 32) | ((bArr[i3 + 5] & 255) << 40) | ((bArr[i3 + 6] & 255) << 48);
    }

    public final long zzq() throws IOException {
        long j3;
        long j4;
        int i3 = this.zzi;
        int i4 = this.zzg;
        if (i4 != i3) {
            byte[] bArr = this.zzf;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.zzi = i5;
                return b3;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b3;
                if (i7 < 0) {
                    j3 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << Ascii.f52490SO) ^ i7;
                    if (i9 >= 0) {
                        j3 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << Ascii.NAK);
                        if (i11 < 0) {
                            long j5 = (-2080896) ^ i11;
                            i6 = i10;
                            j3 = j5;
                        } else {
                            i8 = i3 + 5;
                            long j6 = (((long) bArr[i10]) << 28) ^ ((long) i11);
                            if (j6 >= 0) {
                                j3 = j6 ^ 266354560;
                            } else {
                                i6 = i3 + 6;
                                long j7 = (((long) bArr[i8]) << 35) ^ j6;
                                if (j7 < 0) {
                                    j4 = -34093383808L;
                                } else {
                                    int i12 = i3 + 7;
                                    long j8 = j7 ^ (((long) bArr[i6]) << 42);
                                    if (j8 >= 0) {
                                        j3 = j8 ^ 4363953127296L;
                                    } else {
                                        i6 = i3 + 8;
                                        j7 = j8 ^ (((long) bArr[i12]) << 49);
                                        if (j7 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i12 = i3 + 9;
                                            long j9 = (j7 ^ (((long) bArr[i6]) << 56)) ^ 71499008037633920L;
                                            if (j9 < 0) {
                                                i6 = i3 + 10;
                                                if (bArr[i12] >= 0) {
                                                    j3 = j9;
                                                }
                                            } else {
                                                j3 = j9;
                                            }
                                        }
                                    }
                                    i6 = i12;
                                }
                                j3 = j7 ^ j4;
                            }
                        }
                    }
                    i6 = i8;
                }
                this.zzi = i6;
                return j3;
            }
        }
        return zzr();
    }

    final long zzr() throws IOException {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            if (this.zzi == this.zzg) {
                zzK(1);
            }
            byte[] bArr = this.zzf;
            int i4 = this.zzi;
            this.zzi = i4 + 1;
            byte b3 = bArr[i4];
            j3 |= ((long) (b3 & Ascii.DEL)) << i3;
            if ((b3 & 128) == 0) {
                return j3;
            }
        }
        throw new zzgzm("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzs() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzt() throws IOException {
        return zzgxv.zzF(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final long zzu() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final zzgxp zzv() throws IOException {
        int iZzi = zzi();
        int i3 = this.zzg;
        int i4 = this.zzi;
        if (iZzi <= i3 - i4 && iZzi > 0) {
            zzgxp zzgxpVarZzv = zzgxp.zzv(this.zzf, i4, iZzi);
            this.zzi += iZzi;
            return zzgxpVarZzv;
        }
        if (iZzi == 0) {
            return zzgxp.zzb;
        }
        if (iZzi < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrZzN = zzN(iZzi);
        if (bArrZzN != null) {
            return zzgxp.zzv(bArrZzN, 0, bArrZzN.length);
        }
        int i5 = this.zzi;
        int i6 = this.zzg;
        int i7 = i6 - i5;
        this.zzk += i6;
        this.zzi = 0;
        this.zzg = 0;
        List<byte[]> listZzI = zzI(iZzi - i7);
        byte[] bArr = new byte[iZzi];
        System.arraycopy(this.zzf, i5, bArr, 0, i7);
        for (byte[] bArr2 : listZzI) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i7, length);
            i7 += length;
        }
        return new zzgxm(bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final String zzw() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0) {
            int i3 = this.zzg;
            int i4 = this.zzi;
            if (iZzi <= i3 - i4) {
                String str = new String(this.zzf, i4, iZzi, zzgzk.zza);
                this.zzi += iZzi;
                return str;
            }
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iZzi > this.zzg) {
            return new String(zzM(iZzi, false), zzgzk.zza);
        }
        zzK(iZzi);
        String str2 = new String(this.zzf, this.zzi, iZzi, zzgzk.zza);
        this.zzi += iZzi;
        return str2;
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final String zzx() throws IOException {
        byte[] bArrZzM;
        int iZzi = zzi();
        int i3 = this.zzi;
        int i4 = this.zzg;
        if (iZzi <= i4 - i3 && iZzi > 0) {
            bArrZzM = this.zzf;
            this.zzi = i3 + iZzi;
        } else {
            if (iZzi == 0) {
                return "";
            }
            if (iZzi < 0) {
                throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i3 = 0;
            if (iZzi <= i4) {
                zzK(iZzi);
                bArrZzM = this.zzf;
                this.zzi = iZzi;
            } else {
                bArrZzM = zzM(iZzi, false);
            }
        }
        return zzhbz.zzh(bArrZzM, i3, iZzi);
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final void zzy(int i3) throws zzgzm {
        if (this.zzj != i3) {
            throw new zzgzm("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgxv
    public final void zzz(int i3) {
        this.zzl = i3;
        zzJ();
    }
}
