package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class jb2 implements g40 {

    /* JADX INFO: renamed from: a */
    private i40 f154124a;

    /* JADX INFO: renamed from: b */
    private ty1 f154125b;

    /* JADX INFO: renamed from: e */
    private InterfaceC21856b f154128e;

    /* JADX INFO: renamed from: c */
    private int f154126c = 0;

    /* JADX INFO: renamed from: d */
    private long f154127d = -1;

    /* JADX INFO: renamed from: f */
    private int f154129f = -1;

    /* JADX INFO: renamed from: g */
    private long f154130g = -1;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jb2$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class C21855a implements InterfaceC21856b {

        /* JADX INFO: renamed from: m */
        private static final int[] f154131m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n */
        private static final int[] f154132n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a */
        private final i40 f154133a;

        /* JADX INFO: renamed from: b */
        private final ty1 f154134b;

        /* JADX INFO: renamed from: c */
        private final kb2 f154135c;

        /* JADX INFO: renamed from: d */
        private final int f154136d;

        /* JADX INFO: renamed from: e */
        private final byte[] f154137e;

        /* JADX INFO: renamed from: f */
        private final ca1 f154138f;

        /* JADX INFO: renamed from: g */
        private final int f154139g;

        /* JADX INFO: renamed from: h */
        private final k80 f154140h;

        /* JADX INFO: renamed from: i */
        private int f154141i;

        /* JADX INFO: renamed from: j */
        private long f154142j;

        /* JADX INFO: renamed from: k */
        private int f154143k;

        /* JADX INFO: renamed from: l */
        private long f154144l;

        public C21855a(i40 i40Var, ty1 ty1Var, kb2 kb2Var) throws ga1 {
            this.f154133a = i40Var;
            this.f154134b = ty1Var;
            this.f154135c = kb2Var;
            int iMax = Math.max(1, kb2Var.f154574c / 10);
            this.f154139g = iMax;
            ca1 ca1Var = new ca1(kb2Var.f154577f);
            ca1Var.m134777o();
            int iM134777o = ca1Var.m134777o();
            this.f154136d = iM134777o;
            int i3 = kb2Var.f154573b;
            int i4 = (((kb2Var.f154575d - (i3 * 4)) * 8) / (kb2Var.f154576e * i3)) + 1;
            if (iM134777o != i4) {
                throw ga1.m136630a("Expected frames per block: " + i4 + "; got: " + iM134777o, (Exception) null);
            }
            int iM141276a = u12.m141276a(iMax, iM134777o);
            this.f154137e = new byte[kb2Var.f154575d * iM141276a];
            this.f154138f = new ca1(iM141276a * m137725a(iM134777o, i3));
            int i5 = ((kb2Var.f154574c * kb2Var.f154575d) * 8) / iM134777o;
            this.f154140h = new k80.C21912a().m138037e(MimeTypes.AUDIO_RAW).m138030b(i5).m138042j(i5).m138040h(m137725a(iMax, i3)).m138032c(kb2Var.f154573b).m138044l(kb2Var.f154574c).m138041i(2).m138026a();
        }

        /* JADX INFO: renamed from: a */
        private static int m137725a(int i3, int i4) {
            return i3 * 2 * i4;
        }

        @Override // com.yandex.mobile.ads.impl.jb2.InterfaceC21856b
        /* JADX INFO: renamed from: a */
        public final void mo137726a(int i3, long j3) {
            this.f154133a.mo135629a(new mb2(this.f154135c, this.f154136d, i3, j3));
            this.f154134b.mo136066a(this.f154140h);
        }

        @Override // com.yandex.mobile.ads.impl.jb2.InterfaceC21856b
        /* JADX INFO: renamed from: a */
        public final void mo137727a(long j3) {
            this.f154141i = 0;
            this.f154142j = j3;
            this.f154143k = 0;
            this.f154144l = 0L;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0026, code lost:
        
            r5 = true;
         */
        @Override // com.yandex.mobile.ads.impl.jb2.InterfaceC21856b
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean mo137728a(C21435cx c21435cx, long j3) throws IOException {
            boolean z2;
            int i3 = this.f154139g;
            int i4 = this.f154143k;
            kb2 kb2Var = this.f154135c;
            int i5 = i3 - (i4 / (kb2Var.f154573b * 2));
            int i6 = this.f154136d;
            int i7 = u12.f159069a;
            int i8 = (((i5 + i6) - 1) / i6) * kb2Var.f154575d;
            if (j3 != 0) {
                z2 = false;
                while (!z2) {
                    int i9 = this.f154141i;
                    if (i9 >= i8) {
                        break;
                    }
                    int i10 = c21435cx.read(this.f154137e, this.f154141i, (int) Math.min(i8 - i9, j3));
                    if (i10 == -1) {
                        z2 = true;
                    } else {
                        this.f154141i += i10;
                    }
                }
                int i11 = this.f154141i / this.f154135c.f154575d;
                if (i11 > 0) {
                    byte[] bArr = this.f154137e;
                    ca1 ca1Var = this.f154138f;
                    int i12 = 0;
                    while (i12 < i11) {
                        int i13 = 0;
                        while (i13 < this.f154135c.f154573b) {
                            byte[] bArrM134762c = ca1Var.m134762c();
                            kb2 kb2Var2 = this.f154135c;
                            int i14 = kb2Var2.f154575d;
                            int i15 = kb2Var2.f154573b;
                            int i16 = (i13 * 4) + (i12 * i14);
                            int i17 = (i15 * 4) + i16;
                            int i18 = (i14 / i15) - 4;
                            int iMax = (short) (((bArr[i16 + 1] & 255) << 8) | (bArr[i16] & 255));
                            int iMin = Math.min(bArr[i16 + 2] & 255, 88);
                            int i19 = f154132n[iMin];
                            int i20 = ((this.f154136d * i12 * i15) + i13) * 2;
                            bArrM134762c[i20] = (byte) (iMax & 255);
                            bArrM134762c[i20 + 1] = (byte) (iMax >> 8);
                            int i21 = 0;
                            while (i21 < i18 * 2) {
                                byte b3 = bArr[((i21 / 8) * i15 * 4) + i17 + ((i21 / 2) % 4)];
                                byte[] bArr2 = bArr;
                                int i22 = i21 % 2 == 0 ? b3 & Ascii.f52489SI : (b3 & 255) >> 4;
                                int i23 = ((((i22 & 7) * 2) + 1) * i19) >> 3;
                                if ((i22 & 8) != 0) {
                                    i23 = -i23;
                                }
                                int i24 = iMax + i23;
                                int i25 = u12.f159069a;
                                iMax = Math.max(-32768, Math.min(i24, 32767));
                                i20 += i15 * 2;
                                bArrM134762c[i20] = (byte) (iMax & 255);
                                bArrM134762c[i20 + 1] = (byte) (iMax >> 8);
                                int i26 = iMin + f154131m[i22];
                                int[] iArr = f154132n;
                                iMin = Math.max(0, Math.min(i26, 88));
                                i19 = iArr[iMin];
                                i21++;
                                bArr = bArr2;
                            }
                            i13++;
                            bArr = bArr;
                        }
                        i12++;
                        bArr = bArr;
                    }
                    int i27 = this.f154136d * i11 * 2 * this.f154135c.f154573b;
                    ca1Var.m134766e(0);
                    ca1Var.m134764d(i27);
                    this.f154141i -= i11 * this.f154135c.f154575d;
                    int iM134765e = this.f154138f.m134765e();
                    this.f154134b.mo136064a(iM134765e, this.f154138f);
                    int i28 = this.f154143k + iM134765e;
                    this.f154143k = i28;
                    kb2 kb2Var3 = this.f154135c;
                    int i29 = i28 / (kb2Var3.f154573b * 2);
                    int i30 = this.f154139g;
                    if (i29 >= i30) {
                        long jM141287a = this.f154142j + u12.m141287a(this.f154144l, 1000000L, kb2Var3.f154574c);
                        int i31 = i30 * 2 * this.f154135c.f154573b;
                        this.f154134b.mo136065a(jM141287a, 1, i31, this.f154143k - i31, null);
                        this.f154144l += (long) i30;
                        this.f154143k -= i31;
                    }
                }
                if (z2) {
                    int i32 = this.f154143k;
                    kb2 kb2Var4 = this.f154135c;
                    int i33 = i32 / (kb2Var4.f154573b * 2);
                    if (i33 > 0) {
                        long jM141287a2 = this.f154142j + u12.m141287a(this.f154144l, 1000000L, kb2Var4.f154574c);
                        int i34 = i33 * 2 * this.f154135c.f154573b;
                        this.f154134b.mo136065a(jM141287a2, 1, i34, this.f154143k - i34, null);
                        this.f154144l += (long) i33;
                        this.f154143k -= i34;
                    }
                }
                return z2;
            }
            z2 = true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jb2$b */
    /* JADX INFO: loaded from: classes3.dex */
    private interface InterfaceC21856b {
        /* JADX INFO: renamed from: a */
        void mo137726a(int i3, long j3) throws ga1;

        /* JADX INFO: renamed from: a */
        void mo137727a(long j3);

        /* JADX INFO: renamed from: a */
        boolean mo137728a(C21435cx c21435cx, long j3) throws IOException;
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jb2$c */
    private static final class C21857c implements InterfaceC21856b {

        /* JADX INFO: renamed from: a */
        private final i40 f154145a;

        /* JADX INFO: renamed from: b */
        private final ty1 f154146b;

        /* JADX INFO: renamed from: c */
        private final kb2 f154147c;

        /* JADX INFO: renamed from: d */
        private final k80 f154148d;

        /* JADX INFO: renamed from: e */
        private final int f154149e;

        /* JADX INFO: renamed from: f */
        private long f154150f;

        /* JADX INFO: renamed from: g */
        private int f154151g;

        /* JADX INFO: renamed from: h */
        private long f154152h;

        public C21857c(i40 i40Var, ty1 ty1Var, kb2 kb2Var, String str, int i3) throws ga1 {
            this.f154145a = i40Var;
            this.f154146b = ty1Var;
            this.f154147c = kb2Var;
            int i4 = (kb2Var.f154573b * kb2Var.f154576e) / 8;
            if (kb2Var.f154575d != i4) {
                throw ga1.m136630a("Expected block size: " + i4 + "; got: " + kb2Var.f154575d, (Exception) null);
            }
            int i5 = kb2Var.f154574c * i4;
            int i6 = i5 * 8;
            int iMax = Math.max(i4, i5 / 10);
            this.f154149e = iMax;
            this.f154148d = new k80.C21912a().m138037e(str).m138030b(i6).m138042j(i6).m138040h(iMax).m138032c(kb2Var.f154573b).m138044l(kb2Var.f154574c).m138041i(i3).m138026a();
        }

        @Override // com.yandex.mobile.ads.impl.jb2.InterfaceC21856b
        /* JADX INFO: renamed from: a */
        public final void mo137726a(int i3, long j3) {
            this.f154145a.mo135629a(new mb2(this.f154147c, 1, i3, j3));
            this.f154146b.mo136066a(this.f154148d);
        }

        @Override // com.yandex.mobile.ads.impl.jb2.InterfaceC21856b
        /* JADX INFO: renamed from: a */
        public final void mo137727a(long j3) {
            this.f154150f = j3;
            this.f154151g = 0;
            this.f154152h = 0L;
        }

        @Override // com.yandex.mobile.ads.impl.jb2.InterfaceC21856b
        /* JADX INFO: renamed from: a */
        public final boolean mo137728a(C21435cx c21435cx, long j3) throws IOException {
            int i3;
            int i4;
            long j4 = j3;
            while (j4 > 0 && (i3 = this.f154151g) < (i4 = this.f154149e)) {
                int iMo136067b = this.f154146b.mo136067b(c21435cx, (int) Math.min(i4 - i3, j4), true);
                if (iMo136067b == -1) {
                    j4 = 0;
                } else {
                    this.f154151g += iMo136067b;
                    j4 -= (long) iMo136067b;
                }
            }
            kb2 kb2Var = this.f154147c;
            int i5 = kb2Var.f154575d;
            int i6 = this.f154151g / i5;
            if (i6 > 0) {
                long jM141287a = this.f154150f + u12.m141287a(this.f154152h, 1000000L, kb2Var.f154574c);
                int i7 = i6 * i5;
                int i8 = this.f154151g - i7;
                this.f154146b.mo136065a(jM141287a, 1, i7, i8, null);
                this.f154152h += (long) i6;
                this.f154151g = i8;
            }
            return j4 <= 0;
        }
    }

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.am2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return jb2.m137723a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ g40[] m137723a() {
        return new g40[]{new jb2()};
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0105  */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        int iM141306b;
        if (this.f154125b == null) {
            throw new IllegalStateException();
        }
        int i3 = u12.f159069a;
        int i4 = this.f154126c;
        if (i4 == 0) {
            C21435cx c21435cx = (C21435cx) h40Var;
            if (c21435cx.mo135097a() != 0) {
                throw new IllegalStateException();
            }
            int i5 = this.f154129f;
            if (i5 != -1) {
                c21435cx.mo135098a(i5);
                this.f154126c = 4;
            } else {
                if (!lb2.m138509a(c21435cx)) {
                    throw ga1.m136630a("Unsupported or unrecognized wav file type.", (Exception) null);
                }
                c21435cx.mo135098a((int) (c21435cx.mo135109d() - c21435cx.mo135097a()));
                this.f154126c = 1;
            }
            return 0;
        }
        long jM134774l = -1;
        if (i4 == 1) {
            ca1 ca1Var = new ca1(8);
            C21435cx c21435cx2 = (C21435cx) h40Var;
            lb2.C21984a c21984aM138512a = lb2.C21984a.m138512a(c21435cx2, ca1Var);
            if (c21984aM138512a.f155034a != 1685272116) {
                c21435cx2.mo135108c();
            } else {
                c21435cx2.m135100a(false, 8);
                ca1Var.m134766e(0);
                c21435cx2.mo135105b(ca1Var.m134762c(), 0, 8, false);
                jM134774l = ca1Var.m134774l();
                c21435cx2.mo135098a(((int) c21984aM138512a.f155035b) + 8);
            }
            this.f154127d = jM134774l;
            this.f154126c = 2;
            return 0;
        }
        if (i4 == 2) {
            kb2 kb2VarM138510b = lb2.m138510b((C21435cx) h40Var);
            int i6 = kb2VarM138510b.f154572a;
            if (i6 == 17) {
                this.f154128e = new C21855a(this.f154124a, this.f154125b, kb2VarM138510b);
            } else if (i6 == 6) {
                this.f154128e = new C21857c(this.f154124a, this.f154125b, kb2VarM138510b, MimeTypes.AUDIO_ALAW, -1);
            } else if (i6 == 7) {
                this.f154128e = new C21857c(this.f154124a, this.f154125b, kb2VarM138510b, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int i7 = kb2VarM138510b.f154576e;
                if (i6 == 1) {
                    iM141306b = u12.m141306b(i7);
                } else {
                    if (i6 != 3) {
                        if (i6 == 65534) {
                            iM141306b = u12.m141306b(i7);
                        }
                    } else if (i7 == 32) {
                        iM141306b = 4;
                    }
                    iM141306b = 0;
                }
                if (iM141306b == 0) {
                    throw ga1.m136629a("Unsupported WAV format type: " + kb2VarM138510b.f154572a);
                }
                this.f154128e = new C21857c(this.f154124a, this.f154125b, kb2VarM138510b, MimeTypes.AUDIO_RAW, iM141306b);
            }
            this.f154126c = 3;
            return 0;
        }
        if (i4 != 3) {
            if (i4 != 4) {
                throw new IllegalStateException();
            }
            long j3 = this.f154130g;
            if (j3 == -1) {
                throw new IllegalStateException();
            }
            C21435cx c21435cx3 = (C21435cx) h40Var;
            long jMo135097a = j3 - c21435cx3.mo135097a();
            InterfaceC21856b interfaceC21856b = this.f154128e;
            interfaceC21856b.getClass();
            return interfaceC21856b.mo137728a(c21435cx3, jMo135097a) ? -1 : 0;
        }
        C21435cx c21435cx4 = (C21435cx) h40Var;
        Pair pairM138511c = lb2.m138511c(c21435cx4);
        this.f154129f = ((Long) pairM138511c.first).intValue();
        long jLongValue = ((Long) pairM138511c.second).longValue();
        long j4 = this.f154127d;
        if (j4 != -1 && jLongValue == 4294967295L) {
            jLongValue = j4;
        }
        this.f154130g = ((long) this.f154129f) + jLongValue;
        long jMo135102b = c21435cx4.mo135102b();
        if (jMo135102b != -1 && this.f154130g > jMo135102b) {
            oo0.m139506d("WavExtractor", "Data exceeds input length: " + this.f154130g + ", " + jMo135102b);
            this.f154130g = jMo135102b;
        }
        InterfaceC21856b interfaceC21856b2 = this.f154128e;
        interfaceC21856b2.getClass();
        interfaceC21856b2.mo137726a(this.f154129f, this.f154130g);
        this.f154126c = 4;
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f154126c = j3 == 0 ? 0 : 4;
        InterfaceC21856b interfaceC21856b = this.f154128e;
        if (interfaceC21856b != null) {
            interfaceC21856b.mo137727a(j4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f154124a = i40Var;
        this.f154125b = i40Var.mo135627a(0, 1);
        i40Var.mo135628a();
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        return lb2.m138509a((C21435cx) h40Var);
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
