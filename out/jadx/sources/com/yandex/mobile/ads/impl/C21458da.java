package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.da */
/* JADX INFO: loaded from: classes11.dex */
public final class C21458da implements p10 {

    /* JADX INFO: renamed from: v */
    private static final byte[] f151336v = {73, 68, 51};

    /* JADX INFO: renamed from: a */
    private final boolean f151337a;

    /* JADX INFO: renamed from: b */
    private final ba1 f151338b;

    /* JADX INFO: renamed from: c */
    private final ca1 f151339c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f151340d;

    /* JADX INFO: renamed from: e */
    private String f151341e;

    /* JADX INFO: renamed from: f */
    private ty1 f151342f;

    /* JADX INFO: renamed from: g */
    private ty1 f151343g;

    /* JADX INFO: renamed from: h */
    private int f151344h;

    /* JADX INFO: renamed from: i */
    private int f151345i;

    /* JADX INFO: renamed from: j */
    private int f151346j;

    /* JADX INFO: renamed from: k */
    private boolean f151347k;

    /* JADX INFO: renamed from: l */
    private boolean f151348l;

    /* JADX INFO: renamed from: m */
    private int f151349m;

    /* JADX INFO: renamed from: n */
    private int f151350n;

    /* JADX INFO: renamed from: o */
    private int f151351o;

    /* JADX INFO: renamed from: p */
    private boolean f151352p;

    /* JADX INFO: renamed from: q */
    private long f151353q;

    /* JADX INFO: renamed from: r */
    private int f151354r;

    /* JADX INFO: renamed from: s */
    private long f151355s;

    /* JADX INFO: renamed from: t */
    private ty1 f151356t;

    /* JADX INFO: renamed from: u */
    private long f151357u;

    public C21458da() {
        this(null, true);
    }

    public C21458da(@Nullable String str, boolean z2) {
        this.f151338b = new ba1(new byte[7]);
        this.f151339c = new ca1(Arrays.copyOf(f151336v, 10));
        m135294d();
        this.f151349m = -1;
        this.f151350n = -1;
        this.f151353q = C16907C.TIME_UNSET;
        this.f151355s = C16907C.TIME_UNSET;
        this.f151337a = z2;
        this.f151340d = str;
    }

    /* JADX INFO: renamed from: d */
    private void m135294d() {
        this.f151344h = 0;
        this.f151345i = 0;
        this.f151346j = 256;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f151355s = C16907C.TIME_UNSET;
        this.f151348l = false;
        m135294d();
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f151355s = j3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:114:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x0310  */
    /* JADX WARN: Code duplicated, block: B:133:0x0316  */
    /* JADX WARN: Code duplicated, block: B:134:0x031c  */
    /* JADX WARN: Code duplicated, block: B:169:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0214  */
    /* JADX WARN: Code duplicated, block: B:78:0x025e  */
    /* JADX WARN: Code duplicated, block: B:81:0x0274  */
    /* JADX WARN: Code duplicated, block: B:84:0x0280  */
    /* JADX WARN: Code duplicated, block: B:86:0x0285  */
    /* JADX WARN: Code duplicated, block: B:89:0x0289  */
    /* JADX WARN: Code duplicated, block: B:94:0x029d  */
    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) throws ga1 {
        int i3;
        int i4;
        boolean z2;
        byte[] bArr;
        int iM134269b;
        byte[] bArrM134762c;
        int iM134765e;
        int i5;
        byte b3;
        int i6;
        int i7;
        int i8;
        byte b4;
        int i9 = 7;
        int i10 = -1;
        this.f151342f.getClass();
        int i11 = u12.f159069a;
        while (ca1Var.m134753a() > 0) {
            int i12 = this.f151344h;
            int i13 = 4;
            if (i12 == 0) {
                byte[] bArrM134762c2 = ca1Var.m134762c();
                int iM134763d = ca1Var.m134763d();
                int iM134765e2 = ca1Var.m134765e();
                while (true) {
                    if (iM134763d < iM134765e2) {
                        int i14 = iM134763d + 1;
                        byte b5 = bArrM134762c2[iM134763d];
                        int i15 = b5 & 255;
                        if (this.f151346j == 512 && (((((byte) i15) & 255) | 65280) & 65526) == 65520) {
                            if (!this.f151348l) {
                                int i16 = iM134763d - 1;
                                ca1Var.m134766e(iM134763d);
                                byte[] bArr2 = this.f151338b.f150263a;
                                if (ca1Var.m134753a() >= 1) {
                                    ca1Var.m134758a(bArr2, 0, 1);
                                    this.f151338b.m134272c(i13);
                                    int iM134269b2 = this.f151338b.m134269b(1);
                                    int i17 = this.f151349m;
                                    if (i17 == i10 || iM134269b2 == i17) {
                                        if (this.f151350n != i10) {
                                            byte[] bArr3 = this.f151338b.f150263a;
                                            if (ca1Var.m134753a() >= 1) {
                                                ca1Var.m134758a(bArr3, 0, 1);
                                                this.f151338b.m134272c(2);
                                                if (this.f151338b.m134269b(i13) == this.f151350n) {
                                                    ca1Var.m134766e(i14);
                                                    bArr = this.f151338b.f150263a;
                                                    if (ca1Var.m134753a() < i13) {
                                                        ca1Var.m134758a(bArr, 0, i13);
                                                        this.f151338b.m134272c(14);
                                                        iM134269b = this.f151338b.m134269b(13);
                                                        if (iM134269b < 7) {
                                                            bArrM134762c = ca1Var.m134762c();
                                                            iM134765e = ca1Var.m134765e();
                                                            i5 = i16 + iM134269b;
                                                            if (i5 >= iM134765e) {
                                                                b3 = bArrM134762c[i5];
                                                                if (b3 == -1) {
                                                                    i8 = i5 + 1;
                                                                    if (i8 == iM134765e) {
                                                                        b4 = bArrM134762c[i8];
                                                                        if ((((b4 & 255) | 65280) & 65526) == 65520 || ((b4 & 8) >> 3) != iM134269b2) {
                                                                        }
                                                                    }
                                                                } else if (b3 == 73 && ((i6 = i5 + 1) == iM134765e || (bArrM134762c[i6] == 68 && ((i7 = i5 + 2) == iM134765e || bArrM134762c[i7] == 51)))) {
                                                                }
                                                            }
                                                            this.f151351o = (b5 & 8) >> 3;
                                                            if ((b5 & 1) == 0) {
                                                                z2 = true;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            this.f151347k = z2;
                                                            if (this.f151348l) {
                                                                this.f151344h = 3;
                                                                this.f151345i = 0;
                                                            } else {
                                                                this.f151344h = 1;
                                                                this.f151345i = 0;
                                                            }
                                                            ca1Var.m134766e(i14);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            bArr = this.f151338b.f150263a;
                                            if (ca1Var.m134753a() < i13) {
                                                ca1Var.m134758a(bArr, 0, i13);
                                                this.f151338b.m134272c(14);
                                                iM134269b = this.f151338b.m134269b(13);
                                                if (iM134269b < 7) {
                                                    bArrM134762c = ca1Var.m134762c();
                                                    iM134765e = ca1Var.m134765e();
                                                    i5 = i16 + iM134269b;
                                                    if (i5 >= iM134765e) {
                                                        b3 = bArrM134762c[i5];
                                                        if (b3 == -1) {
                                                            i8 = i5 + 1;
                                                            if (i8 == iM134765e) {
                                                                b4 = bArrM134762c[i8];
                                                                if ((((b4 & 255) | 65280) & 65526) == 65520) {
                                                                }
                                                            }
                                                        } else if (b3 == 73) {
                                                        }
                                                    }
                                                    this.f151351o = (b5 & 8) >> 3;
                                                    if ((b5 & 1) == 0) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    this.f151347k = z2;
                                                    if (this.f151348l) {
                                                        this.f151344h = 1;
                                                        this.f151345i = 0;
                                                    } else {
                                                        this.f151344h = 3;
                                                        this.f151345i = 0;
                                                    }
                                                    ca1Var.m134766e(i14);
                                                }
                                            }
                                        }
                                    }
                                }
                                i3 = this.f151346j;
                                i4 = i3 | i15;
                                if (i4 != 329) {
                                    this.f151346j = 768;
                                } else if (i4 != 511) {
                                    this.f151346j = 512;
                                } else if (i4 != 836) {
                                    this.f151346j = 1024;
                                } else if (i4 != 1075) {
                                    if (i3 != 256) {
                                        this.f151346j = 256;
                                    }
                                    i10 = -1;
                                    i13 = 4;
                                } else {
                                    this.f151344h = 2;
                                    this.f151345i = 3;
                                    this.f151354r = 0;
                                    this.f151339c.m134766e(0);
                                    ca1Var.m134766e(i14);
                                }
                                iM134763d = i14;
                                i10 = -1;
                                i13 = 4;
                            }
                            this.f151351o = (b5 & 8) >> 3;
                            if ((b5 & 1) == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.f151347k = z2;
                            if (this.f151348l) {
                                this.f151344h = 1;
                                this.f151345i = 0;
                            } else {
                                this.f151344h = 3;
                                this.f151345i = 0;
                            }
                            ca1Var.m134766e(i14);
                        } else {
                            i3 = this.f151346j;
                            i4 = i3 | i15;
                            if (i4 != 329) {
                                this.f151346j = 768;
                            } else if (i4 != 511) {
                                this.f151346j = 512;
                            } else if (i4 != 836) {
                                this.f151346j = 1024;
                            } else if (i4 != 1075) {
                                if (i3 != 256) {
                                    this.f151346j = 256;
                                }
                                i10 = -1;
                                i13 = 4;
                            } else {
                                this.f151344h = 2;
                                this.f151345i = 3;
                                this.f151354r = 0;
                                this.f151339c.m134766e(0);
                                ca1Var.m134766e(i14);
                            }
                            iM134763d = i14;
                            i10 = -1;
                            i13 = 4;
                        }
                    } else {
                        ca1Var.m134766e(iM134763d);
                    }
                    i9 = 7;
                    i10 = -1;
                }
            } else if (i12 != 1) {
                if (i12 == 2) {
                    byte[] bArrM134762c3 = this.f151339c.m134762c();
                    int iMin = Math.min(ca1Var.m134753a(), 10 - this.f151345i);
                    ca1Var.m134758a(bArrM134762c3, this.f151345i, iMin);
                    int i18 = this.f151345i + iMin;
                    this.f151345i = i18;
                    if (i18 == 10) {
                        this.f151343g.mo136064a(10, this.f151339c);
                        this.f151339c.m134766e(6);
                        ty1 ty1Var = this.f151343g;
                        int iM134781s = this.f151339c.m134781s() + 10;
                        this.f151344h = 4;
                        this.f151345i = 10;
                        this.f151356t = ty1Var;
                        this.f151357u = 0L;
                        this.f151354r = iM134781s;
                    }
                } else if (i12 == 3) {
                    int i19 = this.f151347k ? 7 : 5;
                    byte[] bArr4 = this.f151338b.f150263a;
                    int iMin2 = Math.min(ca1Var.m134753a(), i19 - this.f151345i);
                    ca1Var.m134758a(bArr4, this.f151345i, iMin2);
                    int i20 = this.f151345i + iMin2;
                    this.f151345i = i20;
                    if (i20 == i19) {
                        this.f151338b.m134272c(0);
                        if (this.f151352p) {
                            this.f151338b.m134274d(10);
                        } else {
                            int iM134269b3 = this.f151338b.m134269b(2) + 1;
                            if (iM134269b3 != 2) {
                                oo0.m139506d("AdtsReader", "Detected audio object type: " + iM134269b3 + ", but assuming AAC LC.");
                                iM134269b3 = 2;
                            }
                            this.f151338b.m134274d(5);
                            int iM134269b4 = this.f151338b.m134269b(3);
                            int i21 = this.f151350n;
                            byte[] bArr5 = {(byte) (((iM134269b3 << 3) & 248) | ((i21 >> 1) & i9)), (byte) (((iM134269b4 << 3) & 120) | ((i21 << i9) & 128))};
                            C21512e.a aVarM135620a = C21512e.m135620a(new ba1(2, bArr5), false);
                            k80 k80VarM138026a = new k80.C21912a().m138031b(this.f151341e).m138037e(MimeTypes.AUDIO_AAC).m138023a(aVarM135620a.f151771c).m138032c(aVarM135620a.f151770b).m138044l(aVarM135620a.f151769a).m138024a(Collections.singletonList(bArr5)).m138035d(this.f151340d).m138026a();
                            this.f151353q = 1024000000 / ((long) k80VarM138026a.f154437A);
                            this.f151342f.mo136066a(k80VarM138026a);
                            this.f151352p = true;
                        }
                        this.f151338b.m134274d(4);
                        int iM134269b5 = this.f151338b.m134269b(13);
                        int i22 = iM134269b5 - 7;
                        if (this.f151347k) {
                            i22 = iM134269b5 - 9;
                        }
                        ty1 ty1Var2 = this.f151342f;
                        long j3 = this.f151353q;
                        this.f151344h = 4;
                        this.f151345i = 0;
                        this.f151356t = ty1Var2;
                        this.f151357u = j3;
                        this.f151354r = i22;
                    }
                } else {
                    if (i12 != 4) {
                        throw new IllegalStateException();
                    }
                    int iMin3 = Math.min(ca1Var.m134753a(), this.f151354r - this.f151345i);
                    this.f151356t.mo136064a(iMin3, ca1Var);
                    int i23 = this.f151345i + iMin3;
                    this.f151345i = i23;
                    int i24 = this.f151354r;
                    if (i23 == i24) {
                        long j4 = this.f151355s;
                        if (j4 != C16907C.TIME_UNSET) {
                            this.f151356t.mo136065a(j4, 1, i24, 0, null);
                            this.f151355s += this.f151357u;
                        }
                        m135294d();
                    }
                }
            } else if (ca1Var.m134753a() != 0) {
                this.f151338b.f150263a[0] = ca1Var.m134762c()[ca1Var.m134763d()];
                this.f151338b.m134272c(2);
                int iM134269b6 = this.f151338b.m134269b(4);
                int i25 = this.f151350n;
                if (i25 == i10 || iM134269b6 == i25) {
                    if (!this.f151348l) {
                        this.f151348l = true;
                        this.f151349m = this.f151351o;
                        this.f151350n = iM134269b6;
                    }
                    this.f151344h = 3;
                    this.f151345i = 0;
                } else {
                    this.f151348l = false;
                    m135294d();
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f151341e = c21638d.m136513b();
        ty1 ty1VarMo135627a = i40Var.mo135627a(c21638d.m136514c(), 1);
        this.f151342f = ty1VarMo135627a;
        this.f151356t = ty1VarMo135627a;
        if (!this.f151337a) {
            this.f151343g = new f10();
            return;
        }
        c21638d.m136512a();
        ty1 ty1VarMo135627a2 = i40Var.mo135627a(c21638d.m136514c(), 5);
        this.f151343g = ty1VarMo135627a2;
        ty1VarMo135627a2.mo136066a(new k80.C21912a().m138031b(c21638d.m136513b()).m138037e(MimeTypes.APPLICATION_ID3).m138026a());
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }

    /* JADX INFO: renamed from: c */
    public final long m135295c() {
        return this.f151353q;
    }
}
