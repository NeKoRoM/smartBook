package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;

/* JADX INFO: loaded from: classes11.dex */
public final class om0 implements p10 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final String f156377a;

    /* JADX INFO: renamed from: b */
    private final ca1 f156378b;

    /* JADX INFO: renamed from: c */
    private final ba1 f156379c;

    /* JADX INFO: renamed from: d */
    private ty1 f156380d;

    /* JADX INFO: renamed from: e */
    private String f156381e;

    /* JADX INFO: renamed from: f */
    private k80 f156382f;

    /* JADX INFO: renamed from: g */
    private int f156383g;

    /* JADX INFO: renamed from: h */
    private int f156384h;

    /* JADX INFO: renamed from: i */
    private int f156385i;

    /* JADX INFO: renamed from: j */
    private int f156386j;

    /* JADX INFO: renamed from: k */
    private long f156387k;

    /* JADX INFO: renamed from: l */
    private boolean f156388l;

    /* JADX INFO: renamed from: m */
    private int f156389m;

    /* JADX INFO: renamed from: n */
    private int f156390n;

    /* JADX INFO: renamed from: o */
    private int f156391o;

    /* JADX INFO: renamed from: p */
    private boolean f156392p;

    /* JADX INFO: renamed from: q */
    private long f156393q;

    /* JADX INFO: renamed from: r */
    private int f156394r;

    /* JADX INFO: renamed from: s */
    private long f156395s;

    /* JADX INFO: renamed from: t */
    private int f156396t;

    /* JADX INFO: renamed from: u */
    @Nullable
    private String f156397u;

    public om0(@Nullable String str) {
        this.f156377a = str;
        ca1 ca1Var = new ca1(1024);
        this.f156378b = ca1Var;
        this.f156379c = new ba1(ca1Var.m134762c());
        this.f156387k = C16907C.TIME_UNSET;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133892a() {
        this.f156383g = 0;
        this.f156387k = C16907C.TIME_UNSET;
        this.f156388l = false;
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133893a(int i3, long j3) {
        if (j3 != C16907C.TIME_UNSET) {
            this.f156387k = j3;
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133894a(ca1 ca1Var) throws ga1 {
        int i3;
        boolean zM134277f;
        if (this.f156380d == null) {
            throw new IllegalStateException();
        }
        while (ca1Var.m134753a() > 0) {
            int i4 = this.f156383g;
            if (i4 != 0) {
                if (i4 == 1) {
                    int iM134782t = ca1Var.m134782t();
                    if ((iM134782t & 224) == 224) {
                        this.f156386j = iM134782t;
                        this.f156383g = 2;
                    } else if (iM134782t != 86) {
                        this.f156383g = 0;
                    }
                } else if (i4 == 2) {
                    int iM134782t2 = ((this.f156386j & (-225)) << 8) | ca1Var.m134782t();
                    this.f156385i = iM134782t2;
                    if (iM134782t2 > this.f156378b.m134762c().length) {
                        this.f156378b.m134761c(this.f156385i);
                        ba1 ba1Var = this.f156379c;
                        byte[] bArrM134762c = this.f156378b.m134762c();
                        ba1Var.getClass();
                        ba1Var.m134266a(bArrM134762c.length, bArrM134762c);
                    }
                    this.f156384h = 0;
                    this.f156383g = 3;
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(ca1Var.m134753a(), this.f156385i - this.f156384h);
                    ca1Var.m134758a(this.f156379c.f150263a, this.f156384h, iMin);
                    int i5 = this.f156384h + iMin;
                    this.f156384h = i5;
                    if (i5 == this.f156385i) {
                        this.f156379c.m134272c(0);
                        ba1 ba1Var2 = this.f156379c;
                        if (ba1Var2.m134277f()) {
                            if (this.f156388l) {
                            }
                            this.f156383g = 0;
                        } else {
                            this.f156388l = true;
                            int iM134269b = ba1Var2.m134269b(1);
                            int iM134269b2 = iM134269b == 1 ? ba1Var2.m134269b(1) : 0;
                            this.f156389m = iM134269b2;
                            if (iM134269b2 != 0) {
                                throw ga1.m136630a((String) null, (Exception) null);
                            }
                            if (iM134269b == 1) {
                                ba1Var2.m134269b((ba1Var2.m134269b(2) + 1) * 8);
                            }
                            if (!ba1Var2.m134277f()) {
                                throw ga1.m136630a((String) null, (Exception) null);
                            }
                            this.f156390n = ba1Var2.m134269b(6);
                            int iM134269b3 = ba1Var2.m134269b(4);
                            int iM134269b4 = ba1Var2.m134269b(3);
                            if (iM134269b3 != 0 || iM134269b4 != 0) {
                                throw ga1.m136630a((String) null, (Exception) null);
                            }
                            if (iM134269b == 0) {
                                int iM134275e = ba1Var2.m134275e();
                                int iM134268b = ba1Var2.m134268b();
                                C21512e.a aVarM135620a = C21512e.m135620a(ba1Var2, true);
                                this.f156397u = aVarM135620a.f151771c;
                                this.f156394r = aVarM135620a.f151769a;
                                this.f156396t = aVarM135620a.f151770b;
                                int iM134268b2 = iM134268b - ba1Var2.m134268b();
                                ba1Var2.m134272c(iM134275e);
                                byte[] bArr = new byte[(iM134268b2 + 7) / 8];
                                ba1Var2.m134267a(bArr, iM134268b2);
                                k80 k80VarM138026a = new k80.C21912a().m138031b(this.f156381e).m138037e(MimeTypes.AUDIO_AAC).m138023a(this.f156397u).m138032c(this.f156396t).m138044l(this.f156394r).m138024a(Collections.singletonList(bArr)).m138035d(this.f156377a).m138026a();
                                if (!k80VarM138026a.equals(this.f156382f)) {
                                    this.f156382f = k80VarM138026a;
                                    this.f156395s = 1024000000 / ((long) k80VarM138026a.f154437A);
                                    this.f156380d.mo136066a(k80VarM138026a);
                                }
                            } else {
                                int iM134269b5 = ba1Var2.m134269b((ba1Var2.m134269b(2) + 1) * 8);
                                int iM134268b3 = ba1Var2.m134268b();
                                C21512e.a aVarM135620a2 = C21512e.m135620a(ba1Var2, true);
                                this.f156397u = aVarM135620a2.f151771c;
                                this.f156394r = aVarM135620a2.f151769a;
                                this.f156396t = aVarM135620a2.f151770b;
                                ba1Var2.m134274d(iM134269b5 - (iM134268b3 - ba1Var2.m134268b()));
                            }
                            int iM134269b6 = ba1Var2.m134269b(3);
                            this.f156391o = iM134269b6;
                            if (iM134269b6 == 0) {
                                ba1Var2.m134274d(8);
                            } else if (iM134269b6 == 1) {
                                ba1Var2.m134274d(9);
                            } else if (iM134269b6 == 3 || iM134269b6 == 4 || iM134269b6 == 5) {
                                ba1Var2.m134274d(6);
                            } else {
                                if (iM134269b6 != 6 && iM134269b6 != 7) {
                                    throw new IllegalStateException();
                                }
                                ba1Var2.m134274d(1);
                            }
                            boolean zM134277f2 = ba1Var2.m134277f();
                            this.f156392p = zM134277f2;
                            this.f156393q = 0L;
                            if (zM134277f2) {
                                if (iM134269b == 1) {
                                    this.f156393q = ba1Var2.m134269b((ba1Var2.m134269b(2) + 1) * 8);
                                } else {
                                    do {
                                        zM134277f = ba1Var2.m134277f();
                                        this.f156393q = (this.f156393q << 8) + ((long) ba1Var2.m134269b(8));
                                    } while (zM134277f);
                                }
                            }
                            if (ba1Var2.m134277f()) {
                                ba1Var2.m134274d(8);
                            }
                        }
                        if (this.f156389m != 0) {
                            throw ga1.m136630a((String) null, (Exception) null);
                        }
                        if (this.f156390n != 0) {
                            throw ga1.m136630a((String) null, (Exception) null);
                        }
                        if (this.f156391o != 0) {
                            throw ga1.m136630a((String) null, (Exception) null);
                        }
                        int i6 = 0;
                        while (true) {
                            int iM134269b7 = ba1Var2.m134269b(8);
                            i3 = i6 + iM134269b7;
                            if (iM134269b7 != 255) {
                                break;
                            } else {
                                i6 = i3;
                            }
                        }
                        int iM134275e2 = ba1Var2.m134275e();
                        if ((iM134275e2 & 7) == 0) {
                            this.f156378b.m134766e(iM134275e2 >> 3);
                        } else {
                            ba1Var2.m134267a(this.f156378b.m134762c(), i3 * 8);
                            this.f156378b.m134766e(0);
                        }
                        this.f156380d.mo136064a(i3, this.f156378b);
                        long j3 = this.f156387k;
                        if (j3 != C16907C.TIME_UNSET) {
                            this.f156380d.mo136065a(j3, 1, i3, 0, null);
                            this.f156387k += this.f156395s;
                        }
                        if (this.f156392p) {
                            ba1Var2.m134274d((int) this.f156393q);
                        }
                        this.f156383g = 0;
                    } else {
                        continue;
                    }
                }
            } else if (ca1Var.m134782t() == 86) {
                this.f156383g = 1;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: a */
    public final void mo133895a(i40 i40Var, g02.C21638d c21638d) {
        c21638d.m136512a();
        this.f156380d = i40Var.mo135627a(c21638d.m136514c(), 1);
        this.f156381e = c21638d.m136513b();
    }

    @Override // com.yandex.mobile.ads.impl.p10
    /* JADX INFO: renamed from: b */
    public final void mo133896b() {
    }
}
