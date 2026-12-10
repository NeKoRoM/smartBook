package com.applovin.impl;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: renamed from: com.applovin.impl.k */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC4529k {

    /* JADX INFO: renamed from: a */
    private static final int[] f55609a = {1, 2, 3, 6};

    /* JADX INFO: renamed from: b */
    private static final int[] f55610b = {48000, 44100, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f55611c = {24000, 22050, 16000};

    /* JADX INFO: renamed from: d */
    private static final int[] f55612d = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: e */
    private static final int[] f55613e = {32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: f */
    private static final int[] f55614f = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: com.applovin.impl.k$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f55615a;

        /* JADX INFO: renamed from: b */
        public final int f55616b;

        /* JADX INFO: renamed from: c */
        public final int f55617c;

        /* JADX INFO: renamed from: d */
        public final int f55618d;

        /* JADX INFO: renamed from: e */
        public final int f55619e;

        /* JADX INFO: renamed from: f */
        public final int f55620f;

        private b(String str, int i3, int i4, int i5, int i6, int i7) {
            this.f55615a = str;
            this.f55616b = i3;
            this.f55618d = i4;
            this.f55617c = i5;
            this.f55619e = i6;
            this.f55620f = i7;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m49145a(int i3, int i4) {
        int i5 = i4 / 2;
        if (i3 < 0) {
            return -1;
        }
        int[] iArr = f55610b;
        if (i3 >= iArr.length || i4 < 0) {
            return -1;
        }
        int[] iArr2 = f55614f;
        if (i5 >= iArr2.length) {
            return -1;
        }
        int i6 = iArr[i3];
        if (i6 == 44100) {
            return (iArr2[i5] + (i4 % 2)) * 2;
        }
        int i7 = f55613e[i5];
        return i6 == 32000 ? i7 * 6 : i7 * 4;
    }

    /* JADX INFO: renamed from: a */
    public static int m49146a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit() - 10;
        for (int i3 = iPosition; i3 <= iLimit; i3++) {
            if ((AbstractC5288xp.m53918a(byteBuffer, i3 + 4) & (-2)) == -126718022) {
                return i3 - iPosition;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m49147a(ByteBuffer byteBuffer, int i3) {
        return 40 << ((byteBuffer.get((byteBuffer.position() + i3) + ((byteBuffer.get((byteBuffer.position() + i3) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7);
    }

    /* JADX INFO: renamed from: a */
    public static int m49148a(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) > 10) {
            return (((bArr[3] & 255) | ((bArr[2] & 7) << 8)) + 1) * 2;
        }
        byte b3 = bArr[4];
        return m49145a((b3 & 192) >> 6, b3 & Utf8.REPLACEMENT_BYTE);
    }

    /* JADX INFO: renamed from: a */
    public static C4318e9 m49149a(C4177ah c4177ah, String str, String str2, C5269x6 c5269x6) {
        int i3 = f55610b[(c4177ah.m46111w() & PsExtractor.AUDIO_STREAM) >> 6];
        int iM46111w = c4177ah.m46111w();
        int i4 = f55612d[(iM46111w & 56) >> 3];
        if ((iM46111w & 4) != 0) {
            i4++;
        }
        return new C4318e9.b().m47554c(str).m47560f(MimeTypes.AUDIO_AC3).m47553c(i4).m47568n(i3).m47545a(c5269x6).m47558e(str2).m47549a();
    }

    /* JADX INFO: renamed from: a */
    public static b m49150a(C5353zg c5353zg) {
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int iM54469a;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iM54483e = c5353zg.m54483e();
        c5353zg.m54482d(40);
        boolean z2 = c5353zg.m54469a(5) > 10;
        c5353zg.m54480c(iM54483e);
        int i13 = -1;
        if (z2) {
            c5353zg.m54482d(16);
            int iM54469a2 = c5353zg.m54469a(2);
            if (iM54469a2 == 0) {
                i13 = 0;
            } else if (iM54469a2 == 1) {
                i13 = 1;
            } else if (iM54469a2 == 2) {
                i13 = 2;
            }
            c5353zg.m54482d(3);
            int iM54469a3 = (c5353zg.m54469a(11) + 1) * 2;
            int iM54469a4 = c5353zg.m54469a(2);
            if (iM54469a4 == 3) {
                i9 = f55611c[c5353zg.m54469a(2)];
                iM54469a = 3;
                i8 = 6;
            } else {
                iM54469a = c5353zg.m54469a(2);
                i8 = f55609a[iM54469a];
                i9 = f55610b[iM54469a4];
            }
            int i14 = i8 * 256;
            int iM54469a5 = c5353zg.m54469a(3);
            boolean zM54485f = c5353zg.m54485f();
            int i15 = f55612d[iM54469a5] + (zM54485f ? 1 : 0);
            c5353zg.m54482d(10);
            if (c5353zg.m54485f()) {
                c5353zg.m54482d(8);
            }
            if (iM54469a5 == 0) {
                c5353zg.m54482d(5);
                if (c5353zg.m54485f()) {
                    c5353zg.m54482d(8);
                }
            }
            if (i13 == 1 && c5353zg.m54485f()) {
                c5353zg.m54482d(16);
            }
            if (c5353zg.m54485f()) {
                if (iM54469a5 > 2) {
                    c5353zg.m54482d(2);
                }
                if ((iM54469a5 & 1) == 0 || iM54469a5 <= 2) {
                    i11 = 6;
                } else {
                    i11 = 6;
                    c5353zg.m54482d(6);
                }
                if ((iM54469a5 & 4) != 0) {
                    c5353zg.m54482d(i11);
                }
                if (zM54485f && c5353zg.m54485f()) {
                    c5353zg.m54482d(5);
                }
                if (i13 == 0) {
                    if (c5353zg.m54485f()) {
                        i12 = 6;
                        c5353zg.m54482d(6);
                    } else {
                        i12 = 6;
                    }
                    if (iM54469a5 == 0 && c5353zg.m54485f()) {
                        c5353zg.m54482d(i12);
                    }
                    if (c5353zg.m54485f()) {
                        c5353zg.m54482d(i12);
                    }
                    int iM54469a6 = c5353zg.m54469a(2);
                    if (iM54469a6 == 1) {
                        c5353zg.m54482d(5);
                    } else if (iM54469a6 == 2) {
                        c5353zg.m54482d(12);
                    } else if (iM54469a6 == 3) {
                        int iM54469a7 = c5353zg.m54469a(5);
                        if (c5353zg.m54485f()) {
                            c5353zg.m54482d(5);
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(4);
                            }
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(4);
                            }
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(4);
                            }
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(4);
                            }
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(4);
                            }
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(4);
                            }
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(4);
                            }
                            if (c5353zg.m54485f()) {
                                if (c5353zg.m54485f()) {
                                    c5353zg.m54482d(4);
                                }
                                if (c5353zg.m54485f()) {
                                    c5353zg.m54482d(4);
                                }
                            }
                        }
                        if (c5353zg.m54485f()) {
                            c5353zg.m54482d(5);
                            if (c5353zg.m54485f()) {
                                c5353zg.m54482d(7);
                                if (c5353zg.m54485f()) {
                                    c5353zg.m54482d(8);
                                }
                            }
                        }
                        c5353zg.m54482d((iM54469a7 + 2) * 8);
                        c5353zg.m54479c();
                    }
                    if (iM54469a5 < 2) {
                        if (c5353zg.m54485f()) {
                            c5353zg.m54482d(14);
                        }
                        if (iM54469a5 == 0 && c5353zg.m54485f()) {
                            c5353zg.m54482d(14);
                        }
                    }
                    if (c5353zg.m54485f()) {
                        if (iM54469a == 0) {
                            c5353zg.m54482d(5);
                        } else {
                            for (int i16 = 0; i16 < i8; i16++) {
                                if (c5353zg.m54485f()) {
                                    c5353zg.m54482d(5);
                                }
                            }
                        }
                    }
                }
            }
            if (c5353zg.m54485f()) {
                c5353zg.m54482d(5);
                if (iM54469a5 == 2) {
                    c5353zg.m54482d(4);
                }
                if (iM54469a5 >= 6) {
                    c5353zg.m54482d(2);
                }
                if (c5353zg.m54485f()) {
                    c5353zg.m54482d(8);
                }
                if (iM54469a5 == 0 && c5353zg.m54485f()) {
                    c5353zg.m54482d(8);
                }
                if (iM54469a4 < 3) {
                    c5353zg.m54486g();
                }
            }
            if (i13 == 0 && iM54469a != 3) {
                c5353zg.m54486g();
            }
            if (i13 == 2 && (iM54469a == 3 || c5353zg.m54485f())) {
                i10 = 6;
                c5353zg.m54482d(6);
            } else {
                i10 = 6;
            }
            str = (c5353zg.m54485f() && c5353zg.m54469a(i10) == 1 && c5353zg.m54469a(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i6 = i13;
            i7 = i14;
            i3 = iM54469a3;
            i4 = i9;
            i5 = i15;
        } else {
            c5353zg.m54482d(32);
            int iM54469a8 = c5353zg.m54469a(2);
            String str2 = iM54469a8 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iM49145a = m49145a(iM54469a8, c5353zg.m54469a(6));
            c5353zg.m54482d(8);
            int iM54469a9 = c5353zg.m54469a(3);
            if ((iM54469a9 & 1) != 0 && iM54469a9 != 1) {
                c5353zg.m54482d(2);
            }
            if ((iM54469a9 & 4) != 0) {
                c5353zg.m54482d(2);
            }
            if (iM54469a9 == 2) {
                c5353zg.m54482d(2);
            }
            int[] iArr = f55610b;
            str = str2;
            i3 = iM49145a;
            i4 = iM54469a8 < iArr.length ? iArr[iM54469a8] : -1;
            i5 = f55612d[iM54469a9] + (c5353zg.m54485f() ? 1 : 0);
            i6 = -1;
            i7 = 1536;
        }
        return new b(str, i6, i5, i4, i3, i7);
    }

    /* JADX INFO: renamed from: b */
    public static int m49151b(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return f55609a[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    /* JADX INFO: renamed from: b */
    public static int m49152b(byte[] bArr) {
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b3 = bArr[7];
            if ((b3 & 254) == 186) {
                return 40 << ((bArr[(b3 & 255) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static C4318e9 m49153b(C4177ah c4177ah, String str, String str2, C5269x6 c5269x6) {
        c4177ah.m46095g(2);
        int i3 = f55610b[(c4177ah.m46111w() & PsExtractor.AUDIO_STREAM) >> 6];
        int iM46111w = c4177ah.m46111w();
        int i4 = f55612d[(iM46111w & 14) >> 1];
        if ((iM46111w & 1) != 0) {
            i4++;
        }
        if (((c4177ah.m46111w() & 30) >> 1) > 0 && (2 & c4177ah.m46111w()) != 0) {
            i4 += 2;
        }
        return new C4318e9.b().m47554c(str).m47560f((c4177ah.m46076a() <= 0 || (c4177ah.m46111w() & 1) == 0) ? MimeTypes.AUDIO_E_AC3 : MimeTypes.AUDIO_E_AC3_JOC).m47553c(i4).m47568n(i3).m47545a(c5269x6).m47558e(str2).m47549a();
    }
}
