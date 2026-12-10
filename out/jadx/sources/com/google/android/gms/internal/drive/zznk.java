package com.google.android.gms.internal.drive;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: loaded from: classes.dex */
final class zznk extends zznh {
    zznk() {
    }

    private static int zza(byte[] bArr, int i3, long j3, int i4) {
        if (i4 == 0) {
            return zznf.zzay(i3);
        }
        if (i4 == 1) {
            return zznf.zzr(i3, zznd.zza(bArr, j3));
        }
        if (i4 == 2) {
            return zznf.zzc(i3, zznd.zza(bArr, j3), zznd.zza(bArr, j3 + 1));
        }
        throw new AssertionError();
    }

    @Override // com.google.android.gms.internal.drive.zznh
    final int zzb(int i3, byte[] bArr, int i4, int i5) {
        int i6;
        int i7 = 2;
        int i8 = 0;
        if ((i4 | i5 | (bArr.length - i5)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i5)));
        }
        long j3 = i4;
        int i9 = (int) (((long) i5) - j3);
        if (i9 >= 16) {
            long j4 = j3;
            i6 = 0;
            while (true) {
                if (i6 >= i9) {
                    i6 = i9;
                    break;
                }
                long j5 = j4 + 1;
                if (zznd.zza(bArr, j4) < 0) {
                    break;
                }
                i6++;
                j4 = j5;
            }
        } else {
            i6 = 0;
        }
        int i10 = i9 - i6;
        long j6 = j3 + ((long) i6);
        while (true) {
            byte bZza = 0;
            while (i10 > 0) {
                long j7 = j6 + 1;
                bZza = zznd.zza(bArr, j6);
                if (bZza < 0) {
                    j6 = j7;
                    break;
                }
                i10--;
                j6 = j7;
            }
            if (i10 == 0) {
                return i8;
            }
            int i11 = i10 - 1;
            if (bZza < -32) {
                if (i11 == 0) {
                    return bZza;
                }
                i10 -= 2;
                if (bZza >= -62) {
                    long j8 = j6 + 1;
                    if (zznd.zza(bArr, j6) <= -65) {
                        j6 = j8;
                    }
                }
                return -1;
            }
            if (bZza >= -16) {
                if (i11 < 3) {
                    return zza(bArr, bZza, j6, i11);
                }
                i10 -= 4;
                long j9 = j6 + 1;
                byte bZza2 = zznd.zza(bArr, j6);
                if (bZza2 <= -65 && (((bZza << Ascii.f52483FS) + (bZza2 + 112)) >> 30) == 0) {
                    long j10 = j6 + 2;
                    if (zznd.zza(bArr, j9) <= -65) {
                        j6 += 3;
                        if (zznd.zza(bArr, j10) > -65) {
                        }
                    }
                }
                return -1;
            }
            if (i11 < i7) {
                return zza(bArr, bZza, j6, i11);
            }
            i10 -= 3;
            long j11 = j6 + 1;
            byte bZza3 = zznd.zza(bArr, j6);
            if (bZza3 <= -65 && ((bZza != -32 || bZza3 >= -96) && (bZza != -19 || bZza3 < -96))) {
                j6 += 2;
                if (zznd.zza(bArr, j11) > -65) {
                }
            }
            return -1;
            i7 = 2;
            i8 = 0;
        }
    }

    @Override // com.google.android.gms.internal.drive.zznh
    final int zzb(CharSequence charSequence, byte[] bArr, int i3, int i4) {
        long j3;
        String str;
        String str2;
        int i5;
        long j4;
        char cCharAt;
        long j5 = i3;
        long j6 = ((long) i4) + j5;
        int length = charSequence.length();
        String str3 = " at index ";
        String str4 = "Failed writing ";
        if (length > i4 || bArr.length - i4 < i3) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i3 + i4);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i6 = 0;
        while (true) {
            j3 = 1;
            if (i6 >= length || (cCharAt = charSequence.charAt(i6)) >= 128) {
                break;
            }
            zznd.zza(bArr, j5, (byte) cCharAt);
            i6++;
            j5 = 1 + j5;
        }
        if (i6 == length) {
            return (int) j5;
        }
        while (i6 < length) {
            char cCharAt3 = charSequence.charAt(i6);
            if (cCharAt3 >= 128 || j5 >= j6) {
                if (cCharAt3 >= 2048 || j5 > j6 - 2) {
                    str = str3;
                    str2 = str4;
                    if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || j5 > j6 - 3) {
                        if (j5 > j6 - 4) {
                            if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i5 = i6 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i5)))) {
                                throw new zznj(i6, length);
                            }
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append(str2);
                            sb2.append(cCharAt3);
                            sb2.append(str);
                            sb2.append(j5);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        int i7 = i6 + 1;
                        if (i7 != length) {
                            char cCharAt4 = charSequence.charAt(i7);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                j4 = 1;
                                zznd.zza(bArr, j5, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                zznd.zza(bArr, j5 + 1, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j7 = j5 + 3;
                                zznd.zza(bArr, j5 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j5 += 4;
                                zznd.zza(bArr, j7, (byte) ((codePoint & 63) | 128));
                                i6 = i7;
                            } else {
                                i6 = i7;
                            }
                        }
                        throw new zznj(i6 - 1, length);
                    }
                    zznd.zza(bArr, j5, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j8 = j5 + 2;
                    zznd.zza(bArr, j5 + 1, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    j5 += 3;
                    zznd.zza(bArr, j8, (byte) ((cCharAt3 & '?') | 128));
                } else {
                    str = str3;
                    str2 = str4;
                    long j9 = j5 + j3;
                    zznd.zza(bArr, j5, (byte) ((cCharAt3 >>> 6) | 960));
                    j5 += 2;
                    zznd.zza(bArr, j9, (byte) ((cCharAt3 & '?') | 128));
                }
                j4 = 1;
            } else {
                zznd.zza(bArr, j5, (byte) cCharAt3);
                str2 = str4;
                j4 = j3;
                j5 += j3;
                str = str3;
            }
            i6++;
            str3 = str;
            str4 = str2;
            j3 = j4;
            j6 = j6;
        }
        return (int) j5;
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
            byte bZza = zznd.zza(bArr, i3);
            if (!zzng.zzd(bZza)) {
                break;
            }
            i3++;
            zzng.zza(bZza, cArr, i6);
            i6++;
        }
        int i7 = i6;
        while (i3 < i5) {
            int i8 = i3 + 1;
            byte bZza2 = zznd.zza(bArr, i3);
            if (zzng.zzd(bZza2)) {
                int i9 = i7 + 1;
                zzng.zza(bZza2, cArr, i7);
                while (i8 < i5) {
                    byte bZza3 = zznd.zza(bArr, i8);
                    if (!zzng.zzd(bZza3)) {
                        break;
                    }
                    i8++;
                    zzng.zza(bZza3, cArr, i9);
                    i9++;
                }
                i7 = i9;
                i3 = i8;
            } else if (zzng.zze(bZza2)) {
                if (i8 >= i5) {
                    throw zzkq.zzdn();
                }
                i3 += 2;
                zzng.zza(bZza2, zznd.zza(bArr, i8), cArr, i7);
                i7++;
            } else if (zzng.zzf(bZza2)) {
                if (i8 >= i5 - 1) {
                    throw zzkq.zzdn();
                }
                int i10 = i3 + 2;
                i3 += 3;
                zzng.zza(bZza2, zznd.zza(bArr, i8), zznd.zza(bArr, i10), cArr, i7);
                i7++;
            } else {
                if (i8 >= i5 - 2) {
                    throw zzkq.zzdn();
                }
                byte bZza4 = zznd.zza(bArr, i8);
                int i11 = i3 + 3;
                byte bZza5 = zznd.zza(bArr, i3 + 2);
                i3 += 4;
                zzng.zza(bZza2, bZza4, bZza5, zznd.zza(bArr, i11), cArr, i7);
                i7 += 2;
            }
        }
        return new String(cArr, 0, i7);
    }
}
