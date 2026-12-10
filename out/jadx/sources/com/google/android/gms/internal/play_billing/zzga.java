package com.google.android.gms.internal.play_billing;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
final class zzga {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    static int zza(byte[] bArr, int i3, zzfz zzfzVar) throws zzhr {
        int iZzh = zzh(bArr, i3, zzfzVar);
        int i4 = zzfzVar.zza;
        if (i4 < 0) {
            throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 > bArr.length - iZzh) {
            throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i4 == 0) {
            zzfzVar.zzc = zzgk.zzb;
            return iZzh;
        }
        zzfzVar.zzc = zzgk.zzj(bArr, iZzh, i4);
        return iZzh + i4;
    }

    static int zzb(byte[] bArr, int i3) {
        int i4 = bArr[i3] & 255;
        int i5 = bArr[i3 + 1] & 255;
        int i6 = bArr[i3 + 2] & 255;
        return ((bArr[i3 + 3] & 255) << 24) | (i5 << 8) | i4 | (i6 << 16);
    }

    static int zzc(zzix zzixVar, byte[] bArr, int i3, int i4, int i5, zzfz zzfzVar) throws IOException {
        Object objZze = zzixVar.zze();
        int iZzl = zzl(objZze, zzixVar, bArr, i3, i4, i5, zzfzVar);
        zzixVar.zzf(objZze);
        zzfzVar.zzc = objZze;
        return iZzl;
    }

    static int zzd(zzix zzixVar, byte[] bArr, int i3, int i4, zzfz zzfzVar) throws IOException {
        Object objZze = zzixVar.zze();
        int iZzm = zzm(objZze, zzixVar, bArr, i3, i4, zzfzVar);
        zzixVar.zzf(objZze);
        zzfzVar.zzc = objZze;
        return iZzm;
    }

    static int zze(zzix zzixVar, int i3, byte[] bArr, int i4, int i5, zzho zzhoVar, zzfz zzfzVar) throws IOException {
        int iZzd = zzd(zzixVar, bArr, i4, i5, zzfzVar);
        zzhoVar.add(zzfzVar.zzc);
        while (iZzd < i5) {
            int iZzh = zzh(bArr, iZzd, zzfzVar);
            if (i3 != zzfzVar.zza) {
                break;
            }
            iZzd = zzd(zzixVar, bArr, iZzh, i5, zzfzVar);
            zzhoVar.add(zzfzVar.zzc);
        }
        return iZzd;
    }

    static int zzf(byte[] bArr, int i3, zzho zzhoVar, zzfz zzfzVar) throws IOException {
        zzhl zzhlVar = (zzhl) zzhoVar;
        int iZzh = zzh(bArr, i3, zzfzVar);
        int i4 = zzfzVar.zza + iZzh;
        while (iZzh < i4) {
            iZzh = zzh(bArr, iZzh, zzfzVar);
            zzhlVar.zzg(zzfzVar.zza);
        }
        if (iZzh == i4) {
            return iZzh;
        }
        throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static int zzg(int i3, byte[] bArr, int i4, int i5, zzjk zzjkVar, zzfz zzfzVar) throws zzhr {
        if ((i3 >>> 3) == 0) {
            throw new zzhr("Protocol message contained an invalid tag (zero).");
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            int iZzk = zzk(bArr, i4, zzfzVar);
            zzjkVar.zzj(i3, Long.valueOf(zzfzVar.zzb));
            return iZzk;
        }
        if (i6 == 1) {
            zzjkVar.zzj(i3, Long.valueOf(zzn(bArr, i4)));
            return i4 + 8;
        }
        if (i6 == 2) {
            int iZzh = zzh(bArr, i4, zzfzVar);
            int i7 = zzfzVar.zza;
            if (i7 < 0) {
                throw new zzhr("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i7 > bArr.length - iZzh) {
                throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i7 == 0) {
                zzjkVar.zzj(i3, zzgk.zzb);
            } else {
                zzjkVar.zzj(i3, zzgk.zzj(bArr, iZzh, i7));
            }
            return iZzh + i7;
        }
        if (i6 != 3) {
            if (i6 != 5) {
                throw new zzhr("Protocol message contained an invalid tag (zero).");
            }
            zzjkVar.zzj(i3, Integer.valueOf(zzb(bArr, i4)));
            return i4 + 4;
        }
        int i8 = (i3 & (-8)) | 4;
        zzjk zzjkVarZzf = zzjk.zzf();
        int i9 = zzfzVar.zze + 1;
        zzfzVar.zze = i9;
        zzo(i9);
        int i10 = 0;
        while (i4 < i5) {
            int iZzh2 = zzh(bArr, i4, zzfzVar);
            i10 = zzfzVar.zza;
            if (i10 == i8) {
                i4 = iZzh2;
                break;
            }
            i4 = zzg(i10, bArr, iZzh2, i5, zzjkVarZzf, zzfzVar);
        }
        zzfzVar.zze--;
        if (i4 > i5 || i10 != i8) {
            throw new zzhr("Failed to parse the message.");
        }
        zzjkVar.zzj(i3, zzjkVarZzf);
        return i4;
    }

    static int zzh(byte[] bArr, int i3, zzfz zzfzVar) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return zzi(b3, bArr, i4, zzfzVar);
        }
        zzfzVar.zza = b3;
        return i4;
    }

    static int zzi(int i3, byte[] bArr, int i4, zzfz zzfzVar) {
        byte b3 = bArr[i4];
        int i5 = i4 + 1;
        int i6 = i3 & 127;
        if (b3 >= 0) {
            zzfzVar.zza = i6 | (b3 << 7);
            return i5;
        }
        int i7 = i6 | ((b3 & Ascii.DEL) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i5];
        if (b4 >= 0) {
            zzfzVar.zza = i7 | (b4 << Ascii.f52490SO);
            return i8;
        }
        int i9 = i7 | ((b4 & Ascii.DEL) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            zzfzVar.zza = i9 | (b5 << Ascii.NAK);
            return i10;
        }
        int i11 = i9 | ((b5 & Ascii.DEL) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            zzfzVar.zza = i11 | (b6 << Ascii.f52483FS);
            return i12;
        }
        int i13 = i11 | ((b6 & Ascii.DEL) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                zzfzVar.zza = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    static int zzj(int i3, byte[] bArr, int i4, int i5, zzho zzhoVar, zzfz zzfzVar) {
        zzhl zzhlVar = (zzhl) zzhoVar;
        int iZzh = zzh(bArr, i4, zzfzVar);
        zzhlVar.zzg(zzfzVar.zza);
        while (iZzh < i5) {
            int iZzh2 = zzh(bArr, iZzh, zzfzVar);
            if (i3 != zzfzVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzfzVar);
            zzhlVar.zzg(zzfzVar.zza);
        }
        return iZzh;
    }

    static int zzk(byte[] bArr, int i3, zzfz zzfzVar) {
        long j3 = bArr[i3];
        int i4 = i3 + 1;
        if (j3 >= 0) {
            zzfzVar.zzb = j3;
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
        zzfzVar.zzb = j4;
        return i5;
    }

    static int zzl(Object obj, zzix zzixVar, byte[] bArr, int i3, int i4, int i5, zzfz zzfzVar) throws IOException {
        zzip zzipVar = (zzip) zzixVar;
        int i6 = zzfzVar.zze + 1;
        zzfzVar.zze = i6;
        zzo(i6);
        int iZzc = zzipVar.zzc(obj, bArr, i3, i4, i5, zzfzVar);
        zzfzVar.zze--;
        zzfzVar.zzc = obj;
        return iZzc;
    }

    static int zzm(Object obj, zzix zzixVar, byte[] bArr, int i3, int i4, zzfz zzfzVar) throws IOException {
        int iZzi = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iZzi = zzi(i5, bArr, iZzi, zzfzVar);
            i5 = zzfzVar.zza;
        }
        int i6 = iZzi;
        if (i5 < 0 || i5 > i4 - i6) {
            throw new zzhr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i7 = zzfzVar.zze + 1;
        zzfzVar.zze = i7;
        zzo(i7);
        int i8 = i5 + i6;
        zzixVar.zzh(obj, bArr, i6, i8, zzfzVar);
        zzfzVar.zze--;
        zzfzVar.zzc = obj;
        return i8;
    }

    static long zzn(byte[] bArr, int i3) {
        return (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48) | ((((long) bArr[i3 + 7]) & 255) << 56);
    }

    private static void zzo(int i3) throws zzhr {
        if (i3 >= zzb) {
            throw new zzhr("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
