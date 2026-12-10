package com.google.android.gms.internal.drive;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: loaded from: classes6.dex */
final class zzni extends zznh {
    zzni() {
    }

    @Override // com.google.android.gms.internal.drive.zznh
    final int zzb(int i3, byte[] bArr, int i4, int i5) {
        while (i4 < i5 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i5) {
            return 0;
        }
        while (i4 < i5) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 < 0) {
                if (b3 < -32) {
                    if (i6 >= i5) {
                        return b3;
                    }
                    if (b3 >= -62) {
                        i4 += 2;
                        if (bArr[i6] > -65) {
                        }
                    }
                    return -1;
                }
                if (b3 >= -16) {
                    if (i6 >= i5 - 2) {
                        return zznf.zzf(bArr, i6, i5);
                    }
                    int i7 = i4 + 2;
                    byte b4 = bArr[i6];
                    if (b4 <= -65 && (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) == 0) {
                        int i8 = i4 + 3;
                        if (bArr[i7] <= -65) {
                            i4 += 4;
                            if (bArr[i8] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i6 >= i5 - 1) {
                    return zznf.zzf(bArr, i6, i5);
                }
                int i9 = i4 + 2;
                byte b5 = bArr[i6];
                if (b5 <= -65 && ((b3 != -32 || b5 >= -96) && (b3 != -19 || b5 < -96))) {
                    i4 += 3;
                    if (bArr[i9] > -65) {
                    }
                }
                return -1;
            }
            i4 = i6;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.drive.zznh
    final int zzb(CharSequence charSequence, byte[] bArr, int i3, int i4) {
        int i5;
        int i6;
        char cCharAt;
        int length = charSequence.length();
        int i7 = i4 + i3;
        int i8 = 0;
        while (i8 < length && (i6 = i8 + i3) < i7 && (cCharAt = charSequence.charAt(i8)) < 128) {
            bArr[i6] = (byte) cCharAt;
            i8++;
        }
        if (i8 == length) {
            return i3 + length;
        }
        int i9 = i3 + i8;
        while (i8 < length) {
            char cCharAt2 = charSequence.charAt(i8);
            if (cCharAt2 < 128 && i9 < i7) {
                bArr[i9] = (byte) cCharAt2;
                i9++;
            } else if (cCharAt2 < 2048 && i9 <= i7 - 2) {
                int i10 = i9 + 1;
                bArr[i9] = (byte) ((cCharAt2 >>> 6) | 960);
                i9 += 2;
                bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i9 > i7 - 3) {
                    if (i9 > i7 - 4) {
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i5 = i8 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i5)))) {
                            throw new zznj(i8, length);
                        }
                        StringBuilder sb = new StringBuilder(37);
                        sb.append("Failed writing ");
                        sb.append(cCharAt2);
                        sb.append(" at index ");
                        sb.append(i9);
                        throw new ArrayIndexOutOfBoundsException(sb.toString());
                    }
                    int i11 = i8 + 1;
                    if (i11 != charSequence.length()) {
                        char cCharAt3 = charSequence.charAt(i11);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i9] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            bArr[i9 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i12 = i9 + 3;
                            bArr[i9 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i9 += 4;
                            bArr[i12] = (byte) ((codePoint & 63) | 128);
                            i8 = i11;
                        } else {
                            i8 = i11;
                        }
                    }
                    throw new zznj(i8 - 1, length);
                }
                bArr[i9] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i13 = i9 + 2;
                bArr[i9 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i9 += 3;
                bArr[i13] = (byte) ((cCharAt2 & '?') | 128);
            }
            i8++;
        }
        return i9;
    }

    @Override // com.google.android.gms.internal.drive.zznh
    final String zzg(byte[] bArr, int i3, int i4) throws zzkq {
        if ((i3 | i4 | ((bArr.length - i3) - i4)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i3), Integer.valueOf(i4)));
        }
        int i5 = i3 + i4;
        char[] cArr = new char[i4];
        int i6 = 0;
        while (i3 < i5) {
            byte b3 = bArr[i3];
            if (!zzng.zzd(b3)) {
                break;
            }
            i3++;
            zzng.zza(b3, cArr, i6);
            i6++;
        }
        int i7 = i6;
        while (i3 < i5) {
            int i8 = i3 + 1;
            byte b4 = bArr[i3];
            if (zzng.zzd(b4)) {
                int i9 = i7 + 1;
                zzng.zza(b4, cArr, i7);
                while (i8 < i5) {
                    byte b5 = bArr[i8];
                    if (!zzng.zzd(b5)) {
                        break;
                    }
                    i8++;
                    zzng.zza(b5, cArr, i9);
                    i9++;
                }
                i7 = i9;
                i3 = i8;
            } else if (zzng.zze(b4)) {
                if (i8 >= i5) {
                    throw zzkq.zzdn();
                }
                i3 += 2;
                zzng.zza(b4, bArr[i8], cArr, i7);
                i7++;
            } else if (zzng.zzf(b4)) {
                if (i8 >= i5 - 1) {
                    throw zzkq.zzdn();
                }
                int i10 = i3 + 2;
                i3 += 3;
                zzng.zza(b4, bArr[i8], bArr[i10], cArr, i7);
                i7++;
            } else {
                if (i8 >= i5 - 2) {
                    throw zzkq.zzdn();
                }
                byte b6 = bArr[i8];
                int i11 = i3 + 3;
                byte b7 = bArr[i3 + 2];
                i3 += 4;
                zzng.zza(b4, b6, b7, bArr[i11], cArr, i7);
                i7 += 2;
            }
        }
        return new String(cArr, 0, i7);
    }
}
