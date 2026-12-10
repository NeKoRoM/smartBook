package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes5.dex */
final class zzhbx extends zzhbw {
    zzhbx() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0080, code lost:
    
        if (r13[r14] <= (-65)) goto L11;
     */
    @Override // com.google.android.gms.internal.ads.zzhbw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zza(int i3, byte[] bArr, int i4, int i5) {
        int i6;
        int i7;
        if (i3 != 0) {
            if (i4 >= i5) {
                return i3;
            }
            byte b3 = (byte) i3;
            if (b3 < -32) {
                if (b3 >= -62) {
                    i7 = i4 + 1;
                }
                return -1;
            }
            int i8 = ~(i3 >> 8);
            if (b3 < -16) {
                byte b4 = (byte) i8;
                if (b4 == 0) {
                    int i9 = i4 + 1;
                    byte b5 = bArr[i4];
                    if (i9 >= i5) {
                        return zzhbz.zzj(b3, b5);
                    }
                    i4 = i9;
                    b4 = b5;
                }
                if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                    i7 = i4 + 1;
                }
                return -1;
            }
            byte b6 = (byte) i8;
            if (b6 == 0) {
                int i10 = i4 + 1;
                b6 = bArr[i4];
                if (i10 >= i5) {
                    return zzhbz.zzj(b3, b6);
                }
                i4 = i10;
                i6 = 0;
            } else {
                i6 = i3 >> 16;
            }
            if (i6 == 0) {
                int i11 = i4 + 1;
                byte b7 = bArr[i4];
                if (i11 >= i5) {
                    return zzhbz.zzk(b3, b6, b7);
                }
                i4 = i11;
                i6 = b7;
            }
            if (b6 <= -65 && (((b3 << Ascii.f52483FS) + (b6 + 112)) >> 30) == 0 && i6 <= -65) {
                i7 = i4 + 1;
            }
            return -1;
            i4 = i7;
        }
        while (i4 < i5 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i5) {
            return 0;
        }
        while (i4 < i5) {
            int i12 = i4 + 1;
            byte b8 = bArr[i4];
            if (b8 < 0) {
                if (b8 < -32) {
                    if (i12 >= i5) {
                        return b8;
                    }
                    if (b8 >= -62) {
                        i4 += 2;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                if (b8 >= -16) {
                    if (i12 >= i5 - 2) {
                        return zzhbz.zzc(bArr, i12, i5);
                    }
                    int i13 = i4 + 2;
                    byte b9 = bArr[i12];
                    if (b9 <= -65 && (((b8 << Ascii.f52483FS) + (b9 + 112)) >> 30) == 0) {
                        int i14 = i4 + 3;
                        if (bArr[i13] <= -65) {
                            i4 += 4;
                            if (bArr[i14] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i12 >= i5 - 1) {
                    return zzhbz.zzc(bArr, i12, i5);
                }
                int i15 = i4 + 2;
                byte b10 = bArr[i12];
                if (b10 <= -65 && ((b8 != -32 || b10 >= -96) && (b8 != -19 || b10 < -96))) {
                    i4 += 3;
                    if (bArr[i15] > -65) {
                    }
                }
                return -1;
            }
            i4 = i12;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzhbw
    final String zzb(byte[] bArr, int i3, int i4) throws zzgzm {
        int i5;
        int length = bArr.length;
        if ((((length - i3) - i4) | i3 | i4) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        int i6 = i3 + i4;
        char[] cArr = new char[i4];
        int i7 = 0;
        while (i3 < i6) {
            byte b3 = bArr[i3];
            if (!zzhbv.zzd(b3)) {
                break;
            }
            i3++;
            cArr[i7] = (char) b3;
            i7++;
        }
        int i8 = i7;
        while (i3 < i6) {
            int i9 = i3 + 1;
            byte b4 = bArr[i3];
            if (zzhbv.zzd(b4)) {
                cArr[i8] = (char) b4;
                i8++;
                i3 = i9;
                while (i3 < i6) {
                    byte b5 = bArr[i3];
                    if (!zzhbv.zzd(b5)) {
                        break;
                    }
                    i3++;
                    cArr[i8] = (char) b5;
                    i8++;
                }
            } else {
                if (zzhbv.zzf(b4)) {
                    if (i9 >= i6) {
                        throw new zzgzm("Protocol message had invalid UTF-8.");
                    }
                    i5 = i8 + 1;
                    i3 += 2;
                    zzhbv.zzc(b4, bArr[i9], cArr, i8);
                } else if (zzhbv.zze(b4)) {
                    if (i9 >= i6 - 1) {
                        throw new zzgzm("Protocol message had invalid UTF-8.");
                    }
                    i5 = i8 + 1;
                    int i10 = i3 + 2;
                    i3 += 3;
                    zzhbv.zzb(b4, bArr[i9], bArr[i10], cArr, i8);
                } else {
                    if (i9 >= i6 - 2) {
                        throw new zzgzm("Protocol message had invalid UTF-8.");
                    }
                    byte b6 = bArr[i9];
                    int i11 = i3 + 3;
                    byte b7 = bArr[i3 + 2];
                    i3 += 4;
                    zzhbv.zza(b4, b6, b7, bArr[i11], cArr, i8);
                    i8 += 2;
                }
                i8 = i5;
            }
        }
        return new String(cArr, 0, i8);
    }
}
