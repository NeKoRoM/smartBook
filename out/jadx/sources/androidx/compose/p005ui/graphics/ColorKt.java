package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.graphics.colorspace.ColorModel;
import androidx.compose.p005ui.graphics.colorspace.ColorSpace;
import androidx.compose.p005ui.graphics.colorspace.ColorSpaces;
import androidx.compose.p005ui.graphics.colorspace.DoubleFunction;
import androidx.compose.p005ui.graphics.colorspace.Rgb;
import androidx.compose.p005ui.util.MathHelpersKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C23480G2;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\u001a;\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\n\u0010\t\u001a\u0019\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u000b2\b\b\u0001\u0010\u0002\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u000b2\b\b\u0003\u0010\u0004\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a,\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0001\u0010\u0016\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001e\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0016\u0010\u001c\u001a\u00020\u0000*\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0016\u0010\u001e\u001a\u00020\u000b*\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m150671d2 = {"", "red", "green", "blue", "alpha", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "colorSpace", "Landroidx/compose/ui/graphics/Color;", "a", "(FFFFLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "f", "", "color", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)J", "c", "(IIII)J", "start", "stop", "fraction", "h", "(JJF)J", C23480G2.f163257g, "g", "(JJ)J", "i", "(J)F", "j", "(J)I", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorKt {
    /* JADX WARN: Code duplicated, block: B:102:0x014a  */
    /* JADX WARN: Code duplicated, block: B:103:0x014c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0152  */
    /* JADX WARN: Code duplicated, block: B:107:0x015c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0174  */
    /* JADX WARN: Code duplicated, block: B:116:0x017b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x018b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0190  */
    /* JADX WARN: Code duplicated, block: B:125:0x0194  */
    /* JADX WARN: Code duplicated, block: B:127:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x019d  */
    /* JADX WARN: Code duplicated, block: B:131:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:138:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x0111  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    /* JADX WARN: Code duplicated, block: B:88:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0128  */
    /* JADX WARN: Code duplicated, block: B:90:0x012b  */
    /* JADX WARN: Code duplicated, block: B:92:0x012f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0133  */
    /* JADX WARN: Code duplicated, block: B:95:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x013b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0144  */
    /* JADX INFO: renamed from: a */
    public static final long m17847a(float f3, float f4, float f5, float f6, ColorSpace colorSpace) {
        int i3;
        int i4;
        int i5;
        float fMo18261f;
        float fMo18260e;
        int iFloatToRawIntBits;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float fMo18261f2;
        float fMo18260e2;
        int iFloatToRawIntBits2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        float f7;
        if (colorSpace.getIsSrgb()) {
            float f8 = f6 < 0.0f ? 0.0f : f6;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i22 = ((int) ((f8 * 255.0f) + 0.5f)) << 24;
            float f9 = f3 < 0.0f ? 0.0f : f3;
            if (f9 > 1.0f) {
                f9 = 1.0f;
            }
            int i23 = i22 | (((int) ((f9 * 255.0f) + 0.5f)) << 16);
            float f10 = f4 < 0.0f ? 0.0f : f4;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            int i24 = i23 | (((int) ((f10 * 255.0f) + 0.5f)) << 8);
            f7 = f5 >= 0.0f ? f5 : 0.0f;
            return Color.m17823i(ULong.m150752b(ULong.m150752b(i24 | ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 255.0f) + 0.5f))) << 32));
        }
        if (!(colorSpace.m18258c() == 3)) {
            InlineClassHelperKt.m17960a("Color only works with ColorSpaces with 3 components");
        }
        int iM18259d = colorSpace.getId();
        if (!(iM18259d != -1)) {
            InlineClassHelperKt.m17960a("Unknown color space, please use a color space in ColorSpaces");
        }
        float fMo18261f3 = colorSpace.mo18261f(0);
        float fMo18260e3 = colorSpace.mo18260e(0);
        if (f3 >= fMo18261f3) {
            fMo18261f3 = f3;
        }
        if (fMo18261f3 <= fMo18260e3) {
            fMo18260e3 = fMo18261f3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fMo18260e3);
        int i25 = iFloatToRawIntBits3 >>> 31;
        int i26 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i27 = iFloatToRawIntBits3 & 8388607;
        int i28 = 31;
        if (i26 == 255) {
            i4 = i27 != 0 ? 512 : 0;
            i3 = 31;
        } else {
            i3 = i26 - 112;
            if (i3 >= 31) {
                i4 = 0;
                i3 = 49;
            } else {
                if (i3 > 0) {
                    int i29 = i27 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i5 = (((i3 << 10) | i29) + 1) | (i25 << 15);
                    } else {
                        i4 = i29;
                    }
                    short s2 = (short) i5;
                    fMo18261f = colorSpace.mo18261f(1);
                    fMo18260e = colorSpace.mo18260e(1);
                    if (f4 >= fMo18261f) {
                        fMo18261f = f4;
                    }
                    if (fMo18261f <= fMo18260e) {
                        fMo18260e = fMo18261f;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fMo18260e);
                    i6 = iFloatToRawIntBits >>> 31;
                    i7 = (iFloatToRawIntBits >>> 23) & 255;
                    i8 = iFloatToRawIntBits & 8388607;
                    if (i7 == 255) {
                        if (i8 != 0) {
                            i11 = 512;
                        } else {
                            i11 = 0;
                        }
                        i9 = 31;
                    } else {
                        i9 = i7 - 112;
                        if (i9 >= 31) {
                            i11 = 0;
                            i9 = 49;
                        } else {
                            if (i9 <= 0) {
                                i10 = i8 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                                } else {
                                    i11 = i10;
                                }
                                short s3 = (short) i12;
                                fMo18261f2 = colorSpace.mo18261f(2);
                                fMo18260e2 = colorSpace.mo18260e(2);
                                if (f5 >= fMo18261f2) {
                                    fMo18261f2 = f5;
                                }
                                if (fMo18261f2 <= fMo18260e2) {
                                    fMo18260e2 = fMo18261f2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo18260e2);
                                i14 = iFloatToRawIntBits2 >>> 31;
                                i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i16 = 8388607 & iFloatToRawIntBits2;
                                if (i15 == 255) {
                                    i19 = i16 == 0 ? 0 : 512;
                                } else {
                                    i17 = i15 - 112;
                                    if (i17 >= 31) {
                                        i28 = 49;
                                    } else {
                                        if (i17 <= 0) {
                                            i18 = i16 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i20 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                            } else {
                                                i19 = i18;
                                                i28 = i17;
                                            }
                                            short s4 = (short) i20;
                                            f7 = f6 >= 0.0f ? f6 : 0.0f;
                                            return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s3) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s4)) << 16)));
                                        }
                                        if (i17 >= -10) {
                                            i21 = (i16 | 8388608) >> (1 - i17);
                                            if ((i21 & 4096) != 0) {
                                                i21 += Segment.SIZE;
                                            }
                                            i19 = i21 >> 13;
                                            i28 = 0;
                                        } else {
                                            i28 = 0;
                                        }
                                    }
                                    i19 = 0;
                                }
                                i20 = (i14 << 15) | (i28 << 10) | i19;
                                short s5 = (short) i20;
                                if (f6 >= 0.0f) {
                                }
                                return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s3) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s5)) << 16)));
                            }
                            if (i9 >= -10) {
                                i13 = (i8 | 8388608) >> (1 - i9);
                                if ((i13 & 4096) != 0) {
                                    i13 += Segment.SIZE;
                                }
                                i11 = i13 >> 13;
                            } else {
                                i11 = 0;
                            }
                            i9 = 0;
                        }
                    }
                    i12 = i11 | (i6 << 15) | (i9 << 10);
                    short s6 = (short) i12;
                    fMo18261f2 = colorSpace.mo18261f(2);
                    fMo18260e2 = colorSpace.mo18260e(2);
                    if (f5 >= fMo18261f2) {
                        fMo18261f2 = f5;
                    }
                    if (fMo18261f2 <= fMo18260e2) {
                        fMo18260e2 = fMo18261f2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo18260e2);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        i19 = i16 == 0 ? 0 : 512;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i28 = 49;
                        } else {
                            if (i17 <= 0) {
                                i18 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i20 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                } else {
                                    i19 = i18;
                                    i28 = i17;
                                }
                                short s7 = (short) i20;
                                if (f6 >= 0.0f) {
                                }
                                return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s6) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s7)) << 16)));
                            }
                            if (i17 >= -10) {
                                i21 = (i16 | 8388608) >> (1 - i17);
                                if ((i21 & 4096) != 0) {
                                    i21 += Segment.SIZE;
                                }
                                i19 = i21 >> 13;
                                i28 = 0;
                            } else {
                                i28 = 0;
                            }
                        }
                        i19 = 0;
                    }
                    i20 = (i14 << 15) | (i28 << 10) | i19;
                    short s8 = (short) i20;
                    if (f6 >= 0.0f) {
                    }
                    return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s6) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s8)) << 16)));
                }
                if (i3 >= -10) {
                    int i30 = (i27 | 8388608) >> (1 - i3);
                    if ((i30 & 4096) != 0) {
                        i30 += Segment.SIZE;
                    }
                    i4 = i30 >> 13;
                } else {
                    i4 = 0;
                }
                i3 = 0;
            }
        }
        i5 = i4 | (i25 << 15) | (i3 << 10);
        short s9 = (short) i5;
        fMo18261f = colorSpace.mo18261f(1);
        fMo18260e = colorSpace.mo18260e(1);
        if (f4 >= fMo18261f) {
            fMo18261f = f4;
        }
        if (fMo18261f <= fMo18260e) {
            fMo18260e = fMo18261f;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fMo18260e);
        i6 = iFloatToRawIntBits >>> 31;
        i7 = (iFloatToRawIntBits >>> 23) & 255;
        i8 = iFloatToRawIntBits & 8388607;
        if (i7 == 255) {
            if (i8 != 0) {
                i11 = 512;
            } else {
                i11 = 0;
            }
            i9 = 31;
        } else {
            i9 = i7 - 112;
            if (i9 >= 31) {
                i11 = 0;
                i9 = 49;
            } else {
                if (i9 <= 0) {
                    i10 = i8 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                    } else {
                        i11 = i10;
                    }
                    short s10 = (short) i12;
                    fMo18261f2 = colorSpace.mo18261f(2);
                    fMo18260e2 = colorSpace.mo18260e(2);
                    if (f5 >= fMo18261f2) {
                        fMo18261f2 = f5;
                    }
                    if (fMo18261f2 <= fMo18260e2) {
                        fMo18260e2 = fMo18261f2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo18260e2);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        i19 = i16 == 0 ? 0 : 512;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i28 = 49;
                        } else {
                            if (i17 <= 0) {
                                i18 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i20 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                                } else {
                                    i19 = i18;
                                    i28 = i17;
                                }
                                short s11 = (short) i20;
                                if (f6 >= 0.0f) {
                                }
                                return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s9) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s10) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s11)) << 16)));
                            }
                            if (i17 >= -10) {
                                i21 = (i16 | 8388608) >> (1 - i17);
                                if ((i21 & 4096) != 0) {
                                    i21 += Segment.SIZE;
                                }
                                i19 = i21 >> 13;
                                i28 = 0;
                            } else {
                                i28 = 0;
                            }
                        }
                        i19 = 0;
                    }
                    i20 = (i14 << 15) | (i28 << 10) | i19;
                    short s12 = (short) i20;
                    if (f6 >= 0.0f) {
                    }
                    return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s9) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s10) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s12)) << 16)));
                }
                if (i9 >= -10) {
                    i13 = (i8 | 8388608) >> (1 - i9);
                    if ((i13 & 4096) != 0) {
                        i13 += Segment.SIZE;
                    }
                    i11 = i13 >> 13;
                } else {
                    i11 = 0;
                }
                i9 = 0;
            }
        }
        i12 = i11 | (i6 << 15) | (i9 << 10);
        short s13 = (short) i12;
        fMo18261f2 = colorSpace.mo18261f(2);
        fMo18260e2 = colorSpace.mo18260e(2);
        if (f5 >= fMo18261f2) {
            fMo18261f2 = f5;
        }
        if (fMo18261f2 <= fMo18260e2) {
            fMo18260e2 = fMo18261f2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fMo18260e2);
        i14 = iFloatToRawIntBits2 >>> 31;
        i15 = (iFloatToRawIntBits2 >>> 23) & 255;
        i16 = 8388607 & iFloatToRawIntBits2;
        if (i15 == 255) {
            i19 = i16 == 0 ? 0 : 512;
        } else {
            i17 = i15 - 112;
            if (i17 >= 31) {
                i28 = 49;
            } else {
                if (i17 <= 0) {
                    i18 = i16 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i20 = (((i17 << 10) | i18) + 1) | (i14 << 15);
                    } else {
                        i19 = i18;
                        i28 = i17;
                    }
                    short s14 = (short) i20;
                    if (f6 >= 0.0f) {
                    }
                    return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s9) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s13) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s14)) << 16)));
                }
                if (i17 >= -10) {
                    i21 = (i16 | 8388608) >> (1 - i17);
                    if ((i21 & 4096) != 0) {
                        i21 += Segment.SIZE;
                    }
                    i19 = i21 >> 13;
                    i28 = 0;
                } else {
                    i28 = 0;
                }
            }
            i19 = 0;
        }
        i20 = (i14 << 15) | (i28 << 10) | i19;
        short s15 = (short) i20;
        if (f6 >= 0.0f) {
        }
        return Color.m17823i(ULong.m150752b((((long) iM18259d) & 63) | ((((long) ((int) (((f7 <= 1.0f ? f7 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s9) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) s13) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((WebSocketProtocol.PAYLOAD_SHORT_MAX & ((long) s15)) << 16)));
    }

    /* JADX INFO: renamed from: b */
    public static final long m17848b(int i3) {
        return Color.m17823i(ULong.m150752b(ULong.m150752b(i3) << 32));
    }

    /* JADX INFO: renamed from: c */
    public static final long m17849c(int i3, int i4, int i5, int i6) {
        return m17848b(((i3 & 255) << 16) | ((i6 & 255) << 24) | ((i4 & 255) << 8) | (i5 & 255));
    }

    /* JADX INFO: renamed from: d */
    public static final long m17850d(long j3) {
        return Color.m17823i(ULong.m150752b(j3 << 32));
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ long m17851e(int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            i6 = 255;
        }
        return m17849c(i3, i4, i5, i6);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x010d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX INFO: renamed from: f */
    public static final long m17852f(float f3, float f4, float f5, float f6, ColorSpace colorSpace) {
        int i3;
        int i4;
        int i5;
        int iFloatToRawIntBits;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iFloatToRawIntBits2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        if (colorSpace.getIsSrgb()) {
            return Color.m17823i(ULong.m150752b(ULong.m150752b((((((int) ((f6 * 255.0f) + 0.5f)) << 24) | (((int) ((f3 * 255.0f) + 0.5f)) << 16)) | (((int) ((f4 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f5) + 0.5f))) << 32));
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f3);
        int i20 = iFloatToRawIntBits3 >>> 31;
        int i21 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i22 = iFloatToRawIntBits3 & 8388607;
        int i23 = 0;
        if (i21 == 255) {
            i4 = i22 != 0 ? 512 : 0;
            i3 = 31;
        } else {
            i3 = i21 - 112;
            if (i3 >= 31) {
                i4 = 0;
                i3 = 49;
            } else {
                if (i3 > 0) {
                    int i24 = i22 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i5 = (((i3 << 10) | i24) + 1) | (i20 << 15);
                    } else {
                        i4 = i24;
                    }
                    short s2 = (short) i5;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f4);
                    i6 = iFloatToRawIntBits >>> 31;
                    i7 = (iFloatToRawIntBits >>> 23) & 255;
                    i8 = iFloatToRawIntBits & 8388607;
                    if (i7 == 255) {
                        if (i8 != 0) {
                            i11 = 512;
                        } else {
                            i11 = 0;
                        }
                        i9 = 31;
                    } else {
                        i9 = i7 - 112;
                        if (i9 >= 31) {
                            i11 = 0;
                            i9 = 49;
                        } else {
                            if (i9 <= 0) {
                                i10 = i8 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                                } else {
                                    i11 = i10;
                                }
                                short s3 = (short) i12;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
                                i14 = iFloatToRawIntBits2 >>> 31;
                                i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i16 = 8388607 & iFloatToRawIntBits2;
                                if (i15 == 255) {
                                    i23 = i16 == 0 ? 0 : 512;
                                    i17 = 31;
                                } else {
                                    i17 = i15 - 112;
                                    if (i17 >= 31) {
                                        i17 = 49;
                                    } else {
                                        if (i17 <= 0) {
                                            i23 = i16 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i18 = (((i17 << 10) | i23) + 1) | (i14 << 15);
                                            }
                                            return Color.m17823i(ULong.m150752b(((((long) s3) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
                                        }
                                        if (i17 >= -10) {
                                            i19 = (i16 | 8388608) >> (1 - i17);
                                            if ((i19 & 4096) != 0) {
                                                i19 += Segment.SIZE;
                                            }
                                            i23 = i19 >> 13;
                                        }
                                        i17 = 0;
                                    }
                                }
                                i18 = (i14 << 15) | (i17 << 10) | i23;
                                return Color.m17823i(ULong.m150752b(((((long) s3) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
                            }
                            if (i9 >= -10) {
                                i13 = (i8 | 8388608) >> (1 - i9);
                                if ((i13 & 4096) != 0) {
                                    i13 += Segment.SIZE;
                                }
                                i11 = i13 >> 13;
                            } else {
                                i11 = 0;
                            }
                            i9 = 0;
                        }
                    }
                    i12 = i11 | (i6 << 15) | (i9 << 10);
                    short s4 = (short) i12;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        i23 = i16 == 0 ? 0 : 512;
                        i17 = 31;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i17 = 49;
                        } else {
                            if (i17 <= 0) {
                                i23 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i17 << 10) | i23) + 1) | (i14 << 15);
                                }
                                return Color.m17823i(ULong.m150752b(((((long) s4) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
                            }
                            if (i17 >= -10) {
                                i19 = (i16 | 8388608) >> (1 - i17);
                                if ((i19 & 4096) != 0) {
                                    i19 += Segment.SIZE;
                                }
                                i23 = i19 >> 13;
                            }
                            i17 = 0;
                        }
                    }
                    i18 = (i14 << 15) | (i17 << 10) | i23;
                    return Color.m17823i(ULong.m150752b(((((long) s4) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s2) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
                }
                if (i3 >= -10) {
                    int i25 = (i22 | 8388608) >> (1 - i3);
                    if ((i25 & 4096) != 0) {
                        i25 += Segment.SIZE;
                    }
                    i4 = i25 >> 13;
                } else {
                    i4 = 0;
                }
                i3 = 0;
            }
        }
        i5 = i4 | (i20 << 15) | (i3 << 10);
        short s5 = (short) i5;
        iFloatToRawIntBits = Float.floatToRawIntBits(f4);
        i6 = iFloatToRawIntBits >>> 31;
        i7 = (iFloatToRawIntBits >>> 23) & 255;
        i8 = iFloatToRawIntBits & 8388607;
        if (i7 == 255) {
            if (i8 != 0) {
                i11 = 512;
            } else {
                i11 = 0;
            }
            i9 = 31;
        } else {
            i9 = i7 - 112;
            if (i9 >= 31) {
                i11 = 0;
                i9 = 49;
            } else {
                if (i9 <= 0) {
                    i10 = i8 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i12 = (((i9 << 10) | i10) + 1) | (i6 << 15);
                    } else {
                        i11 = i10;
                    }
                    short s6 = (short) i12;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
                    i14 = iFloatToRawIntBits2 >>> 31;
                    i15 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i16 = 8388607 & iFloatToRawIntBits2;
                    if (i15 == 255) {
                        i23 = i16 == 0 ? 0 : 512;
                        i17 = 31;
                    } else {
                        i17 = i15 - 112;
                        if (i17 >= 31) {
                            i17 = 49;
                        } else {
                            if (i17 <= 0) {
                                i23 = i16 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i17 << 10) | i23) + 1) | (i14 << 15);
                                }
                                return Color.m17823i(ULong.m150752b(((((long) s6) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s5) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
                            }
                            if (i17 >= -10) {
                                i19 = (i16 | 8388608) >> (1 - i17);
                                if ((i19 & 4096) != 0) {
                                    i19 += Segment.SIZE;
                                }
                                i23 = i19 >> 13;
                            }
                            i17 = 0;
                        }
                    }
                    i18 = (i14 << 15) | (i17 << 10) | i23;
                    return Color.m17823i(ULong.m150752b(((((long) s6) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s5) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
                }
                if (i9 >= -10) {
                    i13 = (i8 | 8388608) >> (1 - i9);
                    if ((i13 & 4096) != 0) {
                        i13 += Segment.SIZE;
                    }
                    i11 = i13 >> 13;
                } else {
                    i11 = 0;
                }
                i9 = 0;
            }
        }
        i12 = i11 | (i6 << 15) | (i9 << 10);
        short s7 = (short) i12;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f5);
        i14 = iFloatToRawIntBits2 >>> 31;
        i15 = (iFloatToRawIntBits2 >>> 23) & 255;
        i16 = 8388607 & iFloatToRawIntBits2;
        if (i15 == 255) {
            i23 = i16 == 0 ? 0 : 512;
            i17 = 31;
        } else {
            i17 = i15 - 112;
            if (i17 >= 31) {
                i17 = 49;
            } else {
                if (i17 <= 0) {
                    i23 = i16 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i18 = (((i17 << 10) | i23) + 1) | (i14 << 15);
                    }
                    return Color.m17823i(ULong.m150752b(((((long) s7) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s5) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
                }
                if (i17 >= -10) {
                    i19 = (i16 | 8388608) >> (1 - i17);
                    if ((i19 & 4096) != 0) {
                        i19 += Segment.SIZE;
                    }
                    i23 = i19 >> 13;
                }
                i17 = 0;
            }
        }
        i18 = (i14 << 15) | (i17 << 10) | i23;
        return Color.m17823i(ULong.m150752b(((((long) s7) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) s5) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) ((short) i18)) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f6, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) colorSpace.getId()) & 63)));
    }

    /* JADX INFO: renamed from: g */
    public static final long m17853g(long j3, long j4) {
        long jM17824j = Color.m17824j(j3, Color.m17831q(j4));
        float fM17829o = Color.m17829o(j4);
        float fM17829o2 = Color.m17829o(jM17824j);
        float f3 = 1.0f - fM17829o2;
        float f4 = (fM17829o * f3) + fM17829o2;
        return m17852f(f4 == 0.0f ? 0.0f : ((Color.m17833s(jM17824j) * fM17829o2) + ((Color.m17833s(j4) * fM17829o) * f3)) / f4, f4 == 0.0f ? 0.0f : ((Color.m17832r(jM17824j) * fM17829o2) + ((Color.m17832r(j4) * fM17829o) * f3)) / f4, f4 != 0.0f ? ((Color.m17830p(jM17824j) * fM17829o2) + ((Color.m17830p(j4) * fM17829o) * f3)) / f4 : 0.0f, f4, Color.m17831q(j4));
    }

    /* JADX INFO: renamed from: h */
    public static final long m17854h(long j3, long j4, float f3) {
        ColorSpace colorSpaceM18307t = ColorSpaces.f26761a.m18307t();
        long jM17824j = Color.m17824j(j3, colorSpaceM18307t);
        long jM17824j2 = Color.m17824j(j4, colorSpaceM18307t);
        float fM17829o = Color.m17829o(jM17824j);
        float fM17833s = Color.m17833s(jM17824j);
        float fM17832r = Color.m17832r(jM17824j);
        float fM17830p = Color.m17830p(jM17824j);
        float fM17829o2 = Color.m17829o(jM17824j2);
        float fM17833s2 = Color.m17833s(jM17824j2);
        float fM17832r2 = Color.m17832r(jM17824j2);
        float fM17830p2 = Color.m17830p(jM17824j2);
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        return Color.m17824j(m17852f(MathHelpersKt.m23731b(fM17833s, fM17833s2, f3), MathHelpersKt.m23731b(fM17832r, fM17832r2, f3), MathHelpersKt.m23731b(fM17830p, fM17830p2, f3), MathHelpersKt.m23731b(fM17829o, fM17829o2, f3), colorSpaceM18307t), Color.m17831q(j4));
    }

    /* JADX INFO: renamed from: i */
    public static final float m17855i(long j3) {
        ColorSpace colorSpaceM17831q = Color.m17831q(j3);
        if (!ColorModel.m18248f(colorSpaceM17831q.getModel(), ColorModel.INSTANCE.m18254b())) {
            InlineClassHelperKt.m17960a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) ColorModel.m18251i(colorSpaceM17831q.getModel())));
        }
        Intrinsics.m151742h(colorSpaceM17831q, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
        DoubleFunction doubleFunctionM18358I = ((Rgb) colorSpaceM17831q).getEotfFunc();
        float fMo18319a = (float) ((doubleFunctionM18358I.mo18319a(Color.m17833s(j3)) * 0.2126d) + (doubleFunctionM18358I.mo18319a(Color.m17832r(j3)) * 0.7152d) + (doubleFunctionM18358I.mo18319a(Color.m17830p(j3)) * 0.0722d));
        if (fMo18319a < 0.0f) {
            fMo18319a = 0.0f;
        }
        if (fMo18319a > 1.0f) {
            return 1.0f;
        }
        return fMo18319a;
    }

    /* JADX INFO: renamed from: j */
    public static final int m17856j(long j3) {
        return (int) ULong.m150752b(Color.m17824j(j3, ColorSpaces.f26761a.m18310w()) >>> 32);
    }
}
