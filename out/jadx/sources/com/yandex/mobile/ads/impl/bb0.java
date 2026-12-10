package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes11.dex */
public final class bb0 implements p10 {

    /* JADX INFO: renamed from: l */
    private static final float[] f150277l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a */
    @Nullable
    private final t12 f150278a;

    /* JADX INFO: renamed from: f */
    private C21322b f150283f;

    /* JADX INFO: renamed from: g */
    private long f150284g;

    /* JADX INFO: renamed from: h */
    private String f150285h;

    /* JADX INFO: renamed from: i */
    private ty1 f150286i;

    /* JADX INFO: renamed from: j */
    private boolean f150287j;

    /* JADX INFO: renamed from: c */
    private final boolean[] f150280c = new boolean[4];

    /* JADX INFO: renamed from: d */
    private final C21321a f150281d = new C21321a();

    /* JADX INFO: renamed from: k */
    private long f150288k = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final cz0 f150282e = new cz0(178);

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ca1 f150279b = new ca1();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bb0$a */
    /* JADX INFO: loaded from: classes.dex */
    private static final class C21321a {

        /* JADX INFO: renamed from: f */
        private static final byte[] f150289f = {0, 0, 1};

        /* JADX INFO: renamed from: a */
        private boolean f150290a;

        /* JADX INFO: renamed from: b */
        private int f150291b;

        /* JADX INFO: renamed from: c */
        public int f150292c;

        /* JADX INFO: renamed from: d */
        public int f150293d;

        /* JADX INFO: renamed from: e */
        public byte[] f150294e = new byte[128];

        /* JADX INFO: renamed from: a */
        public final void m134290a(byte[] bArr, int i3, int i4) {
            if (this.f150290a) {
                int i5 = i4 - i3;
                byte[] bArr2 = this.f150294e;
                int length = bArr2.length;
                int i6 = this.f150292c + i5;
                if (length < i6) {
                    this.f150294e = Arrays.copyOf(bArr2, i6 * 2);
                }
                System.arraycopy(bArr, i3, this.f150294e, this.f150292c, i5);
                this.f150292c += i5;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bb0$b */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C21322b {

        /* JADX INFO: renamed from: a */
        private final ty1 f150295a;

        /* JADX INFO: renamed from: b */
        private boolean f150296b;

        /* JADX INFO: renamed from: c */
        private boolean f150297c;

        /* JADX INFO: renamed from: d */
        private boolean f150298d;

        /* JADX INFO: renamed from: e */
        private int f150299e;

        /* JADX INFO: renamed from: f */
        private int f150300f;

        /* JADX INFO: renamed from: g */
        private long f150301g;

        /* JADX INFO: renamed from: h */
        private long f150302h;

        public C21322b(ty1 ty1Var) {
            this.f150295a = ty1Var;
        }
    }

    bb0(@Nullable t12 t12Var) {
        this.f150278a = t12Var;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        dz0.m135617a(this.f150280c);
        C21321a c21321a = this.f150281d;
        c21321a.f150290a = false;
        c21321a.f150292c = 0;
        c21321a.f150291b = 0;
        C21322b c21322b = this.f150283f;
        if (c21322b != null) {
            c21322b.f150296b = false;
            c21322b.f150297c = false;
            c21322b.f150298d = false;
            c21322b.f150299e = -1;
        }
        cz0 cz0Var = this.f150282e;
        if (cz0Var != null) {
            cz0Var.m135168b();
        }
        this.f150284g = 0L;
        this.f150288k = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f150288k = j3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0248  */
    /* JADX WARN: Code duplicated, block: B:103:0x0251  */
    /* JADX WARN: Code duplicated, block: B:105:0x0259  */
    /* JADX WARN: Code duplicated, block: B:106:0x025b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0264  */
    /* JADX WARN: Code duplicated, block: B:111:0x026c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x026e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0273  */
    /* JADX WARN: Code duplicated, block: B:116:0x027c  */
    /* JADX WARN: Code duplicated, block: B:119:0x029e  */
    /* JADX WARN: Code duplicated, block: B:121:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:136:0x0309 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x030e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0314  */
    /* JADX WARN: Code duplicated, block: B:143:0x0316  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        C21322b c21322b;
        cz0 cz0Var;
        int i3;
        long j3;
        C21322b c21322b2;
        boolean z2;
        boolean z3;
        long j4;
        int i4;
        int i5;
        int i6;
        boolean z4;
        int i7;
        float f3;
        int i8 = 2;
        boolean z5 = true;
        if (this.f150283f == null) {
            throw new IllegalStateException();
        }
        if (this.f150286i == null) {
            throw new IllegalStateException();
        }
        int iM134763d = ca1Var.m134763d();
        int iM134765e = ca1Var.m134765e();
        byte[] bArrM134762c = ca1Var.m134762c();
        this.f150284g += (long) ca1Var.m134753a();
        this.f150286i.mo136064a(ca1Var.m134753a(), ca1Var);
        while (true) {
            int iM135615a = dz0.m135615a(bArrM134762c, iM134763d, iM134765e, this.f150280c);
            if (iM135615a == iM134765e) {
                if (!this.f150287j) {
                    this.f150281d.m134290a(bArrM134762c, iM134763d, iM134765e);
                }
                C21322b c21322b3 = this.f150283f;
                if (c21322b3.f150297c) {
                    int i9 = c21322b3.f150300f;
                    int i10 = (iM134763d + 1) - i9;
                    if (i10 < iM134765e) {
                        if (((bArrM134762c[i10] & 192) >> 6) != 0) {
                            z5 = false;
                        }
                        c21322b3.f150298d = z5;
                        c21322b3.f150297c = false;
                    } else {
                        c21322b3.f150300f = (iM134765e - iM134763d) + i9;
                    }
                }
                cz0 cz0Var2 = this.f150282e;
                if (cz0Var2 != null) {
                    cz0Var2.m135165a(bArrM134762c, iM134763d, iM134765e);
                    return;
                }
                return;
            }
            int i11 = iM135615a + 3;
            byte b3 = ca1Var.m134762c()[i11];
            int i12 = b3 & 255;
            int i13 = iM135615a - iM134763d;
            if (!this.f150287j) {
                if (i13 > 0) {
                    this.f150281d.m134290a(bArrM134762c, iM134763d, iM135615a);
                }
                int i14 = i13 < 0 ? -i13 : 0;
                C21321a c21321a = this.f150281d;
                int i15 = c21321a.f150291b;
                if (i15 == 0) {
                    i11 = i11;
                    i7 = 0;
                    if (i12 == 176) {
                        c21321a.f150291b = 1;
                        c21321a.f150290a = true;
                    }
                    c21321a.m134290a(C21321a.f150289f, i7, 3);
                    c21322b = this.f150283f;
                    if (c21322b.f150297c) {
                        i5 = c21322b.f150300f;
                        i6 = (iM134763d + 1) - i5;
                        if (i6 < iM135615a) {
                            if (((bArrM134762c[i6] & 192) >> 6) == 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            c21322b.f150298d = z4;
                            c21322b.f150297c = false;
                        } else {
                            c21322b.f150300f = i5 + i13;
                        }
                    }
                    cz0Var = this.f150282e;
                    if (cz0Var == null) {
                        z5 = true;
                    } else {
                        if (i13 > 0) {
                            cz0Var.m135165a(bArrM134762c, iM134763d, iM135615a);
                            i4 = 0;
                        } else {
                            i4 = -i13;
                        }
                        if (this.f150282e.m135167a(i4)) {
                            cz0 cz0Var3 = this.f150282e;
                            int iM135614a = dz0.m135614a(cz0Var3.f151224e, cz0Var3.f151223d);
                            ca1 ca1Var2 = this.f150279b;
                            int i16 = u12.f159069a;
                            ca1Var2.m134756a(iM135614a, this.f150282e.f151223d);
                            this.f150278a.m140929a(this.f150288k, this.f150279b);
                        }
                        if (i12 == 178) {
                            z5 = true;
                            if (ca1Var.m134762c()[iM135615a + 2] == 1) {
                                this.f150282e.m135169b(i12);
                            }
                        } else {
                            z5 = true;
                        }
                    }
                    i3 = iM134765e - iM135615a;
                    j3 = this.f150284g - ((long) i3);
                    c21322b2 = this.f150283f;
                    boolean z6 = this.f150287j;
                    if (c21322b2.f150299e == 182 && z6 && c21322b2.f150296b) {
                        j4 = c21322b2.f150302h;
                        if (j4 != C16907C.TIME_UNSET) {
                            c21322b2.f150295a.mo136065a(j4, c21322b2.f150298d ? 1 : 0, (int) (j3 - c21322b2.f150301g), i3, null);
                        }
                    }
                    if (c21322b2.f150299e != 179) {
                        c21322b2.f150301g = j3;
                    }
                    C21322b c21322b4 = this.f150283f;
                    long j5 = this.f150288k;
                    c21322b4.f150299e = i12;
                    c21322b4.f150298d = false;
                    if (i12 != 182 || i12 == 179) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c21322b4.f150296b = z2;
                    if (i12 == 182) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c21322b4.f150297c = z3;
                    c21322b4.f150300f = 0;
                    c21322b4.f150302h = j5;
                    iM134763d = i11;
                    i8 = 2;
                } else if (i15 == z5) {
                    i11 = i11;
                    i7 = 0;
                    if (i12 != 181) {
                        oo0.m139506d("H263Reader", "Unexpected start code value");
                        c21321a.f150290a = false;
                        c21321a.f150292c = 0;
                        c21321a.f150291b = 0;
                    } else {
                        c21321a.f150291b = 2;
                    }
                } else if (i15 == i8) {
                    i11 = i11;
                    i7 = 0;
                    if (i12 > 31) {
                        oo0.m139506d("H263Reader", "Unexpected start code value");
                        c21321a.f150290a = false;
                        c21321a.f150292c = 0;
                        c21321a.f150291b = 0;
                    } else {
                        c21321a.f150291b = 3;
                    }
                } else if (i15 == 3) {
                    i11 = i11;
                    if ((b3 & 240) != 32) {
                        oo0.m139506d("H263Reader", "Unexpected start code value");
                        i7 = 0;
                        c21321a.f150290a = false;
                        c21321a.f150292c = 0;
                        c21321a.f150291b = 0;
                    } else {
                        i7 = 0;
                        c21321a.f150293d = c21321a.f150292c;
                        c21321a.f150291b = 4;
                    }
                } else {
                    if (i15 != 4) {
                        throw new IllegalStateException();
                    }
                    if (i12 == 179 || i12 == 181) {
                        c21321a.f150292c -= i14;
                        c21321a.f150290a = false;
                        ty1 ty1Var = this.f150286i;
                        int i17 = c21321a.f150293d;
                        String str = this.f150285h;
                        str.getClass();
                        byte[] bArrCopyOf = Arrays.copyOf(c21321a.f150294e, c21321a.f150292c);
                        ba1 ba1Var = new ba1(bArrCopyOf.length, bArrCopyOf);
                        ba1Var.m134276e(i17);
                        ba1Var.m134276e(4);
                        ba1Var.m134279h();
                        ba1Var.m134274d(8);
                        if (ba1Var.m134277f()) {
                            ba1Var.m134274d(4);
                            ba1Var.m134274d(3);
                        }
                        int iM134269b = ba1Var.m134269b(4);
                        if (iM134269b == 15) {
                            int iM134269b2 = ba1Var.m134269b(8);
                            int iM134269b3 = ba1Var.m134269b(8);
                            if (iM134269b3 == 0) {
                                oo0.m139506d("H263Reader", "Invalid aspect ratio");
                                f3 = 1.0f;
                            } else {
                                f3 = iM134269b2 / iM134269b3;
                            }
                        } else {
                            float[] fArr = f150277l;
                            if (iM134269b < 7) {
                                f3 = fArr[iM134269b];
                            } else {
                                oo0.m139506d("H263Reader", "Invalid aspect ratio");
                                f3 = 1.0f;
                            }
                        }
                        if (ba1Var.m134277f()) {
                            ba1Var.m134274d(2);
                            ba1Var.m134274d(1);
                            if (ba1Var.m134277f()) {
                                ba1Var.m134274d(15);
                                ba1Var.m134279h();
                                ba1Var.m134274d(15);
                                ba1Var.m134279h();
                                ba1Var.m134274d(15);
                                ba1Var.m134279h();
                                ba1Var.m134274d(3);
                                ba1Var.m134274d(11);
                                ba1Var.m134279h();
                                ba1Var.m134274d(15);
                                ba1Var.m134279h();
                            }
                        }
                        if (ba1Var.m134269b(2) != 0) {
                            oo0.m139506d("H263Reader", "Unhandled video object layer shape");
                        }
                        ba1Var.m134279h();
                        int iM134269b4 = ba1Var.m134269b(16);
                        ba1Var.m134279h();
                        if (ba1Var.m134277f()) {
                            if (iM134269b4 == 0) {
                                oo0.m139506d("H263Reader", "Invalid vop_increment_time_resolution");
                            } else {
                                int i18 = 0;
                                for (int i19 = iM134269b4 - 1; i19 > 0; i19 >>= 1) {
                                    i18++;
                                }
                                ba1Var.m134274d(i18);
                            }
                        }
                        ba1Var.m134279h();
                        int iM134269b5 = ba1Var.m134269b(13);
                        ba1Var.m134279h();
                        int iM134269b6 = ba1Var.m134269b(13);
                        ba1Var.m134279h();
                        ba1Var.m134279h();
                        ty1Var.mo136066a(new k80.C21912a().m138031b(str).m138037e(MimeTypes.VIDEO_MP4V).m138047o(iM134269b5).m138038f(iM134269b6).m138029b(f3).m138024a(Collections.singletonList(bArrCopyOf)).m138026a());
                        this.f150287j = true;
                    } else {
                        i11 = i11;
                        i7 = 0;
                    }
                }
                c21321a.m134290a(C21321a.f150289f, i7, 3);
                c21322b = this.f150283f;
                if (c21322b.f150297c) {
                    i5 = c21322b.f150300f;
                    i6 = (iM134763d + 1) - i5;
                    if (i6 < iM135615a) {
                        if (((bArrM134762c[i6] & 192) >> 6) == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        c21322b.f150298d = z4;
                        c21322b.f150297c = false;
                    } else {
                        c21322b.f150300f = i5 + i13;
                    }
                }
                cz0Var = this.f150282e;
                if (cz0Var == null) {
                    z5 = true;
                } else {
                    if (i13 > 0) {
                        cz0Var.m135165a(bArrM134762c, iM134763d, iM135615a);
                        i4 = 0;
                    } else {
                        i4 = -i13;
                    }
                    if (this.f150282e.m135167a(i4)) {
                        cz0 cz0Var4 = this.f150282e;
                        int iM135614a2 = dz0.m135614a(cz0Var4.f151224e, cz0Var4.f151223d);
                        ca1 ca1Var3 = this.f150279b;
                        int i110 = u12.f159069a;
                        ca1Var3.m134756a(iM135614a2, this.f150282e.f151223d);
                        this.f150278a.m140929a(this.f150288k, this.f150279b);
                    }
                    if (i12 == 178) {
                        z5 = true;
                        if (ca1Var.m134762c()[iM135615a + 2] == 1) {
                            this.f150282e.m135169b(i12);
                        }
                    } else {
                        z5 = true;
                    }
                }
                i3 = iM134765e - iM135615a;
                j3 = this.f150284g - ((long) i3);
                c21322b2 = this.f150283f;
                boolean z7 = this.f150287j;
                if (c21322b2.f150299e == 182) {
                    j4 = c21322b2.f150302h;
                    if (j4 != C16907C.TIME_UNSET) {
                        c21322b2.f150295a.mo136065a(j4, c21322b2.f150298d ? 1 : 0, (int) (j3 - c21322b2.f150301g), i3, null);
                    }
                }
                if (c21322b2.f150299e != 179) {
                    c21322b2.f150301g = j3;
                }
                C21322b c21322b5 = this.f150283f;
                long j6 = this.f150288k;
                c21322b5.f150299e = i12;
                c21322b5.f150298d = false;
                if (i12 != 182) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                c21322b5.f150296b = z2;
                if (i12 == 182) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c21322b5.f150297c = z3;
                c21322b5.f150300f = 0;
                c21322b5.f150302h = j6;
                iM134763d = i11;
                i8 = 2;
            }
            c21322b = this.f150283f;
            if (c21322b.f150297c) {
                i5 = c21322b.f150300f;
                i6 = (iM134763d + 1) - i5;
                if (i6 < iM135615a) {
                    if (((bArrM134762c[i6] & 192) >> 6) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c21322b.f150298d = z4;
                    c21322b.f150297c = false;
                } else {
                    c21322b.f150300f = i5 + i13;
                }
            }
            cz0Var = this.f150282e;
            if (cz0Var == null) {
                z5 = true;
            } else {
                if (i13 > 0) {
                    cz0Var.m135165a(bArrM134762c, iM134763d, iM135615a);
                    i4 = 0;
                } else {
                    i4 = -i13;
                }
                if (this.f150282e.m135167a(i4)) {
                    cz0 cz0Var5 = this.f150282e;
                    int iM135614a3 = dz0.m135614a(cz0Var5.f151224e, cz0Var5.f151223d);
                    ca1 ca1Var4 = this.f150279b;
                    int i111 = u12.f159069a;
                    ca1Var4.m134756a(iM135614a3, this.f150282e.f151223d);
                    this.f150278a.m140929a(this.f150288k, this.f150279b);
                }
                if (i12 == 178) {
                    z5 = true;
                    if (ca1Var.m134762c()[iM135615a + 2] == 1) {
                        this.f150282e.m135169b(i12);
                    }
                } else {
                    z5 = true;
                }
            }
            i3 = iM134765e - iM135615a;
            j3 = this.f150284g - ((long) i3);
            c21322b2 = this.f150283f;
            boolean z8 = this.f150287j;
            if (c21322b2.f150299e == 182) {
                j4 = c21322b2.f150302h;
                if (j4 != C16907C.TIME_UNSET) {
                    c21322b2.f150295a.mo136065a(j4, c21322b2.f150298d ? 1 : 0, (int) (j3 - c21322b2.f150301g), i3, null);
                }
            }
            if (c21322b2.f150299e != 179) {
                c21322b2.f150301g = j3;
            }
            C21322b c21322b6 = this.f150283f;
            long j7 = this.f150288k;
            c21322b6.f150299e = i12;
            c21322b6.f150298d = false;
            if (i12 != 182) {
                z2 = true;
            } else {
                z2 = true;
            }
            c21322b6.f150296b = z2;
            if (i12 == 182) {
                z3 = true;
            } else {
                z3 = false;
            }
            c21322b6.f150297c = z3;
            c21322b6.f150300f = 0;
            c21322b6.f150302h = j7;
            iM134763d = i11;
            i8 = 2;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f150285h = c21638d.m136513b();
        ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 2);
        this.f150286i = ty1VarMo135627a;
        this.f150283f = new C21322b(ty1VarMo135627a);
        t12 t12Var = this.f150278a;
        if (t12Var != null) {
            t12Var.m140930a(i40Var, c21638d);
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
