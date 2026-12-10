package io.ktor.utils.p391io.charsets;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u000b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\r\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\f\u001a+\u0010\u000e\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0016\u001a'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010!\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m150671d2 = {"", "numberOfChars", "requireBytes", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(II)J", "Ljava/nio/ByteBuffer;", "", "out", "offset", "length", "a", "(Ljava/nio/ByteBuffer;[CII)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "cp", "", "g", "(I)Z", "codePoint", "h", "i", "(I)I", "e", "arrayLength", "", "f", "(III)Ljava/lang/Throwable;", "value", "", "j", "(I)Ljava/lang/Void;", "", CampaignEx.JSON_KEY_AD_K, "(B)Ljava/lang/Void;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UTFKt {
    /* JADX INFO: renamed from: a */
    public static final long m148744a(ByteBuffer byteBuffer, char[] out, int i3, int i4) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        Intrinsics.m151744j(out, "out");
        return byteBuffer.hasArray() ? m148745b(byteBuffer, out, i3, i4) : m148746c(byteBuffer, out, i3, i4);
    }

    /* JADX INFO: renamed from: b */
    private static final long m148745b(ByteBuffer byteBuffer, char[] cArr, int i3, int i4) throws Throwable {
        long jM148747d;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        char c3;
        boolean z7;
        boolean z8;
        boolean z9;
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        int iRemaining = byteBuffer.remaining() + iArrayOffset;
        if (iArrayOffset > iRemaining) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iRemaining > bArrArray.length) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i5 = i3 + i4;
        if (i5 > cArr.length) {
            throw m148749f(i3, i4, cArr.length);
        }
        int i6 = i3;
        boolean z10 = false;
        while (true) {
            if (iArrayOffset >= iRemaining || i6 >= i5) {
                byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                jM148747d = m148747d(i6 - i3, 0);
            } else {
                int i7 = iArrayOffset + 1;
                byte b3 = bArrArray[iArrayOffset];
                if (b3 >= 0) {
                    char c4 = (char) b3;
                    if (c4 == '\r') {
                        z3 = true;
                        z2 = true;
                    } else if (c4 == '\n') {
                        z3 = false;
                        z2 = false;
                    } else if (z10) {
                        z2 = z10;
                        z3 = false;
                    } else {
                        z2 = z10;
                        z3 = true;
                    }
                    if (z3) {
                        cArr[i6] = c4;
                        i6++;
                        z10 = z2;
                        iArrayOffset = i7;
                    } else {
                        byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                        jM148747d = m148747d(i6 - i3, -1);
                        z10 = z2;
                    }
                } else if ((b3 & 224) == 192) {
                    if (i7 >= iRemaining) {
                        byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                        jM148747d = m148747d(i6 - i3, 2);
                    } else {
                        int i8 = iArrayOffset + 2;
                        char c5 = (char) ((bArrArray[i7] & Utf8.REPLACEMENT_BYTE) | ((b3 & Ascii.f52492US) << 6));
                        if (c5 == '\r') {
                            z4 = true;
                            z2 = true;
                        } else if (c5 == '\n') {
                            z4 = false;
                            z2 = false;
                        } else if (z10) {
                            z2 = z10;
                            z4 = false;
                        } else {
                            z2 = z10;
                            z4 = true;
                        }
                        if (z4) {
                            cArr[i6] = c5;
                            i6++;
                            z10 = z2;
                            iArrayOffset = i8;
                        } else {
                            byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                            jM148747d = m148747d(i6 - i3, -1);
                            z10 = z2;
                        }
                    }
                } else if ((b3 & 240) == 224) {
                    if (iRemaining - i7 < 2) {
                        byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                        jM148747d = m148747d(i6 - i3, 3);
                    } else {
                        byte b4 = bArrArray[i7];
                        int i9 = iArrayOffset + 3;
                        byte b5 = bArrArray[iArrayOffset + 2];
                        int i10 = b3 & Ascii.f52489SI;
                        int i11 = (b5 & Utf8.REPLACEMENT_BYTE) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (i10 << 12);
                        if (i10 != 0 && !m148750g(i11)) {
                            m148753j(i11);
                            throw new KotlinNothingValueException();
                        }
                        char c6 = (char) i11;
                        if (c6 == '\r') {
                            z6 = true;
                            z5 = true;
                        } else if (c6 == '\n') {
                            z6 = false;
                            z5 = false;
                        } else if (z10) {
                            z5 = z10;
                            z6 = false;
                        } else {
                            z5 = z10;
                            z6 = true;
                        }
                        if (z6) {
                            cArr[i6] = c6;
                            i6++;
                            z10 = z5;
                            iArrayOffset = i9;
                        } else {
                            byteBuffer.position((iArrayOffset - 1) - byteBuffer.arrayOffset());
                            jM148747d = m148747d(i6 - i3, -1);
                            z10 = z5;
                        }
                    }
                } else {
                    if ((b3 & 248) != 240) {
                        m148754k(b3);
                        throw new KotlinNothingValueException();
                    }
                    if (iRemaining - i7 < 3) {
                        byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                        jM148747d = m148747d(i6 - i3, 4);
                    } else {
                        byte b6 = bArrArray[i7];
                        int i12 = iArrayOffset + 4;
                        int i13 = ((bArrArray[iArrayOffset + 2] & Utf8.REPLACEMENT_BYTE) << 6) | ((b6 & Utf8.REPLACEMENT_BYTE) << 12) | ((b3 & 7) << 18) | (bArrArray[iArrayOffset + 3] & Utf8.REPLACEMENT_BYTE);
                        if (!m148751h(i13)) {
                            m148753j(i13);
                            throw new KotlinNothingValueException();
                        }
                        if (i5 - i6 >= 2) {
                            char cM148748e = (char) m148748e(i13);
                            char cM148752i = (char) m148752i(i13);
                            if (cM148748e == '\r') {
                                z8 = true;
                                c3 = '\n';
                                z7 = true;
                            } else {
                                c3 = '\n';
                                if (cM148748e == '\n') {
                                    z8 = false;
                                    z7 = false;
                                } else if (z10) {
                                    z7 = z10;
                                    z8 = false;
                                } else {
                                    z7 = z10;
                                    z8 = true;
                                }
                            }
                            if (z8) {
                                if (cM148752i == '\r') {
                                    z9 = true;
                                    z7 = true;
                                } else if (cM148752i == c3) {
                                    z9 = false;
                                    z7 = false;
                                } else {
                                    z9 = !z7;
                                }
                                if (z9) {
                                    int i14 = i6 + 1;
                                    cArr[i6] = cM148748e;
                                    i6 += 2;
                                    cArr[i14] = cM148752i;
                                    iArrayOffset = i12;
                                    z10 = z7;
                                }
                            }
                            z10 = z7;
                            byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                            jM148747d = m148747d(i6 - i3, -1);
                        } else {
                            byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                            jM148747d = m148747d(i6 - i3, 0);
                        }
                    }
                }
            }
            int i15 = (int) (4294967295L & jM148747d);
            if (i15 == -1) {
                int i16 = (int) (jM148747d >> 32);
                if (z10) {
                    return m148747d(i16 - 1, -1);
                }
                byteBuffer.position(byteBuffer.position() + 1);
                if (i16 > 0) {
                    int i17 = i16 - 1;
                    if (cArr[i17] == '\r') {
                        return m148747d(i17, -1);
                    }
                }
            } else if (i15 == 0 && z10) {
                int i18 = (int) (jM148747d >> 32);
                byteBuffer.position(byteBuffer.position() - 1);
                return m148747d(i18 - 1, 2);
            }
            return jM148747d;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x015a  */
    /* JADX WARN: Code duplicated, block: B:86:0x015d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x015f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0168  */
    /* JADX INFO: renamed from: c */
    private static final long m148746c(ByteBuffer byteBuffer, char[] cArr, int i3, int i4) throws Throwable {
        long jM148747d;
        boolean z2;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i6 = i3 + i4;
        if (i6 > cArr.length) {
            throw m148749f(i3, i4, cArr.length);
        }
        int i7 = i3;
        boolean z7 = false;
        while (true) {
            if (!byteBuffer.hasRemaining() || i7 >= i6) {
                jM148747d = m148747d(i7 - i3, 0);
                break;
            }
            byte b3 = byteBuffer.get();
            if (b3 >= 0) {
                char c3 = (char) b3;
                if (c3 == '\r') {
                    z7 = true;
                } else {
                    if (c3 == '\n') {
                        z7 = false;
                    } else {
                        if (z7) {
                        }
                        if (!z2) {
                            byteBuffer.position(byteBuffer.position() - 1);
                            jM148747d = m148747d(i7 - i3, -1);
                            break;
                        }
                        i5 = i7 + 1;
                        cArr[i7] = c3;
                        i7 = i5;
                    }
                    z2 = false;
                    if (!z2) {
                        byteBuffer.position(byteBuffer.position() - 1);
                        jM148747d = m148747d(i7 - i3, -1);
                        break;
                    }
                    i5 = i7 + 1;
                    cArr[i7] = c3;
                    i7 = i5;
                }
                z2 = true;
                if (!z2) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    jM148747d = m148747d(i7 - i3, -1);
                    break;
                }
                i5 = i7 + 1;
                cArr[i7] = c3;
                i7 = i5;
            } else if ((b3 & 224) == 192) {
                if (!byteBuffer.hasRemaining()) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    jM148747d = m148747d(i7 - i3, 2);
                    break;
                }
                char c4 = (char) (((b3 & Ascii.f52492US) << 6) | (byteBuffer.get() & Utf8.REPLACEMENT_BYTE));
                if (c4 == '\r') {
                    z7 = true;
                } else {
                    if (c4 == '\n') {
                        z7 = false;
                    } else {
                        if (z7) {
                        }
                        if (!z3) {
                            byteBuffer.position(byteBuffer.position() - 2);
                            jM148747d = m148747d(i7 - i3, -1);
                            break;
                        }
                        i5 = i7 + 1;
                        cArr[i7] = c4;
                        i7 = i5;
                    }
                    z3 = false;
                    if (!z3) {
                        byteBuffer.position(byteBuffer.position() - 2);
                        jM148747d = m148747d(i7 - i3, -1);
                        break;
                    }
                    i5 = i7 + 1;
                    cArr[i7] = c4;
                    i7 = i5;
                }
                z3 = true;
                if (!z3) {
                    byteBuffer.position(byteBuffer.position() - 2);
                    jM148747d = m148747d(i7 - i3, -1);
                    break;
                }
                i5 = i7 + 1;
                cArr[i7] = c4;
                i7 = i5;
            } else {
                if ((b3 & 240) != 224) {
                    if ((b3 & 248) != 240) {
                        m148754k(b3);
                        throw new KotlinNothingValueException();
                    }
                    if (byteBuffer.remaining() < 3) {
                        byteBuffer.position(byteBuffer.position() - 1);
                        jM148747d = m148747d(i7 - i3, 4);
                        break;
                    }
                    int i8 = ((b3 & 7) << 18) | ((byteBuffer.get() & Utf8.REPLACEMENT_BYTE) << 12) | ((byteBuffer.get() & Utf8.REPLACEMENT_BYTE) << 6) | (byteBuffer.get() & Utf8.REPLACEMENT_BYTE);
                    if (!m148751h(i8)) {
                        m148753j(i8);
                        throw new KotlinNothingValueException();
                    }
                    if (i6 - i7 < 2) {
                        byteBuffer.position(byteBuffer.position() - 4);
                        jM148747d = m148747d(i7 - i3, 0);
                        break;
                    }
                    char cM148748e = (char) m148748e(i8);
                    char cM148752i = (char) m148752i(i8);
                    if (cM148748e != '\r') {
                        if (cM148748e != '\n') {
                            if (z7) {
                            }
                            if (z5) {
                                if (cM148752i == '\r') {
                                    z7 = true;
                                } else {
                                    if (cM148752i == '\n') {
                                        z7 = false;
                                    } else {
                                        if (z7) {
                                        }
                                        if (z6) {
                                            int i9 = i7 + 1;
                                            cArr[i7] = cM148748e;
                                            i7 += 2;
                                            cArr[i9] = cM148752i;
                                        }
                                    }
                                    z6 = false;
                                    if (z6) {
                                        int i10 = i7 + 1;
                                        cArr[i7] = cM148748e;
                                        i7 += 2;
                                        cArr[i10] = cM148752i;
                                    }
                                }
                                z6 = true;
                                if (z6) {
                                    int i11 = i7 + 1;
                                    cArr[i7] = cM148748e;
                                    i7 += 2;
                                    cArr[i11] = cM148752i;
                                }
                            }
                            byteBuffer.position(byteBuffer.position() - 4);
                            jM148747d = m148747d(i7 - i3, -1);
                            break;
                        }
                        z7 = false;
                        z5 = false;
                        if (z5) {
                            if (cM148752i == '\r') {
                                z7 = true;
                            } else {
                                if (cM148752i == '\n') {
                                    z7 = false;
                                } else {
                                    if (z7) {
                                    }
                                    if (z6) {
                                        int i12 = i7 + 1;
                                        cArr[i7] = cM148748e;
                                        i7 += 2;
                                        cArr[i12] = cM148752i;
                                    }
                                }
                                z6 = false;
                                if (z6) {
                                    int i13 = i7 + 1;
                                    cArr[i7] = cM148748e;
                                    i7 += 2;
                                    cArr[i13] = cM148752i;
                                }
                            }
                            z6 = true;
                            if (z6) {
                                int i14 = i7 + 1;
                                cArr[i7] = cM148748e;
                                i7 += 2;
                                cArr[i14] = cM148752i;
                            }
                        }
                        byteBuffer.position(byteBuffer.position() - 4);
                        jM148747d = m148747d(i7 - i3, -1);
                        break;
                    }
                    z7 = true;
                    z5 = true;
                    if (z5) {
                        if (cM148752i == '\r') {
                            z7 = true;
                        } else {
                            if (cM148752i == '\n') {
                                z7 = false;
                            } else {
                                if (z7) {
                                }
                                if (z6) {
                                    int i15 = i7 + 1;
                                    cArr[i7] = cM148748e;
                                    i7 += 2;
                                    cArr[i15] = cM148752i;
                                }
                            }
                            z6 = false;
                            if (z6) {
                                int i16 = i7 + 1;
                                cArr[i7] = cM148748e;
                                i7 += 2;
                                cArr[i16] = cM148752i;
                            }
                        }
                        z6 = true;
                        if (z6) {
                            int i17 = i7 + 1;
                            cArr[i7] = cM148748e;
                            i7 += 2;
                            cArr[i17] = cM148752i;
                        }
                    }
                    byteBuffer.position(byteBuffer.position() - 4);
                    jM148747d = m148747d(i7 - i3, -1);
                    break;
                }
                if (byteBuffer.remaining() < 2) {
                    byteBuffer.position(byteBuffer.position() - 1);
                    jM148747d = m148747d(i7 - i3, 3);
                    break;
                }
                byte b4 = byteBuffer.get();
                byte b5 = byteBuffer.get();
                int i18 = b3 & Ascii.f52489SI;
                int i19 = (i18 << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b5 & Utf8.REPLACEMENT_BYTE);
                if (i18 != 0 && !m148750g(i19)) {
                    m148753j(i19);
                    throw new KotlinNothingValueException();
                }
                char c5 = (char) i19;
                if (c5 == '\r') {
                    z7 = true;
                } else {
                    if (c5 == '\n') {
                        z7 = false;
                    } else {
                        if (z7) {
                        }
                        if (!z4) {
                            byteBuffer.position(byteBuffer.position() - 3);
                            jM148747d = m148747d(i7 - i3, -1);
                            break;
                        }
                        i5 = i7 + 1;
                        cArr[i7] = c5;
                        i7 = i5;
                    }
                    z4 = false;
                    if (!z4) {
                        byteBuffer.position(byteBuffer.position() - 3);
                        jM148747d = m148747d(i7 - i3, -1);
                        break;
                    }
                    i5 = i7 + 1;
                    cArr[i7] = c5;
                    i7 = i5;
                }
                z4 = true;
                if (!z4) {
                    byteBuffer.position(byteBuffer.position() - 3);
                    jM148747d = m148747d(i7 - i3, -1);
                    break;
                }
                i5 = i7 + 1;
                cArr[i7] = c5;
                i7 = i5;
            }
        }
        int i20 = (int) (4294967295L & jM148747d);
        if (i20 == -1) {
            int i21 = (int) (jM148747d >> 32);
            if (z7) {
                return m148747d(i21 - 1, -1);
            }
            byteBuffer.position(byteBuffer.position() + 1);
            if (i21 > 0) {
                int i22 = i21 - 1;
                if (cArr[i22] == '\r') {
                    return m148747d(i22, -1);
                }
            }
        } else if (i20 == 0 && z7) {
            int i23 = (int) (jM148747d >> 32);
            byteBuffer.position(byteBuffer.position() - 1);
            return m148747d(i23 - 1, 2);
        }
        return jM148747d;
    }

    /* JADX INFO: renamed from: d */
    public static final long m148747d(int i3, int i4) {
        return (((long) i4) & 4294967295L) | (((long) i3) << 32);
    }

    /* JADX INFO: renamed from: e */
    private static final int m148748e(int i3) {
        return (i3 >>> 10) + Utf8.HIGH_SURROGATE_HEADER;
    }

    /* JADX INFO: renamed from: f */
    private static final Throwable m148749f(int i3, int i4, int i5) {
        return new IndexOutOfBoundsException(i3 + " (offset) + " + i4 + " (length) > " + i5 + " (array.length)");
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m148750g(int i3) {
        return (i3 >>> 16) == 0;
    }

    /* JADX INFO: renamed from: h */
    private static final boolean m148751h(int i3) {
        return i3 <= 1114111;
    }

    /* JADX INFO: renamed from: i */
    private static final int m148752i(int i3) {
        return (i3 & 1023) + Utf8.LOG_SURROGATE_HEADER;
    }

    /* JADX INFO: renamed from: j */
    private static final Void m148753j(int i3) {
        throw new IllegalArgumentException("Malformed code-point " + Integer.toHexString(i3) + " found");
    }

    /* JADX INFO: renamed from: k */
    private static final Void m148754k(byte b3) {
        StringBuilder sb = new StringBuilder();
        sb.append("Unsupported byte code, first byte is 0x");
        String string = Integer.toString(b3 & 255, CharsKt.m157860a(16));
        Intrinsics.m151743i(string, "toString(this, checkRadix(radix))");
        sb.append(StringsKt.m158058x0(string, 2, '0'));
        throw new IllegalStateException(sb.toString().toString());
    }
}
