package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
public final class c10 implements p10 {

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f150712b;

    /* JADX INFO: renamed from: c */
    private String f150713c;

    /* JADX INFO: renamed from: d */
    private ty1 f150714d;

    /* JADX INFO: renamed from: f */
    private int f150716f;

    /* JADX INFO: renamed from: g */
    private int f150717g;

    /* JADX INFO: renamed from: h */
    private long f150718h;

    /* JADX INFO: renamed from: i */
    private k80 f150719i;

    /* JADX INFO: renamed from: j */
    private int f150720j;

    /* JADX INFO: renamed from: a */
    private final ca1 f150711a = new ca1(new byte[18]);

    /* JADX INFO: renamed from: e */
    private int f150715e = 0;

    /* JADX INFO: renamed from: k */
    private long f150721k = C16907C.TIME_UNSET;

    public c10(@Nullable String str) {
        this.f150712b = str;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f150715e = 0;
        this.f150716f = 0;
        this.f150717g = 0;
        this.f150721k = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f150721k = j3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:42:0x0109  */
    /* JADX WARN: Code duplicated, block: B:44:0x0112  */
    /* JADX WARN: Code duplicated, block: B:45:0x0119  */
    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) {
        int i3;
        byte b3;
        boolean z2;
        int i4;
        int i5;
        byte b4;
        int i6;
        byte b5;
        int i7;
        if (this.f150714d == null) {
            throw new IllegalStateException();
        }
        while (ca1Var.m134753a() > 0) {
            int i8 = this.f150715e;
            if (i8 == 0) {
                while (ca1Var.m134753a() > 0) {
                    int i9 = this.f150717g << 8;
                    this.f150717g = i9;
                    int iM134782t = i9 | ca1Var.m134782t();
                    this.f150717g = iM134782t;
                    if (iM134782t == 2147385345 || iM134782t == -25230976 || iM134782t == 536864768 || iM134782t == -14745368) {
                        byte[] bArrM134762c = this.f150711a.m134762c();
                        int i10 = this.f150717g;
                        bArrM134762c[0] = (byte) ((i10 >> 24) & 255);
                        bArrM134762c[1] = (byte) ((i10 >> 16) & 255);
                        bArrM134762c[2] = (byte) ((i10 >> 8) & 255);
                        bArrM134762c[3] = (byte) (i10 & 255);
                        this.f150716f = 4;
                        this.f150717g = 0;
                        this.f150715e = 1;
                        break;
                    }
                }
            } else if (i8 == 1) {
                byte[] bArrM134762c2 = this.f150711a.m134762c();
                int iMin = Math.min(ca1Var.m134753a(), 18 - this.f150716f);
                ca1Var.m134758a(bArrM134762c2, this.f150716f, iMin);
                int i11 = this.f150716f + iMin;
                this.f150716f = i11;
                if (i11 == 18) {
                    byte[] bArrM134762c3 = this.f150711a.m134762c();
                    if (this.f150719i == null) {
                        k80 k80VarM135199a = d10.m135199a(bArrM134762c3, this.f150713c, this.f150712b);
                        this.f150719i = k80VarM135199a;
                        this.f150714d.mo136066a(k80VarM135199a);
                    }
                    byte b6 = bArrM134762c3[0];
                    if (b6 != -2) {
                        if (b6 == -1) {
                            i7 = ((bArrM134762c3[7] & 3) << 12) | ((bArrM134762c3[6] & 255) << 4) | ((bArrM134762c3[9] & 60) >> 2);
                        } else if (b6 != 31) {
                            i3 = ((bArrM134762c3[5] & 3) << 12) | ((bArrM134762c3[6] & 255) << 4);
                            b3 = bArrM134762c3[7];
                        } else {
                            i7 = ((bArrM134762c3[8] & 60) >> 2) | ((bArrM134762c3[6] & 3) << 12) | ((bArrM134762c3[7] & 255) << 4);
                        }
                        i4 = i7 + 1;
                        z2 = true;
                        if (z2) {
                            i4 = (i4 * 16) / 14;
                        }
                        this.f150720j = i4;
                        if (b6 != -2) {
                            if (b6 != -1) {
                                i5 = (bArrM134762c3[4] & 7) << 4;
                                b5 = bArrM134762c3[7];
                            } else if (b6 != 31) {
                                i5 = (bArrM134762c3[4] & 1) << 6;
                                b4 = bArrM134762c3[5];
                            } else {
                                i5 = (bArrM134762c3[5] & 7) << 4;
                                b5 = bArrM134762c3[6];
                            }
                            i6 = b5 & 60;
                            this.f150718h = (int) ((((long) ((((i6 >> 2) | i5) + 1) * 32)) * 1000000) / ((long) this.f150719i.f154437A));
                            this.f150711a.m134766e(0);
                            this.f150714d.mo136064a(18, this.f150711a);
                            this.f150715e = 2;
                        } else {
                            i5 = (bArrM134762c3[5] & 1) << 6;
                            b4 = bArrM134762c3[4];
                        }
                        i6 = b4 & 252;
                        this.f150718h = (int) ((((long) ((((i6 >> 2) | i5) + 1) * 32)) * 1000000) / ((long) this.f150719i.f154437A));
                        this.f150711a.m134766e(0);
                        this.f150714d.mo136064a(18, this.f150711a);
                        this.f150715e = 2;
                    } else {
                        i3 = ((bArrM134762c3[4] & 3) << 12) | ((bArrM134762c3[7] & 255) << 4);
                        b3 = bArrM134762c3[6];
                    }
                    i4 = (i3 | ((b3 & 240) >> 4)) + 1;
                    z2 = false;
                    if (z2) {
                        i4 = (i4 * 16) / 14;
                    }
                    this.f150720j = i4;
                    if (b6 != -2) {
                        if (b6 != -1) {
                            i5 = (bArrM134762c3[4] & 7) << 4;
                            b5 = bArrM134762c3[7];
                        } else if (b6 != 31) {
                            i5 = (bArrM134762c3[4] & 1) << 6;
                            b4 = bArrM134762c3[5];
                        } else {
                            i5 = (bArrM134762c3[5] & 7) << 4;
                            b5 = bArrM134762c3[6];
                        }
                        i6 = b5 & 60;
                        this.f150718h = (int) ((((long) ((((i6 >> 2) | i5) + 1) * 32)) * 1000000) / ((long) this.f150719i.f154437A));
                        this.f150711a.m134766e(0);
                        this.f150714d.mo136064a(18, this.f150711a);
                        this.f150715e = 2;
                    } else {
                        i5 = (bArrM134762c3[5] & 1) << 6;
                        b4 = bArrM134762c3[4];
                    }
                    i6 = b4 & 252;
                    this.f150718h = (int) ((((long) ((((i6 >> 2) | i5) + 1) * 32)) * 1000000) / ((long) this.f150719i.f154437A));
                    this.f150711a.m134766e(0);
                    this.f150714d.mo136064a(18, this.f150711a);
                    this.f150715e = 2;
                }
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(ca1Var.m134753a(), this.f150720j - this.f150716f);
                this.f150714d.mo136064a(iMin2, ca1Var);
                int i12 = this.f150716f + iMin2;
                this.f150716f = i12;
                int i13 = this.f150720j;
                if (i12 == i13) {
                    long j3 = this.f150721k;
                    if (j3 != C16907C.TIME_UNSET) {
                        this.f150714d.mo136065a(j3, 1, i13, 0, null);
                        this.f150721k += this.f150718h;
                    }
                    this.f150715e = 0;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f150713c = c21638d.m136513b();
        this.f150714d = i40Var.mo135627a(c21638d.m136514c(), 1);
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
