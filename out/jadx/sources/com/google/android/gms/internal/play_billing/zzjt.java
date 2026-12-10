package com.google.android.gms.internal.play_billing;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;

/* JADX INFO: loaded from: classes12.dex */
final class zzjt {
    public static final /* synthetic */ int zza = 0;

    static {
        if (zzjq.zzx() && zzjq.zzy()) {
            int i3 = zzfy.zza;
        }
    }

    static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i3, int i4) {
        int i5 = i4 - i3;
        byte b3 = bArr[i3 - 1];
        if (i5 == 0) {
            if (b3 <= -12) {
                return b3;
            }
            return -1;
        }
        if (i5 == 1) {
            byte b4 = bArr[i3];
            if (b3 > -12 || b4 > -65) {
                return -1;
            }
            return (b4 << 8) ^ b3;
        }
        if (i5 != 2) {
            throw new AssertionError();
        }
        byte b5 = bArr[i3];
        byte b6 = bArr[i3 + 1];
        if (b3 > -12 || b5 > -65 || b6 > -65) {
            return -1;
        }
        return (b6 << Ascii.DLE) ^ ((b5 << 8) ^ b3);
    }

    static int zzb(String str, byte[] bArr, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int length = str.length();
        int i8 = 0;
        while (true) {
            i5 = i3 + i4;
            if (i8 >= length || (i7 = i8 + i3) >= i5 || (cCharAt = str.charAt(i8)) >= 128) {
                break;
            }
            bArr[i7] = (byte) cCharAt;
            i8++;
        }
        if (i8 == length) {
            return i3 + length;
        }
        int i9 = i3 + i8;
        while (i8 < length) {
            char cCharAt2 = str.charAt(i8);
            if (cCharAt2 < 128 && i9 < i5) {
                bArr[i9] = (byte) cCharAt2;
                i9++;
            } else if (cCharAt2 < 2048 && i9 <= i5 - 2) {
                bArr[i9] = (byte) ((cCharAt2 >>> 6) | 960);
                bArr[i9 + 1] = (byte) ((cCharAt2 & '?') | 128);
                i9 += 2;
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i9 > i5 - 3) {
                    if (i9 > i5 - 4) {
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343 && ((i6 = i8 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i6)))) {
                            throw new zzjs(i8, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i9);
                    }
                    int i10 = i8 + 1;
                    if (i10 != str.length()) {
                        char cCharAt3 = str.charAt(i10);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int i11 = i9 + 3;
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i9] = (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            bArr[i9 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i9 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i9 += 4;
                            bArr[i11] = (byte) ((codePoint & 63) | 128);
                            i8 = i10;
                        } else {
                            i8 = i10;
                        }
                    }
                    throw new zzjs(i8 - 1, length);
                }
                bArr[i9] = (byte) ((cCharAt2 >>> '\f') | 480);
                bArr[i9 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                bArr[i9 + 2] = (byte) ((cCharAt2 & '?') | 128);
                i9 += 3;
            }
            i8++;
        }
        return i9;
    }

    static int zzc(String str) {
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i4 < length && str.charAt(i4) < 128) {
            i4++;
        }
        int i5 = length;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i4 < length2) {
                    char cCharAt2 = str.charAt(i4);
                    if (cCharAt2 < 2048) {
                        i3 += (127 - cCharAt2) >>> 31;
                    } else {
                        i3 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i4) < 65536) {
                                throw new zzjs(i4, length2);
                            }
                            i4++;
                        }
                    }
                    i4++;
                }
                i5 += i3;
                break;
            }
            i5 += (127 - cCharAt) >>> 31;
            i4++;
        }
        if (i5 >= length) {
            return i5;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i5) + 4294967296L));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0076 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x007a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzd(byte[] bArr, int i3, int i4) {
        while (i3 < i4 && bArr[i3] >= 0) {
            i3++;
        }
        if (i3 >= i4) {
            return true;
        }
        while (i3 < i4) {
            int i5 = i3 + 1;
            int iZza = bArr[i3];
            if (iZza >= 0) {
                i3 = i5;
            } else if (iZza < -32) {
                if (i5 >= i4) {
                    if (iZza != 0) {
                        return false;
                    }
                    return true;
                }
                if (iZza < -62) {
                    return false;
                }
                i3 += 2;
                if (bArr[i5] > -65) {
                    return false;
                }
            } else if (iZza < -16) {
                if (i5 >= i4 - 1) {
                    iZza = zza(bArr, i5, i4);
                    if (iZza != 0) {
                        return false;
                    }
                    return true;
                }
                int i6 = i3 + 2;
                char c3 = bArr[i5];
                if (c3 > -65) {
                    return false;
                }
                if (iZza == -32 && c3 < -96) {
                    return false;
                }
                if (iZza == -19 && c3 >= -96) {
                    return false;
                }
                i3 += 3;
                if (bArr[i6] > -65) {
                    return false;
                }
            } else {
                if (i5 >= i4 - 2) {
                    iZza = zza(bArr, i5, i4);
                    if (iZza != 0) {
                        return false;
                    }
                    return true;
                }
                int i7 = i3 + 2;
                int i8 = bArr[i5];
                if (i8 > -65 || (((iZza << 28) + (i8 + InterfaceC13347c3.d.b.f99519j)) >> 30) != 0) {
                    return false;
                }
                int i9 = i3 + 3;
                if (bArr[i7] > -65) {
                    return false;
                }
                i3 += 4;
                if (bArr[i9] > -65) {
                    return false;
                }
            }
        }
        return true;
    }
}
