package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
final class zzgxe {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static int zza(byte[] bArr, int i3, zzgxd zzgxdVar) throws zzgzm {
        int iZzh = zzh(bArr, i3, zzgxdVar);
        int i4 = zzgxdVar.zza;
        if (i4 < 0) {
            throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 > bArr.length - iZzh) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i4 == 0) {
            zzgxdVar.zzc = zzgxp.zzb;
            return iZzh;
        }
        zzgxdVar.zzc = zzgxp.zzv(bArr, iZzh, i4);
        return iZzh + i4;
    }

    static int zzb(byte[] bArr, int i3) {
        int i4 = bArr[i3] & 255;
        int i5 = bArr[i3 + 1] & 255;
        int i6 = bArr[i3 + 2] & 255;
        return ((bArr[i3 + 3] & 255) << 24) | (i5 << 8) | i4 | (i6 << 16);
    }

    static int zzc(zzhbb zzhbbVar, byte[] bArr, int i3, int i4, int i5, zzgxd zzgxdVar) throws IOException {
        Object objZze = zzhbbVar.zze();
        int iZzl = zzl(objZze, zzhbbVar, bArr, i3, i4, i5, zzgxdVar);
        zzhbbVar.zzf(objZze);
        zzgxdVar.zzc = objZze;
        return iZzl;
    }

    static int zzd(zzhbb zzhbbVar, byte[] bArr, int i3, int i4, zzgxd zzgxdVar) throws IOException {
        Object objZze = zzhbbVar.zze();
        int iZzm = zzm(objZze, zzhbbVar, bArr, i3, i4, zzgxdVar);
        zzhbbVar.zzf(objZze);
        zzgxdVar.zzc = objZze;
        return iZzm;
    }

    static int zze(zzhbb zzhbbVar, int i3, byte[] bArr, int i4, int i5, zzgzj zzgzjVar, zzgxd zzgxdVar) throws IOException {
        int iZzd = zzd(zzhbbVar, bArr, i4, i5, zzgxdVar);
        zzgzjVar.add(zzgxdVar.zzc);
        while (iZzd < i5) {
            int iZzh = zzh(bArr, iZzd, zzgxdVar);
            if (i3 != zzgxdVar.zza) {
                break;
            }
            iZzd = zzd(zzhbbVar, bArr, iZzh, i5, zzgxdVar);
            zzgzjVar.add(zzgxdVar.zzc);
        }
        return iZzd;
    }

    static int zzf(byte[] bArr, int i3, zzgzj zzgzjVar, zzgxd zzgxdVar) throws IOException {
        zzgyy zzgyyVar = (zzgyy) zzgzjVar;
        int iZzh = zzh(bArr, i3, zzgxdVar);
        int i4 = zzgxdVar.zza + iZzh;
        while (iZzh < i4) {
            iZzh = zzh(bArr, iZzh, zzgxdVar);
            zzgyyVar.zzi(zzgxdVar.zza);
        }
        if (iZzh == i4) {
            return iZzh;
        }
        throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zzg(int i3, byte[] bArr, int i4, int i5, zzhbo zzhboVar, zzgxd zzgxdVar) throws zzgzm {
        if ((i3 >>> 3) == 0) {
            throw new zzgzm("Protocol message contained an invalid tag (zero).");
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            int iZzk = zzk(bArr, i4, zzgxdVar);
            zzhboVar.zzj(i3, Long.valueOf(zzgxdVar.zzb));
            return iZzk;
        }
        if (i6 == 1) {
            zzhboVar.zzj(i3, Long.valueOf(zzn(bArr, i4)));
            return i4 + 8;
        }
        if (i6 == 2) {
            int iZzh = zzh(bArr, i4, zzgxdVar);
            int i7 = zzgxdVar.zza;
            if (i7 < 0) {
                throw new zzgzm("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i7 > bArr.length - iZzh) {
                throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i7 == 0) {
                zzhboVar.zzj(i3, zzgxp.zzb);
            } else {
                zzhboVar.zzj(i3, zzgxp.zzv(bArr, iZzh, i7));
            }
            return iZzh + i7;
        }
        if (i6 != 3) {
            if (i6 != 5) {
                throw new zzgzm("Protocol message contained an invalid tag (zero).");
            }
            zzhboVar.zzj(i3, Integer.valueOf(zzb(bArr, i4)));
            return i4 + 4;
        }
        int i8 = (i3 & (-8)) | 4;
        zzhbo zzhboVarZzf = zzhbo.zzf();
        int i9 = zzgxdVar.zze + 1;
        zzgxdVar.zze = i9;
        zzo(i9);
        int i10 = 0;
        while (i4 < i5) {
            int iZzh2 = zzh(bArr, i4, zzgxdVar);
            i10 = zzgxdVar.zza;
            if (i10 == i8) {
                i4 = iZzh2;
                break;
            }
            i4 = zzg(i10, bArr, iZzh2, i5, zzhboVarZzf, zzgxdVar);
        }
        zzgxdVar.zze--;
        if (i4 > i5 || i10 != i8) {
            throw new zzgzm("Failed to parse the message.");
        }
        zzhboVar.zzj(i3, zzhboVarZzf);
        return i4;
    }

    static int zzh(byte[] bArr, int i3, zzgxd zzgxdVar) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return zzi(b3, bArr, i4, zzgxdVar);
        }
        zzgxdVar.zza = b3;
        return i4;
    }

    static int zzi(int i3, byte[] bArr, int i4, zzgxd zzgxdVar) {
        byte b3 = bArr[i4];
        int i5 = i4 + 1;
        int i6 = i3 & 127;
        if (b3 >= 0) {
            zzgxdVar.zza = i6 | (b3 << 7);
            return i5;
        }
        int i7 = i6 | ((b3 & Ascii.DEL) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i5];
        if (b4 >= 0) {
            zzgxdVar.zza = i7 | (b4 << Ascii.f52490SO);
            return i8;
        }
        int i9 = i7 | ((b4 & Ascii.DEL) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            zzgxdVar.zza = i9 | (b5 << Ascii.NAK);
            return i10;
        }
        int i11 = i9 | ((b5 & Ascii.DEL) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            zzgxdVar.zza = i11 | (b6 << Ascii.f52483FS);
            return i12;
        }
        int i13 = i11 | ((b6 & Ascii.DEL) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                zzgxdVar.zza = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    static int zzj(int i3, byte[] bArr, int i4, int i5, zzgzj zzgzjVar, zzgxd zzgxdVar) {
        zzgyy zzgyyVar = (zzgyy) zzgzjVar;
        int iZzh = zzh(bArr, i4, zzgxdVar);
        zzgyyVar.zzi(zzgxdVar.zza);
        while (iZzh < i5) {
            int iZzh2 = zzh(bArr, iZzh, zzgxdVar);
            if (i3 != zzgxdVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzgxdVar);
            zzgyyVar.zzi(zzgxdVar.zza);
        }
        return iZzh;
    }

    static int zzk(byte[] bArr, int i3, zzgxd zzgxdVar) {
        long j3 = bArr[i3];
        int i4 = i3 + 1;
        if (j3 >= 0) {
            zzgxdVar.zzb = j3;
            return i4;
        }
        int i5 = i3 + 2;
        byte b3 = bArr[i4];
        long j4 = (j3 & 127) | (((long) (b3 & Ascii.DEL)) << 7);
        int i6 = 7;
        while (b3 < 0) {
            int i7 = i5 + 1;
            byte b4 = bArr[i5];
            i6 += 7;
            j4 |= ((long) (b4 & Ascii.DEL)) << i6;
            b3 = b4;
            i5 = i7;
        }
        zzgxdVar.zzb = j4;
        return i5;
    }

    static int zzl(Object obj, zzhbb zzhbbVar, byte[] bArr, int i3, int i4, int i5, zzgxd zzgxdVar) throws IOException {
        zzhal zzhalVar = (zzhal) zzhbbVar;
        int i6 = zzgxdVar.zze + 1;
        zzgxdVar.zze = i6;
        zzo(i6);
        int iZzc = zzhalVar.zzc(obj, bArr, i3, i4, i5, zzgxdVar);
        zzgxdVar.zze--;
        zzgxdVar.zzc = obj;
        return iZzc;
    }

    static int zzm(Object obj, zzhbb zzhbbVar, byte[] bArr, int i3, int i4, zzgxd zzgxdVar) throws IOException {
        int iZzi = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iZzi = zzi(i5, bArr, iZzi, zzgxdVar);
            i5 = zzgxdVar.zza;
        }
        int i6 = iZzi;
        if (i5 < 0 || i5 > i4 - i6) {
            throw new zzgzm("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i7 = zzgxdVar.zze + 1;
        zzgxdVar.zze = i7;
        zzo(i7);
        int i8 = i5 + i6;
        zzhbbVar.zzi(obj, bArr, i6, i8, zzgxdVar);
        zzgxdVar.zze--;
        zzgxdVar.zzc = obj;
        return i8;
    }

    static long zzn(byte[] bArr, int i3) {
        return (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48) | ((((long) bArr[i3 + 7]) & 255) << 56);
    }

    private static void zzo(int i3) throws zzgzm {
        if (i3 >= zzb) {
            throw new zzgzm("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
