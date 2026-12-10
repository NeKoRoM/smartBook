package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.monetization.ads.exo.drm.DrmInitData;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t */
/* JADX INFO: loaded from: classes11.dex */
public final class C22473t {

    /* JADX INFO: renamed from: a */
    private static final int[] f158537a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    private static final int[] f158538b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f158539c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    private static final int[] f158540d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    private static final int[] f158541e = {32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f */
    private static final int[] f158542f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @Nullable
        public final String f158543a;

        /* JADX INFO: renamed from: b */
        public final int f158544b;

        /* JADX INFO: renamed from: c */
        public final int f158545c;

        /* JADX INFO: renamed from: d */
        public final int f158546d;

        /* JADX INFO: renamed from: e */
        public final int f158547e;

        private a(@Nullable String str, int i3, int i4, int i5, int i6) {
            this.f158543a = str;
            this.f158545c = i3;
            this.f158544b = i4;
            this.f158546d = i5;
            this.f158547e = i6;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m140908a(int i3, int i4) {
        int i5 = i4 / 2;
        if (i3 < 0) {
            return -1;
        }
        int[] iArr = f158538b;
        if (i3 >= 3 || i4 < 0) {
            return -1;
        }
        int[] iArr2 = f158542f;
        if (i5 >= 19) {
            return -1;
        }
        int i6 = iArr[i3];
        if (i6 == 44100) {
            return ((i4 % 2) + iArr2[i5]) * 2;
        }
        int i7 = f158541e[i5];
        return i6 == 32000 ? i7 * 6 : i7 * 4;
    }

    /* JADX INFO: renamed from: a */
    public static int m140909a(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f158537a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: a */
    public static int m140910a(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b3 = bArr[4];
        return m140908a((b3 & 192) >> 6, b3 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX INFO: renamed from: a */
    public static k80 m140911a(ca1 ca1Var, String str, String str2, @Nullable DrmInitData drmInitData) {
        int i3 = f158538b[(ca1Var.m134782t() & PsExtractor.AUDIO_STREAM) >> 6];
        int iM134782t = ca1Var.m134782t();
        int i4 = f158540d[(iM134782t & 56) >> 3];
        if ((iM134782t & 4) != 0) {
            i4++;
        }
        return new k80.C21912a().m138031b(str).m138037e(MimeTypes.AUDIO_AC3).m138032c(i4).m138044l(i3).m138020a(drmInitData).m138035d(str2).m138026a();
    }

    /* JADX INFO: renamed from: a */
    public static a m140912a(ba1 ba1Var) {
        int i3;
        String str;
        int i4;
        int i5;
        int i6;
        int iM134269b;
        int i7;
        int i8;
        int i9;
        int i10;
        int iM134275e = ba1Var.m134275e();
        ba1Var.m134274d(40);
        boolean z2 = ba1Var.m134269b(5) > 10;
        ba1Var.m134272c(iM134275e);
        int i11 = -1;
        if (z2) {
            ba1Var.m134274d(16);
            int iM134269b2 = ba1Var.m134269b(2);
            if (iM134269b2 == 0) {
                i11 = 0;
            } else if (iM134269b2 == 1) {
                i11 = 1;
            } else if (iM134269b2 == 2) {
                i11 = 2;
            }
            ba1Var.m134274d(3);
            int iM134269b3 = (ba1Var.m134269b(11) + 1) * 2;
            int iM134269b4 = ba1Var.m134269b(2);
            if (iM134269b4 == 3) {
                i3 = f158539c[ba1Var.m134269b(2)];
                iM134269b = 3;
                i7 = 6;
            } else {
                iM134269b = ba1Var.m134269b(2);
                i7 = f158537a[iM134269b];
                i3 = f158538b[iM134269b4];
            }
            int i12 = i7 * 256;
            int iM134269b5 = ba1Var.m134269b(3);
            boolean zM134277f = ba1Var.m134277f();
            int i13 = f158540d[iM134269b5] + (zM134277f ? 1 : 0);
            ba1Var.m134274d(10);
            if (ba1Var.m134277f()) {
                ba1Var.m134274d(8);
            }
            if (iM134269b5 == 0) {
                ba1Var.m134274d(5);
                if (ba1Var.m134277f()) {
                    ba1Var.m134274d(8);
                }
            }
            if (i11 == 1 && ba1Var.m134277f()) {
                ba1Var.m134274d(16);
            }
            if (ba1Var.m134277f()) {
                if (iM134269b5 > 2) {
                    ba1Var.m134274d(2);
                }
                if ((iM134269b5 & 1) == 0 || iM134269b5 <= 2) {
                    i9 = 6;
                } else {
                    i9 = 6;
                    ba1Var.m134274d(6);
                }
                if ((iM134269b5 & 4) != 0) {
                    ba1Var.m134274d(i9);
                }
                if (zM134277f && ba1Var.m134277f()) {
                    ba1Var.m134274d(5);
                }
                if (i11 == 0) {
                    if (ba1Var.m134277f()) {
                        i10 = 6;
                        ba1Var.m134274d(6);
                    } else {
                        i10 = 6;
                    }
                    if (iM134269b5 == 0 && ba1Var.m134277f()) {
                        ba1Var.m134274d(i10);
                    }
                    if (ba1Var.m134277f()) {
                        ba1Var.m134274d(i10);
                    }
                    int iM134269b6 = ba1Var.m134269b(2);
                    if (iM134269b6 == 1) {
                        ba1Var.m134274d(5);
                    } else if (iM134269b6 == 2) {
                        ba1Var.m134274d(12);
                    } else if (iM134269b6 == 3) {
                        int iM134269b7 = ba1Var.m134269b(5);
                        if (ba1Var.m134277f()) {
                            ba1Var.m134274d(5);
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(4);
                            }
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(4);
                            }
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(4);
                            }
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(4);
                            }
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(4);
                            }
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(4);
                            }
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(4);
                            }
                            if (ba1Var.m134277f()) {
                                if (ba1Var.m134277f()) {
                                    ba1Var.m134274d(4);
                                }
                                if (ba1Var.m134277f()) {
                                    ba1Var.m134274d(4);
                                }
                            }
                        }
                        if (ba1Var.m134277f()) {
                            ba1Var.m134274d(5);
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(7);
                                if (ba1Var.m134277f()) {
                                    ba1Var.m134274d(8);
                                }
                            }
                        }
                        ba1Var.m134274d((iM134269b7 + 2) * 8);
                        ba1Var.m134271c();
                    }
                    if (iM134269b5 < 2) {
                        if (ba1Var.m134277f()) {
                            ba1Var.m134274d(14);
                        }
                        if (iM134269b5 == 0 && ba1Var.m134277f()) {
                            ba1Var.m134274d(14);
                        }
                    }
                    if (ba1Var.m134277f()) {
                        if (iM134269b == 0) {
                            ba1Var.m134274d(5);
                        } else {
                            for (int i14 = 0; i14 < i7; i14++) {
                                if (ba1Var.m134277f()) {
                                    ba1Var.m134274d(5);
                                }
                            }
                        }
                    }
                }
            }
            if (ba1Var.m134277f()) {
                ba1Var.m134274d(5);
                if (iM134269b5 == 2) {
                    ba1Var.m134274d(4);
                }
                if (iM134269b5 >= 6) {
                    ba1Var.m134274d(2);
                }
                if (ba1Var.m134277f()) {
                    ba1Var.m134274d(8);
                }
                if (iM134269b5 == 0 && ba1Var.m134277f()) {
                    ba1Var.m134274d(8);
                }
                if (iM134269b4 < 3) {
                    ba1Var.m134279h();
                }
            }
            if (i11 == 0 && iM134269b != 3) {
                ba1Var.m134279h();
            }
            if (i11 == 2 && (iM134269b == 3 || ba1Var.m134277f())) {
                i8 = 6;
                ba1Var.m134274d(6);
            } else {
                i8 = 6;
            }
            str = (ba1Var.m134277f() && ba1Var.m134269b(i8) == 1 && ba1Var.m134269b(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i6 = i12;
            i4 = iM134269b3;
            i5 = i13;
        } else {
            ba1Var.m134274d(32);
            int iM134269b8 = ba1Var.m134269b(2);
            String str2 = iM134269b8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iM140908a = m140908a(iM134269b8, ba1Var.m134269b(6));
            ba1Var.m134274d(8);
            int iM134269b9 = ba1Var.m134269b(3);
            if ((iM134269b9 & 1) != 0 && iM134269b9 != 1) {
                ba1Var.m134274d(2);
            }
            if ((iM134269b9 & 4) != 0) {
                ba1Var.m134274d(2);
            }
            if (iM134269b9 == 2) {
                ba1Var.m134274d(2);
            }
            i3 = iM134269b8 < 3 ? f158538b[iM134269b8] : -1;
            str = str2;
            i4 = iM140908a;
            i5 = f158540d[iM134269b9] + (ba1Var.m134277f() ? 1 : 0);
            i6 = 1536;
        }
        return new a(str, i5, i3, i4, i6);
    }

    /* JADX INFO: renamed from: b */
    public static k80 m140913b(ca1 ca1Var, String str, String str2, @Nullable DrmInitData drmInitData) {
        ca1Var.m134768f(2);
        int i3 = f158538b[(ca1Var.m134782t() & PsExtractor.AUDIO_STREAM) >> 6];
        int iM134782t = ca1Var.m134782t();
        int i4 = f158540d[(iM134782t & 14) >> 1];
        if ((iM134782t & 1) != 0) {
            i4++;
        }
        if (((ca1Var.m134782t() & 30) >> 1) > 0 && (2 & ca1Var.m134782t()) != 0) {
            i4 += 2;
        }
        return new k80.C21912a().m138031b(str).m138037e((ca1Var.m134753a() <= 0 || (ca1Var.m134782t() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC).m138032c(i4).m138044l(i3).m138020a(drmInitData).m138035d(str2).m138026a();
    }
}
