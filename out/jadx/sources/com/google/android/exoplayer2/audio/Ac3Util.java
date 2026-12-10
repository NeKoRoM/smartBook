package com.google.android.exoplayer2.audio;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class Ac3Util {

    /* JADX INFO: renamed from: a */
    private static final int[] f74582a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    private static final int[] f74583b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f74584c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    private static final int[] f74585d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    private static final int[] f74586e = {32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f */
    private static final int[] f74587f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: loaded from: classes7.dex */
    public static final class SyncFrameInfo {

        /* JADX INFO: renamed from: a */
        public final String f74588a;

        /* JADX INFO: renamed from: b */
        public final int f74589b;

        /* JADX INFO: renamed from: c */
        public final int f74590c;

        /* JADX INFO: renamed from: d */
        public final int f74591d;

        /* JADX INFO: renamed from: e */
        public final int f74592e;

        /* JADX INFO: renamed from: f */
        public final int f74593f;

        /* JADX INFO: renamed from: g */
        public final int f74594g;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface StreamType {
        }

        private SyncFrameInfo(String str, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f74588a = str;
            this.f74589b = i3;
            this.f74591d = i4;
            this.f74590c = i5;
            this.f74592e = i6;
            this.f74593f = i7;
            this.f74594g = i8;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m68649a(int i3, int i4, int i5) {
        return (i3 * i4) / (i5 * 32);
    }

    /* JADX INFO: renamed from: b */
    public static int m68650b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i3 = iPosition; i3 <= iLimit; i3++) {
            if ((Util.m73973I(byteBuffer, i3 + 4) & (-2)) == -126718022) {
                return i3 - iPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private static int m68651c(int i3, int i4) {
        int i5 = i4 / 2;
        if (i3 < 0) {
            return -1;
        }
        int[] iArr = f74583b;
        if (i3 >= iArr.length || i4 < 0) {
            return -1;
        }
        int[] iArr2 = f74587f;
        if (i5 >= iArr2.length) {
            return -1;
        }
        int i6 = iArr[i3];
        if (i6 == 44100) {
            return (iArr2[i5] + (i4 % 2)) * 2;
        }
        int i7 = f74586e[i5];
        return i6 == 32000 ? i7 * 6 : i7 * 4;
    }

    /* JADX INFO: renamed from: d */
    public static Format m68652d(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m73822m(parsableByteArray);
        int i3 = f74583b[parsableBitArray.m73817h(2)];
        parsableBitArray.m73827r(8);
        int i4 = f74585d[parsableBitArray.m73817h(3)];
        if (parsableBitArray.m73817h(1) != 0) {
            i4++;
        }
        int i5 = f74586e[parsableBitArray.m73817h(5)] * 1000;
        parsableBitArray.m73812c();
        parsableByteArray.m73853U(parsableBitArray.m73813d());
        return new Format.Builder().m67622U(str).m67634g0(MimeTypes.AUDIO_AC3).m67611J(i4).m67635h0(i3).m67616O(drmInitData).m67625X(str2).m67610I(i5).m67629b0(i5).m67608G();
    }

    /* JADX INFO: renamed from: e */
    public static int m68653e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f74582a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: f */
    public static SyncFrameInfo m68654f(ParsableBitArray parsableBitArray) {
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int iM73814e = parsableBitArray.m73814e();
        parsableBitArray.m73827r(40);
        boolean z2 = parsableBitArray.m73817h(5) > 10;
        parsableBitArray.m73825p(iM73814e);
        int i15 = -1;
        if (z2) {
            parsableBitArray.m73827r(16);
            int iM73817h = parsableBitArray.m73817h(2);
            if (iM73817h == 0) {
                i15 = 0;
            } else if (iM73817h == 1) {
                i15 = 1;
            } else if (iM73817h == 2) {
                i15 = 2;
            }
            parsableBitArray.m73827r(3);
            int iM73817h2 = (parsableBitArray.m73817h(11) + 1) * 2;
            int iM73817h3 = parsableBitArray.m73817h(2);
            if (iM73817h3 == 3) {
                i10 = f74584c[parsableBitArray.m73817h(2)];
                i9 = 3;
                i11 = 6;
            } else {
                int iM73817h4 = parsableBitArray.m73817h(2);
                int i16 = f74582a[iM73817h4];
                i9 = iM73817h4;
                i10 = f74583b[iM73817h3];
                i11 = i16;
            }
            int i17 = i11 * 256;
            int iM68649a = m68649a(iM73817h2, i10, i11);
            int iM73817h5 = parsableBitArray.m73817h(3);
            boolean zM73816g = parsableBitArray.m73816g();
            int i18 = f74585d[iM73817h5] + (zM73816g ? 1 : 0);
            parsableBitArray.m73827r(10);
            if (parsableBitArray.m73816g()) {
                parsableBitArray.m73827r(8);
            }
            if (iM73817h5 == 0) {
                parsableBitArray.m73827r(5);
                if (parsableBitArray.m73816g()) {
                    parsableBitArray.m73827r(8);
                }
            }
            if (i15 == 1 && parsableBitArray.m73816g()) {
                parsableBitArray.m73827r(16);
            }
            if (parsableBitArray.m73816g()) {
                if (iM73817h5 > 2) {
                    parsableBitArray.m73827r(2);
                }
                if ((iM73817h5 & 1) == 0 || iM73817h5 <= 2) {
                    i13 = 6;
                } else {
                    i13 = 6;
                    parsableBitArray.m73827r(6);
                }
                if ((iM73817h5 & 4) != 0) {
                    parsableBitArray.m73827r(i13);
                }
                if (zM73816g && parsableBitArray.m73816g()) {
                    parsableBitArray.m73827r(5);
                }
                if (i15 == 0) {
                    if (parsableBitArray.m73816g()) {
                        i14 = 6;
                        parsableBitArray.m73827r(6);
                    } else {
                        i14 = 6;
                    }
                    if (iM73817h5 == 0 && parsableBitArray.m73816g()) {
                        parsableBitArray.m73827r(i14);
                    }
                    if (parsableBitArray.m73816g()) {
                        parsableBitArray.m73827r(i14);
                    }
                    int iM73817h6 = parsableBitArray.m73817h(2);
                    if (iM73817h6 == 1) {
                        parsableBitArray.m73827r(5);
                    } else if (iM73817h6 == 2) {
                        parsableBitArray.m73827r(12);
                    } else if (iM73817h6 == 3) {
                        int iM73817h7 = parsableBitArray.m73817h(5);
                        if (parsableBitArray.m73816g()) {
                            parsableBitArray.m73827r(5);
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(4);
                            }
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(4);
                            }
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(4);
                            }
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(4);
                            }
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(4);
                            }
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(4);
                            }
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(4);
                            }
                            if (parsableBitArray.m73816g()) {
                                if (parsableBitArray.m73816g()) {
                                    parsableBitArray.m73827r(4);
                                }
                                if (parsableBitArray.m73816g()) {
                                    parsableBitArray.m73827r(4);
                                }
                            }
                        }
                        if (parsableBitArray.m73816g()) {
                            parsableBitArray.m73827r(5);
                            if (parsableBitArray.m73816g()) {
                                parsableBitArray.m73827r(7);
                                if (parsableBitArray.m73816g()) {
                                    parsableBitArray.m73827r(8);
                                }
                            }
                        }
                        parsableBitArray.m73827r((iM73817h7 + 2) * 8);
                        parsableBitArray.m73812c();
                    }
                    if (iM73817h5 < 2) {
                        if (parsableBitArray.m73816g()) {
                            parsableBitArray.m73827r(14);
                        }
                        if (iM73817h5 == 0 && parsableBitArray.m73816g()) {
                            parsableBitArray.m73827r(14);
                        }
                    }
                    if (parsableBitArray.m73816g()) {
                        if (i9 == 0) {
                            parsableBitArray.m73827r(5);
                        } else {
                            for (int i19 = 0; i19 < i11; i19++) {
                                if (parsableBitArray.m73816g()) {
                                    parsableBitArray.m73827r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (parsableBitArray.m73816g()) {
                parsableBitArray.m73827r(5);
                if (iM73817h5 == 2) {
                    parsableBitArray.m73827r(4);
                }
                if (iM73817h5 >= 6) {
                    parsableBitArray.m73827r(2);
                }
                if (parsableBitArray.m73816g()) {
                    parsableBitArray.m73827r(8);
                }
                if (iM73817h5 == 0 && parsableBitArray.m73816g()) {
                    parsableBitArray.m73827r(8);
                }
                if (iM73817h3 < 3) {
                    parsableBitArray.m73826q();
                }
            }
            if (i15 == 0 && i9 != 3) {
                parsableBitArray.m73826q();
            }
            if (i15 == 2 && (i9 == 3 || parsableBitArray.m73816g())) {
                i12 = 6;
                parsableBitArray.m73827r(6);
            } else {
                i12 = 6;
            }
            str = (parsableBitArray.m73816g() && parsableBitArray.m73817h(i12) == 1 && parsableBitArray.m73817h(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i7 = i15;
            i8 = i17;
            i4 = iM73817h2;
            i5 = i10;
            i3 = iM68649a;
            i6 = i18;
        } else {
            parsableBitArray.m73827r(32);
            int iM73817h8 = parsableBitArray.m73817h(2);
            String str2 = iM73817h8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iM73817h9 = parsableBitArray.m73817h(6);
            int i20 = f74586e[iM73817h9 / 2] * 1000;
            int iM68651c = m68651c(iM73817h8, iM73817h9);
            parsableBitArray.m73827r(8);
            int iM73817h10 = parsableBitArray.m73817h(3);
            if ((iM73817h10 & 1) != 0 && iM73817h10 != 1) {
                parsableBitArray.m73827r(2);
            }
            if ((iM73817h10 & 4) != 0) {
                parsableBitArray.m73827r(2);
            }
            if (iM73817h10 == 2) {
                parsableBitArray.m73827r(2);
            }
            int[] iArr = f74583b;
            str = str2;
            i3 = i20;
            i4 = iM68651c;
            i5 = iM73817h8 < iArr.length ? iArr[iM73817h8] : -1;
            i6 = f74585d[iM73817h10] + (parsableBitArray.m73816g() ? 1 : 0);
            i7 = -1;
            i8 = 1536;
        }
        return new SyncFrameInfo(str, i7, i6, i5, i4, i8, i3);
    }

    /* JADX INFO: renamed from: g */
    public static int m68655g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b3 = bArr[4];
        return m68651c((b3 & 192) >> 6, b3 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: h */
    public static Format m68656h(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        String str3;
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m73822m(parsableByteArray);
        int iM73817h = parsableBitArray.m73817h(13) * 1000;
        parsableBitArray.m73827r(3);
        int i3 = f74583b[parsableBitArray.m73817h(2)];
        parsableBitArray.m73827r(10);
        int i4 = f74585d[parsableBitArray.m73817h(3)];
        if (parsableBitArray.m73817h(1) != 0) {
            i4++;
        }
        parsableBitArray.m73827r(3);
        int iM73817h2 = parsableBitArray.m73817h(4);
        parsableBitArray.m73827r(1);
        if (iM73817h2 > 0) {
            parsableBitArray.m73827r(6);
            if (parsableBitArray.m73817h(1) != 0) {
                i4 += 2;
            }
            parsableBitArray.m73827r(1);
        }
        if (parsableBitArray.m73811b() > 7) {
            parsableBitArray.m73827r(7);
            if (parsableBitArray.m73817h(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
            } else {
                str3 = MimeTypes.AUDIO_E_AC3;
            }
        } else {
            str3 = MimeTypes.AUDIO_E_AC3;
        }
        parsableBitArray.m73812c();
        parsableByteArray.m73853U(parsableBitArray.m73813d());
        return new Format.Builder().m67622U(str).m67634g0(str3).m67611J(i4).m67635h0(i3).m67616O(drmInitData).m67625X(str2).m67629b0(iM73817h).m67608G();
    }

    /* JADX INFO: renamed from: i */
    public static int m68657i(ByteBuffer byteBuffer, int i3) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i3) + ((byteBuffer.get((byteBuffer.position() + i3) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* JADX INFO: renamed from: j */
    public static int m68658j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b3 = bArr[7];
            if ((b3 & 254) == 186) {
                return 40 << ((bArr[(b3 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
