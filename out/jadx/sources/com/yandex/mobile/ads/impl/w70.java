package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.monetization.ads.exo.metadata.Metadata;
import com.monetization.ads.exo.metadata.flac.PictureFrame;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public final class w70 implements g40 {

    /* JADX INFO: renamed from: e */
    private i40 f160437e;

    /* JADX INFO: renamed from: f */
    private ty1 f160438f;

    /* JADX INFO: renamed from: h */
    @Nullable
    private Metadata f160440h;

    /* JADX INFO: renamed from: i */
    private b80 f160441i;

    /* JADX INFO: renamed from: j */
    private int f160442j;

    /* JADX INFO: renamed from: k */
    private int f160443k;

    /* JADX INFO: renamed from: l */
    private v70 f160444l;

    /* JADX INFO: renamed from: m */
    private int f160445m;

    /* JADX INFO: renamed from: n */
    private long f160446n;

    /* JADX INFO: renamed from: a */
    private final byte[] f160433a = new byte[42];

    /* JADX INFO: renamed from: b */
    private final ca1 f160434b = new ca1(0, new byte[32768]);

    /* JADX INFO: renamed from: c */
    private final boolean f160435c = false;

    /* JADX INFO: renamed from: d */
    private final x70.C22734a f160436d = new x70.C22734a();

    /* JADX INFO: renamed from: g */
    private int f160439g = 0;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.wv2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return w70.m142307a();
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
    public static g40[] m142307a() {
        return new g40[]{new w70()};
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        boolean zM134277f;
        lq1 c22017b;
        boolean z2;
        long j3;
        boolean zM142673a;
        boolean z3 = true;
        int i3 = this.f160439g;
        Metadata metadata = null;
        if (i3 == 0) {
            boolean z4 = this.f160435c;
            C21435cx c21435cx = (C21435cx) h40Var;
            c21435cx.mo135108c();
            long jMo135109d = c21435cx.mo135109d();
            Metadata metadataM138850a = new me0().m138850a(c21435cx, !z4 ? null : le0.f155057b);
            if (metadataM138850a != null && metadataM138850a.m116246c() != 0) {
                metadata = metadataM138850a;
            }
            c21435cx.mo135098a((int) (c21435cx.mo135109d() - jMo135109d));
            this.f160440h = metadata;
            this.f160439g = 1;
            return 0;
        }
        if (i3 == 1) {
            byte[] bArr = this.f160433a;
            C21435cx c21435cx2 = (C21435cx) h40Var;
            c21435cx2.mo135105b(bArr, 0, bArr.length, false);
            c21435cx2.mo135108c();
            this.f160439g = 2;
            return 0;
        }
        if (i3 == 2) {
            ca1 ca1Var = new ca1(4);
            ((C21435cx) h40Var).mo135101a(ca1Var.m134762c(), 0, 4, false);
            if (ca1Var.m134784v() != 1716281667) {
                throw ga1.m136630a("Failed to read FLAC stream marker.", (Exception) null);
            }
            this.f160439g = 3;
            return 0;
        }
        if (i3 == 3) {
            b80 b80VarM134243a = this.f160441i;
            do {
                C21435cx c21435cx3 = (C21435cx) h40Var;
                c21435cx3.mo135108c();
                byte[] bArr2 = new byte[4];
                ba1 ba1Var = new ba1(4, bArr2);
                c21435cx3.mo135105b(bArr2, 0, 4, false);
                zM134277f = ba1Var.m134277f();
                int iM134269b = ba1Var.m134269b(7);
                int iM134269b2 = ba1Var.m134269b(24) + 4;
                if (iM134269b == 0) {
                    byte[] bArr3 = new byte[38];
                    c21435cx3.mo135101a(bArr3, 0, 38, false);
                    b80VarM134243a = new b80(4, bArr3);
                } else {
                    if (b80VarM134243a == null) {
                        throw new IllegalArgumentException();
                    }
                    if (iM134269b == 3) {
                        ca1 ca1Var2 = new ca1(iM134269b2);
                        c21435cx3.mo135101a(ca1Var2.m134762c(), 0, iM134269b2, false);
                        b80VarM134243a = b80VarM134243a.m134242a(y70.m143100a(ca1Var2));
                    } else if (iM134269b == 4) {
                        ca1 ca1Var3 = new ca1(iM134269b2);
                        c21435cx3.mo135101a(ca1Var3.m134762c(), 0, iM134269b2, false);
                        ca1Var3.m134768f(4);
                        b80VarM134243a = b80VarM134243a.m134246b(Arrays.asList(eb2.m135750a(ca1Var3, false, false).f151883a));
                    } else if (iM134269b == 6) {
                        ca1 ca1Var4 = new ca1(iM134269b2);
                        c21435cx3.mo135101a(ca1Var4.m134762c(), 0, iM134269b2, false);
                        ca1Var4.m134768f(4);
                        int iM134770h = ca1Var4.m134770h();
                        String strM134754a = ca1Var4.m134754a(ca1Var4.m134770h(), C21557em.f152017a);
                        String strM134754a2 = ca1Var4.m134754a(ca1Var4.m134770h(), C21557em.f152019c);
                        int iM134770h2 = ca1Var4.m134770h();
                        int iM134770h3 = ca1Var4.m134770h();
                        int iM134770h4 = ca1Var4.m134770h();
                        int iM134770h5 = ca1Var4.m134770h();
                        int iM134770h6 = ca1Var4.m134770h();
                        byte[] bArr4 = new byte[iM134770h6];
                        ca1Var4.m134758a(bArr4, 0, iM134770h6);
                        b80VarM134243a = b80VarM134243a.m134243a(yf0.m143217a(new PictureFrame(iM134770h, strM134754a, strM134754a2, iM134770h2, iM134770h3, iM134770h4, iM134770h5, bArr4)));
                    } else {
                        c21435cx3.mo135098a(iM134269b2);
                    }
                }
                int i4 = u12.f159069a;
                this.f160441i = b80VarM134243a;
            } while (!zM134277f);
            this.f160442j = Math.max(b80VarM134243a.f150236c, 6);
            this.f160438f.mo136066a(this.f160441i.m134244a(this.f160433a, this.f160440h));
            this.f160439g = 4;
            return 0;
        }
        long j4 = 0;
        if (i3 == 4) {
            C21435cx c21435cx4 = (C21435cx) h40Var;
            c21435cx4.mo135108c();
            ca1 ca1Var5 = new ca1(2);
            c21435cx4.mo135105b(ca1Var5.m134762c(), 0, 2, false);
            int iM134788z = ca1Var5.m134788z();
            if ((iM134788z >> 2) != 16382) {
                c21435cx4.mo135108c();
                throw ga1.m136630a("First frame does not start with sync code.", (Exception) null);
            }
            c21435cx4.mo135108c();
            this.f160443k = iM134788z;
            i40 i40Var = this.f160437e;
            int i5 = u12.f159069a;
            long jMo135097a = c21435cx4.mo135097a();
            long jMo135102b = c21435cx4.mo135102b();
            this.f160441i.getClass();
            b80 b80Var = this.f160441i;
            if (b80Var.f150244k != null) {
                c22017b = new a80(b80Var, jMo135097a);
            } else if (jMo135102b == -1 || b80Var.f150243j <= 0) {
                c22017b = new lq1.C22017b(b80Var.m134245b(), 0L);
            } else {
                v70 v70Var = new v70(b80Var, this.f160443k, jMo135097a, jMo135102b);
                this.f160444l = v70Var;
                c22017b = v70Var.m135797a();
            }
            i40Var.mo135629a(c22017b);
            this.f160439g = 5;
            return 0;
        }
        if (i3 != 5) {
            throw new IllegalStateException();
        }
        this.f160438f.getClass();
        this.f160441i.getClass();
        v70 v70Var2 = this.f160444l;
        if (v70Var2 != null && v70Var2.m135799b()) {
            return this.f160444l.m135796a((C21435cx) h40Var, od1Var);
        }
        if (this.f160446n == -1) {
            b80 b80Var2 = this.f160441i;
            C21435cx c21435cx5 = (C21435cx) h40Var;
            c21435cx5.mo135108c();
            c21435cx5.m135100a(false, 1);
            byte[] bArr5 = new byte[1];
            c21435cx5.mo135105b(bArr5, 0, 1, false);
            boolean z5 = (bArr5[0] & 1) == 1;
            c21435cx5.m135100a(false, 2);
            int i6 = z5 ? 7 : 6;
            ca1 ca1Var6 = new ca1(i6);
            byte[] bArrM134762c = ca1Var6.m134762c();
            int i7 = 0;
            while (i7 < i6) {
                int iM135107c = c21435cx5.m135107c(bArrM134762c, i7, i6 - i7);
                if (iM135107c == -1) {
                    break;
                }
                i7 += iM135107c;
            }
            ca1Var6.m134764d(i7);
            c21435cx5.mo135108c();
            try {
                long jM134752A = ca1Var6.m134752A();
                if (!z5) {
                    jM134752A *= (long) b80Var2.f150235b;
                }
                j4 = jM134752A;
            } catch (NumberFormatException unused) {
                z3 = false;
            }
            if (!z3) {
                throw ga1.m136630a((String) null, (Exception) null);
            }
            this.f160446n = j4;
            return 0;
        }
        int iM134765e = this.f160434b.m134765e();
        if (iM134765e < 32768) {
            int i8 = ((C21435cx) h40Var).read(this.f160434b.m134762c(), iM134765e, 32768 - iM134765e);
            z2 = i8 == -1;
            if (!z2) {
                this.f160434b.m134764d(iM134765e + i8);
            } else if (this.f160434b.m134753a() == 0) {
                long j5 = this.f160446n * 1000000;
                b80 b80Var3 = this.f160441i;
                int i9 = u12.f159069a;
                this.f160438f.mo136065a(j5 / ((long) b80Var3.f150238e), 1, this.f160445m, 0, null);
                return -1;
            }
        } else {
            z2 = false;
        }
        int iM134763d = this.f160434b.m134763d();
        int i10 = this.f160445m;
        int i11 = this.f160442j;
        if (i10 < i11) {
            ca1 ca1Var7 = this.f160434b;
            ca1Var7.m134768f(Math.min(i11 - i10, ca1Var7.m134753a()));
        }
        ca1 ca1Var8 = this.f160434b;
        this.f160441i.getClass();
        int iM134763d2 = ca1Var8.m134763d();
        while (true) {
            if (iM134763d2 > ca1Var8.m134765e() - 16) {
                if (z2) {
                    while (true) {
                        if (iM134763d2 <= ca1Var8.m134765e() - this.f160442j) {
                            ca1Var8.m134766e(iM134763d2);
                            try {
                                zM142673a = x70.m142673a(ca1Var8, this.f160441i, this.f160443k, this.f160436d);
                            } catch (IndexOutOfBoundsException unused2) {
                                zM142673a = false;
                            }
                            if (ca1Var8.m134763d() <= ca1Var8.m134765e() && zM142673a) {
                                ca1Var8.m134766e(iM134763d2);
                                j3 = this.f160436d.f160790a;
                                break;
                            }
                            iM134763d2++;
                        } else {
                            ca1Var8.m134766e(ca1Var8.m134765e());
                        }
                    }
                } else {
                    ca1Var8.m134766e(iM134763d2);
                }
                j3 = -1;
                break;
            }
            ca1Var8.m134766e(iM134763d2);
            if (x70.m142673a(ca1Var8, this.f160441i, this.f160443k, this.f160436d)) {
                ca1Var8.m134766e(iM134763d2);
                j3 = this.f160436d.f160790a;
                break;
            }
            iM134763d2++;
        }
        int iM134763d3 = this.f160434b.m134763d() - iM134763d;
        this.f160434b.m134766e(iM134763d);
        this.f160438f.mo136064a(iM134763d3, this.f160434b);
        int i12 = this.f160445m + iM134763d3;
        this.f160445m = i12;
        if (j3 != -1) {
            long j6 = this.f160446n * 1000000;
            b80 b80Var4 = this.f160441i;
            int i13 = u12.f159069a;
            this.f160438f.mo136065a(j6 / ((long) b80Var4.f150238e), 1, i12, 0, null);
            this.f160445m = 0;
            this.f160446n = j3;
        }
        if (this.f160434b.m134753a() >= 16) {
            return 0;
        }
        int iM134753a = this.f160434b.m134753a();
        System.arraycopy(this.f160434b.m134762c(), this.f160434b.m134763d(), this.f160434b.m134762c(), 0, iM134753a);
        this.f160434b.m134766e(0);
        this.f160434b.m134764d(iM134753a);
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        if (j3 == 0) {
            this.f160439g = 0;
        } else {
            v70 v70Var = this.f160444l;
            if (v70Var != null) {
                v70Var.m135798a(j4);
            }
        }
        this.f160446n = j4 != 0 ? -1L : 0L;
        this.f160445m = 0;
        this.f160434b.m134761c(0);
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f160437e = i40Var;
        this.f160438f = i40Var.mo135627a(0, 1);
        i40Var.mo135628a();
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        C21435cx c21435cx = (C21435cx) h40Var;
        Metadata metadataM138850a = new me0().m138850a(c21435cx, le0.f155057b);
        if (metadataM138850a != null) {
            metadataM138850a.m116246c();
        }
        ca1 ca1Var = new ca1(4);
        c21435cx.mo135105b(ca1Var.m134762c(), 0, 4, false);
        return ca1Var.m134784v() == 1716281667;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
