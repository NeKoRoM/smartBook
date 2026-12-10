package okio;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0011\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0080\b\u001a4\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0017\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0018\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001a\u001a\u00020\u0016*\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001c\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a%\u0010\u001d\u001a\u00020\u001e*\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, m150671d2 = {"HIGH_SURROGATE_HEADER", "", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "REPLACEMENT_BYTE", "", "REPLACEMENT_CHARACTER", "", "REPLACEMENT_CODE_POINT", "isIsoControl", "", "codePoint", "isUtf8Continuation", "byte", "process2Utf8Bytes", "", "beginIndex", "endIndex", "yield", "Lkotlin/Function1;", "", "process3Utf8Bytes", "process4Utf8Bytes", "processUtf16Chars", "processUtf8Bytes", "", "processUtf8CodePoints", "utf8Size", "", "size", "okio"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i3) {
        return (i3 >= 0 && i3 < 32) || (127 <= i3 && i3 < 160);
    }

    public static final boolean isUtf8Continuation(byte b3) {
        return (b3 & 192) == 128;
    }

    public static final int process2Utf8Bytes(@NotNull byte[] bArr, int i3, int i4, @NotNull Function1<? super Integer, Unit> yield) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(yield, "yield");
        int i5 = i3 + 1;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i4 <= i5) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b3 = bArr[i3];
        byte b4 = bArr[i5];
        if ((b4 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        int i6 = (b4 ^ 3968) ^ (b3 << 6);
        if (i6 < 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        yield.invoke(Integer.valueOf(i6));
        return 2;
    }

    public static final int process3Utf8Bytes(@NotNull byte[] bArr, int i3, int i4, @NotNull Function1<? super Integer, Unit> yield) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(yield, "yield");
        int i5 = i3 + 2;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i4 <= i5) {
            yield.invoke(numValueOf);
            int i6 = i3 + 1;
            return (i4 <= i6 || (bArr[i6] & 192) != 128) ? 1 : 2;
        }
        byte b3 = bArr[i3];
        byte b4 = bArr[i3 + 1];
        if ((b4 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b5 = bArr[i5];
        if ((b5 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        int i7 = ((b5 ^ (-123008)) ^ (b4 << 6)) ^ (b3 << Ascii.f52482FF);
        if (i7 < 2048) {
            yield.invoke(numValueOf);
            return 3;
        }
        if (55296 > i7 || i7 >= 57344) {
            yield.invoke(Integer.valueOf(i7));
            return 3;
        }
        yield.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(@NotNull byte[] bArr, int i3, int i4, @NotNull Function1<? super Integer, Unit> yield) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(yield, "yield");
        int i5 = i3 + 3;
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        if (i4 <= i5) {
            yield.invoke(numValueOf);
            int i6 = i3 + 1;
            if (i4 <= i6 || (bArr[i6] & 192) != 128) {
                return 1;
            }
            int i7 = i3 + 2;
            return (i4 <= i7 || (bArr[i7] & 192) != 128) ? 2 : 3;
        }
        byte b3 = bArr[i3];
        byte b4 = bArr[i3 + 1];
        if ((b4 & 192) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b5 = bArr[i3 + 2];
        if ((b5 & 192) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        byte b6 = bArr[i5];
        if ((b6 & 192) != 128) {
            yield.invoke(numValueOf);
            return 3;
        }
        int i8 = (((b6 ^ 3678080) ^ (b5 << 6)) ^ (b4 << Ascii.f52482FF)) ^ (b3 << Ascii.DC2);
        if (i8 > 1114111) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i8 && i8 < 57344) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (i8 < 65536) {
            yield.invoke(numValueOf);
            return 4;
        }
        yield.invoke(Integer.valueOf(i8));
        return 4;
    }

    public static final void processUtf16Chars(@NotNull byte[] bArr, int i3, int i4, @NotNull Function1<? super Character, Unit> yield) {
        int i5;
        int i6;
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(yield, "yield");
        int i7 = i3;
        while (i7 < i4) {
            byte b3 = bArr[i7];
            if (b3 >= 0) {
                yield.invoke(Character.valueOf((char) b3));
                i7++;
                while (i7 < i4) {
                    byte b4 = bArr[i7];
                    if (b4 < 0) {
                        break;
                    }
                    i7++;
                    yield.invoke(Character.valueOf((char) b4));
                }
            } else if ((b3 >> 5) == -2) {
                int i8 = i7 + 1;
                if (i4 > i8) {
                    byte b5 = bArr[i8];
                    if ((b5 & 192) == 128) {
                        int i9 = (b3 << 6) ^ (b5 ^ 3968);
                        yield.invoke(Character.valueOf(i9 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i9));
                        Unit unit = Unit.f175455a;
                        i7 += i5;
                    }
                }
                yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                Unit unit2 = Unit.f175455a;
                i7 += i5;
            } else if ((b3 >> 4) == -2) {
                int i10 = i7 + 2;
                if (i4 <= i10) {
                    yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    Unit unit3 = Unit.f175455a;
                    int i11 = i7 + 1;
                    i5 = (i4 <= i11 || (bArr[i11] & 192) != 128) ? 1 : 2;
                } else {
                    byte b6 = bArr[i7 + 1];
                    if ((b6 & 192) == 128) {
                        byte b7 = bArr[i10];
                        if ((b7 & 192) == 128) {
                            int i12 = (b3 << Ascii.f52482FF) ^ ((b7 ^ (-123008)) ^ (b6 << 6));
                            yield.invoke(Character.valueOf((i12 >= 2048 && (55296 > i12 || i12 >= 57344)) ? (char) i12 : (char) REPLACEMENT_CODE_POINT));
                            Unit unit4 = Unit.f175455a;
                            i5 = 3;
                        } else {
                            yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            Unit unit5 = Unit.f175455a;
                        }
                    } else {
                        yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        Unit unit6 = Unit.f175455a;
                    }
                }
                i7 += i5;
            } else if ((b3 >> 3) == -2) {
                int i13 = i7 + 3;
                if (i4 <= i13) {
                    yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                    Unit unit7 = Unit.f175455a;
                    int i14 = i7 + 1;
                    if (i4 <= i14 || (bArr[i14] & 192) != 128) {
                        i6 = 1;
                    } else {
                        int i15 = i7 + 2;
                        i6 = (i4 <= i15 || (bArr[i15] & 192) != 128) ? 2 : 3;
                    }
                } else {
                    byte b8 = bArr[i7 + 1];
                    if ((b8 & 192) == 128) {
                        byte b9 = bArr[i7 + 2];
                        if ((b9 & 192) == 128) {
                            byte b10 = bArr[i13];
                            if ((b10 & 192) == 128) {
                                int i16 = (((b10 ^ 3678080) ^ (b9 << 6)) ^ (b8 << Ascii.f52482FF)) ^ (b3 << Ascii.DC2);
                                if (i16 <= 1114111 && ((55296 > i16 || i16 >= 57344) && i16 >= 65536 && i16 != 65533)) {
                                    yield.invoke(Character.valueOf((char) ((i16 >>> 10) + HIGH_SURROGATE_HEADER)));
                                    yield.invoke(Character.valueOf((char) ((i16 & 1023) + LOG_SURROGATE_HEADER)));
                                } else {
                                    yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                }
                                Unit unit8 = Unit.f175455a;
                                i6 = 4;
                            } else {
                                yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                                Unit unit9 = Unit.f175455a;
                            }
                        } else {
                            yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                            Unit unit10 = Unit.f175455a;
                        }
                    } else {
                        yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                        Unit unit11 = Unit.f175455a;
                        i6 = 1;
                    }
                }
                i7 += i6;
            } else {
                yield.invoke(Character.valueOf(REPLACEMENT_CHARACTER));
                i7++;
            }
        }
    }

    public static final void processUtf8Bytes(@NotNull String str, int i3, int i4, @NotNull Function1<? super Byte, Unit> yield) {
        int i5;
        char cCharAt;
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(yield, "yield");
        while (i3 < i4) {
            char cCharAt2 = str.charAt(i3);
            if (Intrinsics.m151746l(cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i3++;
                while (i3 < i4 && Intrinsics.m151746l(str.charAt(i3), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) str.charAt(i3)));
                    i3++;
                }
            } else {
                if (Intrinsics.m151746l(cCharAt2, C13781a.f101803n) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (Intrinsics.m151746l(cCharAt2, 56319) > 0 || i4 <= (i5 = i3 + 1) || 56320 > (cCharAt = str.charAt(i5)) || cCharAt >= 57344) {
                    yield.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int iCharAt = ((cCharAt2 << '\n') + str.charAt(i5)) - 56613888;
                    yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | PsExtractor.VIDEO_STREAM_MASK)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i3 += 2;
                }
                i3++;
            }
        }
    }

    public static final void processUtf8CodePoints(@NotNull byte[] bArr, int i3, int i4, @NotNull Function1<? super Integer, Unit> yield) {
        int i5;
        int i6;
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(yield, "yield");
        int i7 = i3;
        while (i7 < i4) {
            byte b3 = bArr[i7];
            if (b3 >= 0) {
                yield.invoke(Integer.valueOf(b3));
                i7++;
                while (i7 < i4) {
                    byte b4 = bArr[i7];
                    if (b4 < 0) {
                        break;
                    }
                    i7++;
                    yield.invoke(Integer.valueOf(b4));
                }
            } else if ((b3 >> 5) == -2) {
                int i8 = i7 + 1;
                if (i4 > i8) {
                    byte b5 = bArr[i8];
                    if ((b5 & 192) == 128) {
                        int i9 = (b3 << 6) ^ (b5 ^ 3968);
                        yield.invoke(i9 < 128 ? Integer.valueOf(REPLACEMENT_CODE_POINT) : Integer.valueOf(i9));
                        Unit unit = Unit.f175455a;
                        i7 += i5;
                    }
                }
                yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                Unit unit2 = Unit.f175455a;
                i7 += i5;
            } else if ((b3 >> 4) == -2) {
                int i10 = i7 + 2;
                if (i4 <= i10) {
                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    Unit unit3 = Unit.f175455a;
                    int i11 = i7 + 1;
                    i5 = (i4 <= i11 || (bArr[i11] & 192) != 128) ? 1 : 2;
                } else {
                    byte b6 = bArr[i7 + 1];
                    if ((b6 & 192) == 128) {
                        byte b7 = bArr[i10];
                        if ((b7 & 192) == 128) {
                            int i12 = (b3 << Ascii.f52482FF) ^ ((b7 ^ (-123008)) ^ (b6 << 6));
                            yield.invoke((i12 >= 2048 && (55296 > i12 || i12 >= 57344)) ? Integer.valueOf(i12) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                            Unit unit4 = Unit.f175455a;
                            i5 = 3;
                        } else {
                            yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            Unit unit5 = Unit.f175455a;
                        }
                    } else {
                        yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        Unit unit6 = Unit.f175455a;
                    }
                }
                i7 += i5;
            } else if ((b3 >> 3) == -2) {
                int i13 = i7 + 3;
                if (i4 <= i13) {
                    yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                    Unit unit7 = Unit.f175455a;
                    int i14 = i7 + 1;
                    if (i4 <= i14 || (bArr[i14] & 192) != 128) {
                        i6 = 1;
                    } else {
                        int i15 = i7 + 2;
                        i6 = (i4 <= i15 || (bArr[i15] & 192) != 128) ? 2 : 3;
                    }
                } else {
                    byte b8 = bArr[i7 + 1];
                    if ((b8 & 192) == 128) {
                        byte b9 = bArr[i7 + 2];
                        if ((b9 & 192) == 128) {
                            byte b10 = bArr[i13];
                            if ((b10 & 192) == 128) {
                                int i16 = (((b10 ^ 3678080) ^ (b9 << 6)) ^ (b8 << Ascii.f52482FF)) ^ (b3 << Ascii.DC2);
                                yield.invoke((i16 <= 1114111 && (55296 > i16 || i16 >= 57344) && i16 >= 65536) ? Integer.valueOf(i16) : Integer.valueOf(REPLACEMENT_CODE_POINT));
                                Unit unit8 = Unit.f175455a;
                                i6 = 4;
                            } else {
                                yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                                Unit unit9 = Unit.f175455a;
                            }
                        } else {
                            yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                            Unit unit10 = Unit.f175455a;
                        }
                    } else {
                        yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                        Unit unit11 = Unit.f175455a;
                        i6 = 1;
                    }
                }
                i7 += i6;
            } else {
                yield.invoke(Integer.valueOf(REPLACEMENT_CODE_POINT));
                i7++;
            }
        }
    }

    @JvmOverloads
    @JvmName
    public static final long size(@NotNull String str) {
        Intrinsics.m151744j(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    @JvmOverloads
    @JvmName
    public static final long size(@NotNull String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        return size$default(str, i3, 0, 2, null);
    }

    @JvmOverloads
    @JvmName
    public static final long size(@NotNull String str, int i3, int i4) {
        int i5;
        Intrinsics.m151744j(str, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i3).toString());
        }
        if (i4 < i3) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i4 + " < " + i3).toString());
        }
        if (i4 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i4 + " > " + str.length()).toString());
        }
        long j3 = 0;
        while (i3 < i4) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                j3++;
            } else {
                if (cCharAt < 2048) {
                    i5 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i5 = 3;
                } else {
                    int i6 = i3 + 1;
                    char cCharAt2 = i6 < i4 ? str.charAt(i6) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j3++;
                        i3 = i6;
                    } else {
                        j3 += (long) 4;
                        i3 += 2;
                    }
                }
                j3 += (long) i5;
            }
            i3++;
        }
        return j3;
    }

    public static /* synthetic */ long size$default(String str, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = str.length();
        }
        return size(str, i3, i4);
    }
}
