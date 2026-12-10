package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.bytedance.sdk.openadsdk.TTAdConstant;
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

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class Ac3Util {

    /* JADX INFO: renamed from: a */
    private static final int[] f43927a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    private static final int[] f43928b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f43929c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    private static final int[] f43930d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    private static final int[] f43931e = {32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f */
    private static final int[] f43932f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: loaded from: classes6.dex */
    public static final class SyncFrameInfo {

        /* JADX INFO: renamed from: a */
        public final String f43933a;

        /* JADX INFO: renamed from: b */
        public final int f43934b;

        /* JADX INFO: renamed from: c */
        public final int f43935c;

        /* JADX INFO: renamed from: d */
        public final int f43936d;

        /* JADX INFO: renamed from: e */
        public final int f43937e;

        /* JADX INFO: renamed from: f */
        public final int f43938f;

        /* JADX INFO: renamed from: g */
        public final int f43939g;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface StreamType {
        }

        private SyncFrameInfo(String str, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f43933a = str;
            this.f43934b = i3;
            this.f43936d = i4;
            this.f43935c = i5;
            this.f43937e = i6;
            this.f43938f = i7;
            this.f43939g = i8;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m37165a(int i3, int i4, int i5) {
        return (i3 * i4) / (i5 * 32);
    }

    /* JADX INFO: renamed from: b */
    public static int m37166b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i3 = iPosition; i3 <= iLimit; i3++) {
            if ((Util.m32943K(byteBuffer, i3 + 4) & (-2)) == -126718022) {
                return i3 - iPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private static int m37167c(int i3, int i4) {
        int i5 = i4 / 2;
        if (i3 < 0) {
            return -1;
        }
        int[] iArr = f43928b;
        if (i3 >= iArr.length || i4 < 0) {
            return -1;
        }
        int[] iArr2 = f43932f;
        if (i5 >= iArr2.length) {
            return -1;
        }
        int i6 = iArr[i3];
        if (i6 == 44100) {
            return (iArr2[i5] + (i4 % 2)) * 2;
        }
        int i7 = f43931e[i5];
        return i6 == 32000 ? i7 * 6 : i7 * 4;
    }

    /* JADX INFO: renamed from: d */
    public static Format m37168d(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m32821m(parsableByteArray);
        int i3 = f43928b[parsableBitArray.m32816h(2)];
        parsableBitArray.m32826r(8);
        int i4 = f43930d[parsableBitArray.m32816h(3)];
        if (parsableBitArray.m32816h(1) != 0) {
            i4++;
        }
        int i5 = f43931e[parsableBitArray.m32816h(5)] * 1000;
        parsableBitArray.m32811c();
        parsableByteArray.m32852U(parsableBitArray.m32812d());
        return new Format.Builder().m31897W(str).m31909i0(MimeTypes.AUDIO_AC3).m31885K(i4).m31910j0(i3).m31891Q(drmInitData).m31900Z(str2).m31884J(i5).m31904d0(i5).m31882H();
    }

    /* JADX INFO: renamed from: e */
    public static int m37169e(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f43927a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: f */
    public static SyncFrameInfo m37170f(ParsableBitArray parsableBitArray) {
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
        int iM32813e = parsableBitArray.m32813e();
        parsableBitArray.m32826r(40);
        boolean z2 = parsableBitArray.m32816h(5) > 10;
        parsableBitArray.m32824p(iM32813e);
        int i15 = -1;
        if (z2) {
            parsableBitArray.m32826r(16);
            int iM32816h = parsableBitArray.m32816h(2);
            if (iM32816h == 0) {
                i15 = 0;
            } else if (iM32816h == 1) {
                i15 = 1;
            } else if (iM32816h == 2) {
                i15 = 2;
            }
            parsableBitArray.m32826r(3);
            int iM32816h2 = (parsableBitArray.m32816h(11) + 1) * 2;
            int iM32816h3 = parsableBitArray.m32816h(2);
            if (iM32816h3 == 3) {
                i10 = f43929c[parsableBitArray.m32816h(2)];
                i9 = 3;
                i11 = 6;
            } else {
                int iM32816h4 = parsableBitArray.m32816h(2);
                int i16 = f43927a[iM32816h4];
                i9 = iM32816h4;
                i10 = f43928b[iM32816h3];
                i11 = i16;
            }
            int i17 = i11 * 256;
            int iM37165a = m37165a(iM32816h2, i10, i11);
            int iM32816h5 = parsableBitArray.m32816h(3);
            boolean zM32815g = parsableBitArray.m32815g();
            int i18 = f43930d[iM32816h5] + (zM32815g ? 1 : 0);
            parsableBitArray.m32826r(10);
            if (parsableBitArray.m32815g()) {
                parsableBitArray.m32826r(8);
            }
            if (iM32816h5 == 0) {
                parsableBitArray.m32826r(5);
                if (parsableBitArray.m32815g()) {
                    parsableBitArray.m32826r(8);
                }
            }
            if (i15 == 1 && parsableBitArray.m32815g()) {
                parsableBitArray.m32826r(16);
            }
            if (parsableBitArray.m32815g()) {
                if (iM32816h5 > 2) {
                    parsableBitArray.m32826r(2);
                }
                if ((iM32816h5 & 1) == 0 || iM32816h5 <= 2) {
                    i13 = 6;
                } else {
                    i13 = 6;
                    parsableBitArray.m32826r(6);
                }
                if ((iM32816h5 & 4) != 0) {
                    parsableBitArray.m32826r(i13);
                }
                if (zM32815g && parsableBitArray.m32815g()) {
                    parsableBitArray.m32826r(5);
                }
                if (i15 == 0) {
                    if (parsableBitArray.m32815g()) {
                        i14 = 6;
                        parsableBitArray.m32826r(6);
                    } else {
                        i14 = 6;
                    }
                    if (iM32816h5 == 0 && parsableBitArray.m32815g()) {
                        parsableBitArray.m32826r(i14);
                    }
                    if (parsableBitArray.m32815g()) {
                        parsableBitArray.m32826r(i14);
                    }
                    int iM32816h6 = parsableBitArray.m32816h(2);
                    if (iM32816h6 == 1) {
                        parsableBitArray.m32826r(5);
                    } else if (iM32816h6 == 2) {
                        parsableBitArray.m32826r(12);
                    } else if (iM32816h6 == 3) {
                        int iM32816h7 = parsableBitArray.m32816h(5);
                        if (parsableBitArray.m32815g()) {
                            parsableBitArray.m32826r(5);
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(4);
                            }
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(4);
                            }
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(4);
                            }
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(4);
                            }
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(4);
                            }
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(4);
                            }
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(4);
                            }
                            if (parsableBitArray.m32815g()) {
                                if (parsableBitArray.m32815g()) {
                                    parsableBitArray.m32826r(4);
                                }
                                if (parsableBitArray.m32815g()) {
                                    parsableBitArray.m32826r(4);
                                }
                            }
                        }
                        if (parsableBitArray.m32815g()) {
                            parsableBitArray.m32826r(5);
                            if (parsableBitArray.m32815g()) {
                                parsableBitArray.m32826r(7);
                                if (parsableBitArray.m32815g()) {
                                    parsableBitArray.m32826r(8);
                                }
                            }
                        }
                        parsableBitArray.m32826r((iM32816h7 + 2) * 8);
                        parsableBitArray.m32811c();
                    }
                    if (iM32816h5 < 2) {
                        if (parsableBitArray.m32815g()) {
                            parsableBitArray.m32826r(14);
                        }
                        if (iM32816h5 == 0 && parsableBitArray.m32815g()) {
                            parsableBitArray.m32826r(14);
                        }
                    }
                    if (parsableBitArray.m32815g()) {
                        if (i9 == 0) {
                            parsableBitArray.m32826r(5);
                        } else {
                            for (int i19 = 0; i19 < i11; i19++) {
                                if (parsableBitArray.m32815g()) {
                                    parsableBitArray.m32826r(5);
                                }
                            }
                        }
                    }
                }
            }
            if (parsableBitArray.m32815g()) {
                parsableBitArray.m32826r(5);
                if (iM32816h5 == 2) {
                    parsableBitArray.m32826r(4);
                }
                if (iM32816h5 >= 6) {
                    parsableBitArray.m32826r(2);
                }
                if (parsableBitArray.m32815g()) {
                    parsableBitArray.m32826r(8);
                }
                if (iM32816h5 == 0 && parsableBitArray.m32815g()) {
                    parsableBitArray.m32826r(8);
                }
                if (iM32816h3 < 3) {
                    parsableBitArray.m32825q();
                }
            }
            if (i15 == 0 && i9 != 3) {
                parsableBitArray.m32825q();
            }
            if (i15 == 2 && (i9 == 3 || parsableBitArray.m32815g())) {
                i12 = 6;
                parsableBitArray.m32826r(6);
            } else {
                i12 = 6;
            }
            str = (parsableBitArray.m32815g() && parsableBitArray.m32816h(i12) == 1 && parsableBitArray.m32816h(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i7 = i15;
            i8 = i17;
            i4 = iM32816h2;
            i5 = i10;
            i3 = iM37165a;
            i6 = i18;
        } else {
            parsableBitArray.m32826r(32);
            int iM32816h8 = parsableBitArray.m32816h(2);
            String str2 = iM32816h8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iM32816h9 = parsableBitArray.m32816h(6);
            int i20 = f43931e[iM32816h9 / 2] * 1000;
            int iM37167c = m37167c(iM32816h8, iM32816h9);
            parsableBitArray.m32826r(8);
            int iM32816h10 = parsableBitArray.m32816h(3);
            if ((iM32816h10 & 1) != 0 && iM32816h10 != 1) {
                parsableBitArray.m32826r(2);
            }
            if ((iM32816h10 & 4) != 0) {
                parsableBitArray.m32826r(2);
            }
            if (iM32816h10 == 2) {
                parsableBitArray.m32826r(2);
            }
            int[] iArr = f43928b;
            str = str2;
            i3 = i20;
            i4 = iM37167c;
            i5 = iM32816h8 < iArr.length ? iArr[iM32816h8] : -1;
            i6 = f43930d[iM32816h10] + (parsableBitArray.m32815g() ? 1 : 0);
            i7 = -1;
            i8 = 1536;
        }
        return new SyncFrameInfo(str, i7, i6, i5, i4, i8, i3);
    }

    /* JADX INFO: renamed from: g */
    public static int m37171g(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b3 = bArr[4];
        return m37167c((b3 & 192) >> 6, b3 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX INFO: renamed from: h */
    public static Format m37172h(ParsableByteArray parsableByteArray, String str, String str2, DrmInitData drmInitData) {
        String str3;
        ParsableBitArray parsableBitArray = new ParsableBitArray();
        parsableBitArray.m32821m(parsableByteArray);
        int iM32816h = parsableBitArray.m32816h(13) * 1000;
        parsableBitArray.m32826r(3);
        int i3 = f43928b[parsableBitArray.m32816h(2)];
        parsableBitArray.m32826r(10);
        int i4 = f43930d[parsableBitArray.m32816h(3)];
        if (parsableBitArray.m32816h(1) != 0) {
            i4++;
        }
        parsableBitArray.m32826r(3);
        int iM32816h2 = parsableBitArray.m32816h(4);
        parsableBitArray.m32826r(1);
        if (iM32816h2 > 0) {
            parsableBitArray.m32826r(6);
            if (parsableBitArray.m32816h(1) != 0) {
                i4 += 2;
            }
            parsableBitArray.m32826r(1);
        }
        if (parsableBitArray.m32810b() > 7) {
            parsableBitArray.m32826r(7);
            if (parsableBitArray.m32816h(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
            } else {
                str3 = MimeTypes.AUDIO_E_AC3;
            }
        } else {
            str3 = MimeTypes.AUDIO_E_AC3;
        }
        parsableBitArray.m32811c();
        parsableByteArray.m32852U(parsableBitArray.m32812d());
        return new Format.Builder().m31897W(str).m31909i0(str3).m31885K(i4).m31910j0(i3).m31891Q(drmInitData).m31900Z(str2).m31904d0(iM32816h).m31882H();
    }

    /* JADX INFO: renamed from: i */
    public static int m37173i(ByteBuffer byteBuffer, int i3) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i3) + ((byteBuffer.get((byteBuffer.position() + i3) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* JADX INFO: renamed from: j */
    public static int m37174j(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b3 = bArr[7];
            if ((b3 & 254) == 186) {
                return 40 << ((bArr[(b3 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }
}
