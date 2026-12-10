package com.google.android.gms.internal.drive;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
final class zziy {
    static int zza(int i3, byte[] bArr, int i4, int i5, zziz zzizVar) throws zzkq {
        if ((i3 >>> 3) == 0) {
            throw zzkq.zzdk();
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            return zzb(bArr, i4, zzizVar);
        }
        if (i6 == 1) {
            return i4 + 8;
        }
        if (i6 == 2) {
            return zza(bArr, i4, zzizVar) + zzizVar.zznk;
        }
        if (i6 != 3) {
            if (i6 == 5) {
                return i4 + 4;
            }
            throw zzkq.zzdk();
        }
        int i7 = (i3 & (-8)) | 4;
        int i8 = 0;
        while (i4 < i5) {
            i4 = zza(bArr, i4, zzizVar);
            i8 = zzizVar.zznk;
            if (i8 == i7) {
                break;
            }
            i4 = zza(i8, bArr, i4, i5, zzizVar);
        }
        if (i4 > i5 || i8 != i7) {
            throw zzkq.zzdm();
        }
        return i4;
    }

    static int zza(int i3, byte[] bArr, int i4, int i5, zzkp<?> zzkpVar, zziz zzizVar) {
        zzkl zzklVar = (zzkl) zzkpVar;
        int iZza = zza(bArr, i4, zzizVar);
        zzklVar.zzam(zzizVar.zznk);
        while (iZza < i5) {
            int iZza2 = zza(bArr, iZza, zzizVar);
            if (i3 != zzizVar.zznk) {
                break;
            }
            iZza = zza(bArr, iZza2, zzizVar);
            zzklVar.zzam(zzizVar.zznk);
        }
        return iZza;
    }

    static int zza(int i3, byte[] bArr, int i4, int i5, zzmy zzmyVar, zziz zzizVar) throws zzkq {
        if ((i3 >>> 3) == 0) {
            throw zzkq.zzdk();
        }
        int i6 = i3 & 7;
        if (i6 == 0) {
            int iZzb = zzb(bArr, i4, zzizVar);
            zzmyVar.zzb(i3, Long.valueOf(zzizVar.zznl));
            return iZzb;
        }
        if (i6 == 1) {
            zzmyVar.zzb(i3, Long.valueOf(zzb(bArr, i4)));
            return i4 + 8;
        }
        if (i6 == 2) {
            int iZza = zza(bArr, i4, zzizVar);
            int i7 = zzizVar.zznk;
            if (i7 < 0) {
                throw zzkq.zzdj();
            }
            if (i7 > bArr.length - iZza) {
                throw zzkq.zzdi();
            }
            if (i7 == 0) {
                zzmyVar.zzb(i3, zzjc.zznq);
            } else {
                zzmyVar.zzb(i3, zzjc.zzb(bArr, iZza, i7));
            }
            return iZza + i7;
        }
        if (i6 != 3) {
            if (i6 != 5) {
                throw zzkq.zzdk();
            }
            zzmyVar.zzb(i3, Integer.valueOf(zza(bArr, i4)));
            return i4 + 4;
        }
        zzmy zzmyVarZzfb = zzmy.zzfb();
        int i8 = (i3 & (-8)) | 4;
        int i9 = 0;
        while (i4 < i5) {
            int iZza2 = zza(bArr, i4, zzizVar);
            int i10 = zzizVar.zznk;
            i9 = i10;
            if (i10 == i8) {
                i4 = iZza2;
                break;
            }
            int iZza3 = zza(i9, bArr, iZza2, i5, zzmyVarZzfb, zzizVar);
            i9 = i10;
            i4 = iZza3;
        }
        if (i4 > i5 || i9 != i8) {
            throw zzkq.zzdm();
        }
        zzmyVar.zzb(i3, zzmyVarZzfb);
        return i4;
    }

    static int zza(int i3, byte[] bArr, int i4, zziz zzizVar) {
        int i5 = i3 & 127;
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            zzizVar.zznk = i5 | (b3 << 7);
            return i6;
        }
        int i7 = i5 | ((b3 & Ascii.DEL) << 7);
        int i8 = i4 + 2;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            zzizVar.zznk = i7 | (b4 << Ascii.f52490SO);
            return i8;
        }
        int i9 = i7 | ((b4 & Ascii.DEL) << 14);
        int i10 = i4 + 3;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            zzizVar.zznk = i9 | (b5 << Ascii.NAK);
            return i10;
        }
        int i11 = i9 | ((b5 & Ascii.DEL) << 21);
        int i12 = i4 + 4;
        byte b6 = bArr[i10];
        if (b6 >= 0) {
            zzizVar.zznk = i11 | (b6 << Ascii.f52483FS);
            return i12;
        }
        int i13 = i11 | ((b6 & Ascii.DEL) << 28);
        while (true) {
            int i14 = i12 + 1;
            if (bArr[i12] >= 0) {
                zzizVar.zznk = i13;
                return i14;
            }
            i12 = i14;
        }
    }

    static int zza(zzmf<?> zzmfVar, int i3, byte[] bArr, int i4, int i5, zzkp<?> zzkpVar, zziz zzizVar) throws IOException {
        int iZza = zza(zzmfVar, bArr, i4, i5, zzizVar);
        zzkpVar.add(zzizVar.zznm);
        while (iZza < i5) {
            int iZza2 = zza(bArr, iZza, zzizVar);
            if (i3 != zzizVar.zznk) {
                break;
            }
            iZza = zza(zzmfVar, bArr, iZza2, i5, zzizVar);
            zzkpVar.add(zzizVar.zznm);
        }
        return iZza;
    }

    static int zza(zzmf zzmfVar, byte[] bArr, int i3, int i4, int i5, zziz zzizVar) throws IOException {
        zzlu zzluVar = (zzlu) zzmfVar;
        Object objNewInstance = zzluVar.newInstance();
        int iZza = zzluVar.zza(objNewInstance, bArr, i3, i4, i5, zzizVar);
        zzluVar.zzd(objNewInstance);
        zzizVar.zznm = objNewInstance;
        return iZza;
    }

    static int zza(zzmf zzmfVar, byte[] bArr, int i3, int i4, zziz zzizVar) throws IOException {
        int iZza = i3 + 1;
        int i5 = bArr[i3];
        if (i5 < 0) {
            iZza = zza(i5, bArr, iZza, zzizVar);
            i5 = zzizVar.zznk;
        }
        int i6 = iZza;
        if (i5 < 0 || i5 > i4 - i6) {
            throw zzkq.zzdi();
        }
        Object objNewInstance = zzmfVar.newInstance();
        int i7 = i5 + i6;
        zzmfVar.zza(objNewInstance, bArr, i6, i7, zzizVar);
        zzmfVar.zzd(objNewInstance);
        zzizVar.zznm = objNewInstance;
        return i7;
    }

    static int zza(byte[] bArr, int i3) {
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    static int zza(byte[] bArr, int i3, zziz zzizVar) {
        int i4 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 < 0) {
            return zza(b3, bArr, i4, zzizVar);
        }
        zzizVar.zznk = b3;
        return i4;
    }

    static int zza(byte[] bArr, int i3, zzkp<?> zzkpVar, zziz zzizVar) throws IOException {
        zzkl zzklVar = (zzkl) zzkpVar;
        int iZza = zza(bArr, i3, zzizVar);
        int i4 = zzizVar.zznk + iZza;
        while (iZza < i4) {
            iZza = zza(bArr, iZza, zzizVar);
            zzklVar.zzam(zzizVar.zznk);
        }
        if (iZza == i4) {
            return iZza;
        }
        throw zzkq.zzdi();
    }

    static int zzb(byte[] bArr, int i3, zziz zzizVar) {
        int i4 = i3 + 1;
        long j3 = bArr[i3];
        if (j3 >= 0) {
            zzizVar.zznl = j3;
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
        zzizVar.zznl = j4;
        return i5;
    }

    static long zzb(byte[] bArr, int i3) {
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }

    static double zzc(byte[] bArr, int i3) {
        return Double.longBitsToDouble(zzb(bArr, i3));
    }

    static int zzc(byte[] bArr, int i3, zziz zzizVar) throws zzkq {
        int iZza = zza(bArr, i3, zzizVar);
        int i4 = zzizVar.zznk;
        if (i4 < 0) {
            throw zzkq.zzdj();
        }
        if (i4 == 0) {
            zzizVar.zznm = "";
            return iZza;
        }
        zzizVar.zznm = new String(bArr, iZza, i4, zzkm.UTF_8);
        return iZza + i4;
    }

    static float zzd(byte[] bArr, int i3) {
        return Float.intBitsToFloat(zza(bArr, i3));
    }

    static int zzd(byte[] bArr, int i3, zziz zzizVar) throws zzkq {
        int iZza = zza(bArr, i3, zzizVar);
        int i4 = zzizVar.zznk;
        if (i4 < 0) {
            throw zzkq.zzdj();
        }
        if (i4 == 0) {
            zzizVar.zznm = "";
            return iZza;
        }
        zzizVar.zznm = zznf.zzg(bArr, iZza, i4);
        return iZza + i4;
    }

    static int zze(byte[] bArr, int i3, zziz zzizVar) throws zzkq {
        int iZza = zza(bArr, i3, zzizVar);
        int i4 = zzizVar.zznk;
        if (i4 < 0) {
            throw zzkq.zzdj();
        }
        if (i4 > bArr.length - iZza) {
            throw zzkq.zzdi();
        }
        if (i4 == 0) {
            zzizVar.zznm = zzjc.zznq;
            return iZza;
        }
        zzizVar.zznm = zzjc.zzb(bArr, iZza, i4);
        return iZza + i4;
    }
}
