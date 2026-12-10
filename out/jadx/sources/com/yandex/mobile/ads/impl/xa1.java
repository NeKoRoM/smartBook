package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes4.dex */
public final class xa1 implements g02 {

    /* JADX INFO: renamed from: a */
    private final p10 f160818a;

    /* JADX INFO: renamed from: b */
    private final ba1 f160819b = new ba1(new byte[10]);

    /* JADX INFO: renamed from: c */
    private int f160820c = 0;

    /* JADX INFO: renamed from: d */
    private int f160821d;

    /* JADX INFO: renamed from: e */
    private jy1 f160822e;

    /* JADX INFO: renamed from: f */
    private boolean f160823f;

    /* JADX INFO: renamed from: g */
    private boolean f160824g;

    /* JADX INFO: renamed from: h */
    private boolean f160825h;

    /* JADX INFO: renamed from: i */
    private int f160826i;

    /* JADX INFO: renamed from: j */
    private int f160827j;

    /* JADX INFO: renamed from: k */
    private boolean f160828k;

    /* JADX INFO: renamed from: l */
    private long f160829l;

    public xa1(p10 p10Var) {
        this.f160818a = p10Var;
    }

    /* JADX INFO: renamed from: a */
    private boolean m142695a(int i3, ca1 ca1Var, @Nullable byte[] bArr) {
        int iMin = Math.min(ca1Var.m134753a(), i3 - this.f160821d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            ca1Var.m134768f(iMin);
        } else {
            ca1Var.m134758a(bArr, this.f160821d, iMin);
        }
        int i4 = this.f160821d + iMin;
        this.f160821d = i4;
        return i4 == i3;
    }

    @Override // com.yandex.mobile.ads.impl.g02
    /* JADX INFO: renamed from: a */
    public final void mo136507a() {
        this.f160820c = 0;
        this.f160821d = 0;
        this.f160825h = false;
        this.f160818a.mo133892a();
    }

    @Override // com.yandex.mobile.ads.impl.g02
    /* JADX INFO: renamed from: a */
    public final void mo136508a(int i3, ca1 ca1Var) throws ga1 {
        int i4;
        if (this.f160822e == null) {
            throw new IllegalStateException();
        }
        int i5 = 2;
        int i6 = 3;
        int i7 = -1;
        int i8 = 0;
        if ((i3 & 1) != 0) {
            int i9 = this.f160820c;
            if (i9 != 0 && i9 != 1) {
                if (i9 == 2) {
                    oo0.m139506d("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i9 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f160827j != -1) {
                        oo0.m139506d("PesReader", "Unexpected start indicator: expected " + this.f160827j + " more bytes");
                    }
                    this.f160818a.mo133896b();
                }
            }
            this.f160820c = 1;
            this.f160821d = 0;
        }
        int i10 = i3;
        while (ca1Var.m134753a() > 0) {
            int i11 = this.f160820c;
            if (i11 == 0) {
                ca1Var.m134768f(ca1Var.m134753a());
            } else if (i11 != 1) {
                if (i11 != i5) {
                    if (i11 != i6) {
                        throw new IllegalStateException();
                    }
                    int iM134753a = ca1Var.m134753a();
                    int i12 = this.f160827j;
                    int i13 = i12 == i7 ? 0 : iM134753a - i12;
                    if (i13 > 0) {
                        iM134753a -= i13;
                        ca1Var.m134764d(ca1Var.m134763d() + iM134753a);
                    }
                    this.f160818a.mo133894a(ca1Var);
                    int i14 = this.f160827j;
                    if (i14 != i7) {
                        int i15 = i14 - iM134753a;
                        this.f160827j = i15;
                        if (i15 == 0) {
                            this.f160818a.mo133896b();
                            this.f160820c = 1;
                            this.f160821d = i8;
                        }
                    }
                } else if (m142695a(Math.min(10, this.f160826i), ca1Var, this.f160819b.f150263a) && m142695a(this.f160826i, ca1Var, (byte[]) null)) {
                    this.f160819b.m134272c(i8);
                    this.f160829l = C16907C.TIME_UNSET;
                    if (this.f160823f) {
                        this.f160819b.m134274d(4);
                        long jM134269b = ((long) this.f160819b.m134269b(i6)) << 30;
                        this.f160819b.m134274d(1);
                        long jM134269b2 = ((long) (this.f160819b.m134269b(15) << 15)) | jM134269b;
                        this.f160819b.m134274d(1);
                        long jM134269b3 = jM134269b2 | ((long) this.f160819b.m134269b(15));
                        this.f160819b.m134274d(1);
                        if (!this.f160825h && this.f160824g) {
                            this.f160819b.m134274d(4);
                            long jM134269b4 = ((long) this.f160819b.m134269b(i6)) << 30;
                            this.f160819b.m134274d(1);
                            long jM134269b5 = ((long) (this.f160819b.m134269b(15) << 15)) | jM134269b4;
                            this.f160819b.m134274d(1);
                            long jM134269b6 = jM134269b5 | ((long) this.f160819b.m134269b(15));
                            this.f160819b.m134274d(1);
                            this.f160822e.m137878b(jM134269b6);
                            this.f160825h = true;
                        }
                        this.f160829l = this.f160822e.m137878b(jM134269b3);
                    }
                    i10 |= this.f160828k ? 4 : 0;
                    this.f160818a.mo133893a(i10, this.f160829l);
                    this.f160820c = 3;
                    this.f160821d = 0;
                }
            } else if (m142695a(9, ca1Var, this.f160819b.f150263a)) {
                this.f160819b.m134272c(0);
                int iM134269b = this.f160819b.m134269b(24);
                if (iM134269b != 1) {
                    hn0.m137068a("Unexpected start code prefix: ", iM134269b, "PesReader");
                    this.f160827j = -1;
                    i4 = 0;
                } else {
                    this.f160819b.m134274d(8);
                    int iM134269b2 = this.f160819b.m134269b(16);
                    this.f160819b.m134274d(5);
                    this.f160828k = this.f160819b.m134277f();
                    this.f160819b.m134274d(2);
                    this.f160823f = this.f160819b.m134277f();
                    this.f160824g = this.f160819b.m134277f();
                    this.f160819b.m134274d(6);
                    int iM134269b3 = this.f160819b.m134269b(8);
                    this.f160826i = iM134269b3;
                    if (iM134269b2 == 0) {
                        this.f160827j = -1;
                    } else {
                        int i16 = (iM134269b2 - 3) - iM134269b3;
                        this.f160827j = i16;
                        if (i16 < 0) {
                            oo0.m139506d("PesReader", "Found negative packet payload size: " + this.f160827j);
                            this.f160827j = -1;
                        }
                        i4 = 2;
                    }
                    i4 = 2;
                }
                this.f160820c = i4;
                this.f160821d = 0;
            }
            i5 = 2;
            i6 = 3;
            i7 = -1;
            i8 = 0;
        }
    }

    @Override // com.yandex.mobile.ads.impl.g02
    /* JADX INFO: renamed from: a */
    public final void mo136509a(jy1 jy1Var, i40 i40Var, g02.C21638d c21638d) {
        this.f160822e = jy1Var;
        this.f160818a.mo133895a(i40Var, c21638d);
    }
}
