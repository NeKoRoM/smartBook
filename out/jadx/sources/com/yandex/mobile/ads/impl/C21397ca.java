package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ca */
/* JADX INFO: loaded from: classes2.dex */
public final class C21397ca implements g40 {

    /* JADX INFO: renamed from: d */
    private final ca1 f150845d;

    /* JADX INFO: renamed from: e */
    private final ba1 f150846e;

    /* JADX INFO: renamed from: f */
    private i40 f150847f;

    /* JADX INFO: renamed from: g */
    private long f150848g;

    /* JADX INFO: renamed from: j */
    private boolean f150851j;

    /* JADX INFO: renamed from: k */
    private boolean f150852k;

    /* JADX INFO: renamed from: l */
    private boolean f150853l;

    /* JADX INFO: renamed from: a */
    private final int f150842a = 0;

    /* JADX INFO: renamed from: b */
    private final C21458da f150843b = new C21458da();

    /* JADX INFO: renamed from: c */
    private final ca1 f150844c = new ca1(C13781a.f101803n);

    /* JADX INFO: renamed from: i */
    private int f150850i = -1;

    /* JADX INFO: renamed from: h */
    private long f150849h = -1;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.aj2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return C21397ca.m134749a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    public C21397ca() {
        ca1 ca1Var = new ca1(10);
        this.f150845d = ca1Var;
        this.f150846e = new ba1(ca1Var.m134762c());
    }

    /* JADX INFO: renamed from: a */
    private int m134748a(C21435cx c21435cx) throws IOException {
        int i3 = 0;
        while (true) {
            c21435cx.mo135105b(this.f150845d.m134762c(), 0, 10, false);
            this.f150845d.m134766e(0);
            if (this.f150845d.m134785w() != 4801587) {
                break;
            }
            this.f150845d.m134768f(3);
            int iM134781s = this.f150845d.m134781s();
            i3 += iM134781s + 10;
            c21435cx.m135100a(false, iM134781s);
        }
        c21435cx.mo135108c();
        c21435cx.m135100a(false, i3);
        if (this.f150849h == -1) {
            this.f150849h = i3;
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static g40[] m134749a() {
        return new g40[]{new C21397ca()};
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        if (this.f150847f == null) {
            throw new IllegalStateException();
        }
        C21435cx c21435cx = (C21435cx) h40Var;
        long jMo135102b = c21435cx.mo135102b();
        int i3 = this.f150842a;
        if (((i3 & 2) != 0 || ((i3 & 1) != 0 && jMo135102b != -1)) && !this.f150851j) {
            this.f150850i = -1;
            c21435cx.mo135108c();
            if (c21435cx.mo135097a() == 0) {
                m134748a(c21435cx);
            }
            long j3 = 0;
            int i4 = 0;
            while (c21435cx.mo135105b(this.f150845d.m134762c(), 0, 2, true)) {
                try {
                    this.f150845d.m134766e(0);
                    if ((this.f150845d.m134788z() & 65526) != 65520) {
                        i4 = 0;
                        break;
                    }
                    if (!c21435cx.mo135105b(this.f150845d.m134762c(), 0, 4, true)) {
                        break;
                    }
                    this.f150846e.m134272c(14);
                    int iM134269b = this.f150846e.m134269b(13);
                    if (iM134269b <= 6) {
                        this.f150851j = true;
                        throw ga1.m136630a("Malformed ADTS stream", (Exception) null);
                    }
                    j3 += (long) iM134269b;
                    i4++;
                    if (i4 == 1000 || !c21435cx.m135100a(true, iM134269b - 6)) {
                        break;
                        break;
                    }
                } catch (EOFException unused) {
                }
            }
            c21435cx.mo135108c();
            if (i4 > 0) {
                this.f150850i = (int) (j3 / ((long) i4));
            } else {
                this.f150850i = -1;
            }
            this.f150851j = true;
        }
        int i5 = c21435cx.read(this.f150844c.m134762c(), 0, C13781a.f101803n);
        boolean z2 = i5 == -1;
        if (!this.f150853l) {
            boolean z3 = (this.f150842a & 1) != 0 && this.f150850i > 0;
            if (!z3 || this.f150843b.m135295c() != C16907C.TIME_UNSET || z2) {
                if (!z3 || this.f150843b.m135295c() == C16907C.TIME_UNSET) {
                    this.f150847f.mo135629a(new lq1.C22017b(C16907C.TIME_UNSET, 0L));
                } else {
                    this.f150847f.mo135629a(new C21948kp((int) ((((long) this.f150850i) * 8000000) / this.f150843b.m135295c()), this.f150850i, jMo135102b, this.f150849h, (this.f150842a & 2) != 0));
                }
                this.f150853l = true;
            }
        }
        if (z2) {
            return -1;
        }
        this.f150844c.m134766e(0);
        this.f150844c.m134764d(i5);
        if (!this.f150852k) {
            this.f150843b.mo133893a(4, this.f150848g);
            this.f150852k = true;
        }
        this.f150843b.mo133894a(this.f150844c);
        return 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        this.f150852k = false;
        this.f150843b.mo133892a();
        this.f150848g = j4;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f150847f = i40Var;
        this.f150843b.mo133895a(i40Var, new g02.C21638d(Integer.MIN_VALUE, 0, 1));
        i40Var.mo135628a();
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        C21435cx c21435cx = (C21435cx) h40Var;
        int iM134748a = m134748a(c21435cx);
        int i3 = iM134748a;
        int i4 = 0;
        int i5 = 0;
        do {
            c21435cx.mo135105b(this.f150845d.m134762c(), 0, 2, false);
            this.f150845d.m134766e(0);
            if ((this.f150845d.m134788z() & 65526) == 65520) {
                i4++;
                if (i4 >= 4 && i5 > 188) {
                    return true;
                }
                c21435cx.mo135105b(this.f150845d.m134762c(), 0, 4, false);
                this.f150846e.m134272c(14);
                int iM134269b = this.f150846e.m134269b(13);
                if (iM134269b <= 6) {
                    i3++;
                    c21435cx.mo135108c();
                    c21435cx.m135100a(false, i3);
                } else {
                    c21435cx.m135100a(false, iM134269b - 6);
                    i5 += iM134269b;
                }
            } else {
                i3++;
                c21435cx.mo135108c();
                c21435cx.m135100a(false, i3);
            }
            i4 = 0;
            i5 = 0;
        } while (i3 - iM134748a < 8192);
        return false;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
