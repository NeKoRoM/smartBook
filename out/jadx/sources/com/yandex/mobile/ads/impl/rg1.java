package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class rg1 implements g40 {

    /* JADX INFO: renamed from: a */
    private final jy1 f157728a;

    /* JADX INFO: renamed from: e */
    private boolean f157732e;

    /* JADX INFO: renamed from: f */
    private boolean f157733f;

    /* JADX INFO: renamed from: g */
    private boolean f157734g;

    /* JADX INFO: renamed from: h */
    private long f157735h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private pg1 f157736i;

    /* JADX INFO: renamed from: j */
    private i40 f157737j;

    /* JADX INFO: renamed from: k */
    private boolean f157738k;

    /* JADX INFO: renamed from: c */
    private final ca1 f157730c = new ca1(4096);

    /* JADX INFO: renamed from: b */
    private final SparseArray<C22372a> f157729b = new SparseArray<>();

    /* JADX INFO: renamed from: d */
    private final qg1 f157731d = new qg1();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.rg1$a */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class C22372a {

        /* JADX INFO: renamed from: a */
        private final p10 f157739a;

        /* JADX INFO: renamed from: b */
        private final jy1 f157740b;

        /* JADX INFO: renamed from: c */
        private final ba1 f157741c = new ba1(new byte[64]);

        /* JADX INFO: renamed from: d */
        private boolean f157742d;

        /* JADX INFO: renamed from: e */
        private boolean f157743e;

        /* JADX INFO: renamed from: f */
        private boolean f157744f;

        /* JADX INFO: renamed from: g */
        private long f157745g;

        public C22372a(p10 p10Var, jy1 jy1Var) {
            this.f157739a = p10Var;
            this.f157740b = jy1Var;
        }
    }

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.hs2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return rg1.m140311a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    public rg1(jy1 jy1Var) {
        this.f157728a = jy1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static g40[] m140311a() {
        return new g40[]{new rg1(new jy1(0L))};
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        p10 ab0Var;
        if (this.f157737j == null) {
            throw new IllegalStateException();
        }
        C21435cx c21435cx = (C21435cx) h40Var;
        long jMo135102b = c21435cx.mo135102b();
        if (jMo135102b != -1 && !this.f157731d.m140068c()) {
            return this.f157731d.m140065a(c21435cx, od1Var);
        }
        if (!this.f157738k) {
            this.f157738k = true;
            if (this.f157731d.m140066a() != C16907C.TIME_UNSET) {
                pg1 pg1Var = new pg1(this.f157731d.m140067b(), this.f157731d.m140066a(), jMo135102b);
                this.f157736i = pg1Var;
                this.f157737j.mo135629a(pg1Var.m135797a());
            } else {
                this.f157737j.mo135629a(new lq1.C22017b(this.f157731d.m140066a(), 0L));
            }
        }
        pg1 pg1Var2 = this.f157736i;
        if (pg1Var2 != null && pg1Var2.m135799b()) {
            return this.f157736i.m135796a(c21435cx, od1Var);
        }
        c21435cx.mo135108c();
        long jMo135109d = jMo135102b != -1 ? jMo135102b - c21435cx.mo135109d() : -1L;
        if ((jMo135109d != -1 && jMo135109d < 4) || !c21435cx.mo135105b(this.f157730c.m134762c(), 0, 4, true)) {
            return -1;
        }
        this.f157730c.m134766e(0);
        int iM134770h = this.f157730c.m134770h();
        if (iM134770h == 441) {
            return -1;
        }
        if (iM134770h == 442) {
            c21435cx.mo135105b(this.f157730c.m134762c(), 0, 10, false);
            this.f157730c.m134766e(9);
            c21435cx.mo135098a((this.f157730c.m134782t() & 7) + 14);
            return 0;
        }
        if (iM134770h == 443) {
            c21435cx.mo135105b(this.f157730c.m134762c(), 0, 2, false);
            this.f157730c.m134766e(0);
            c21435cx.mo135098a(this.f157730c.m134788z() + 6);
            return 0;
        }
        if (((iM134770h & (-256)) >> 8) != 1) {
            c21435cx.mo135098a(1);
            return 0;
        }
        int i3 = iM134770h & 255;
        C22372a c22372a = this.f157729b.get(i3);
        if (!this.f157732e) {
            if (c22372a == null) {
                p10 p10Var = null;
                if (i3 == 189) {
                    ab0Var = new C22415s(null);
                    this.f157733f = true;
                    this.f157735h = c21435cx.mo135097a();
                } else if ((iM134770h & 224) == 192) {
                    ab0Var = new dx0(null);
                    this.f157733f = true;
                    this.f157735h = c21435cx.mo135097a();
                } else if ((iM134770h & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    ab0Var = new ab0(null);
                    this.f157734g = true;
                    this.f157735h = c21435cx.mo135097a();
                } else if (p10Var != null) {
                    p10Var.mo133895a(this.f157737j, new g02.C21638d(Integer.MIN_VALUE, i3, 256));
                    c22372a = new C22372a(p10Var, this.f157728a);
                    this.f157729b.put(i3, c22372a);
                }
                p10Var = ab0Var;
                if (p10Var != null) {
                    p10Var.mo133895a(this.f157737j, new g02.C21638d(Integer.MIN_VALUE, i3, 256));
                    c22372a = new C22372a(p10Var, this.f157728a);
                    this.f157729b.put(i3, c22372a);
                }
            }
            if (c21435cx.mo135097a() > ((this.f157733f && this.f157734g) ? this.f157735h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.f157732e = true;
                this.f157737j.mo135628a();
            }
        }
        c21435cx.mo135105b(this.f157730c.m134762c(), 0, 2, false);
        this.f157730c.m134766e(0);
        int iM134788z = this.f157730c.m134788z() + 6;
        if (c22372a == null) {
            c21435cx.mo135098a(iM134788z);
        } else {
            this.f157730c.m134761c(iM134788z);
            c21435cx.mo135101a(this.f157730c.m134762c(), 0, iM134788z, false);
            this.f157730c.m134766e(6);
            ca1 ca1Var = this.f157730c;
            ca1Var.m134758a(c22372a.f157741c.f150263a, 0, 3);
            c22372a.f157741c.m134272c(0);
            c22372a.f157741c.m134274d(8);
            c22372a.f157742d = c22372a.f157741c.m134277f();
            c22372a.f157743e = c22372a.f157741c.m134277f();
            c22372a.f157741c.m134274d(6);
            ca1Var.m134758a(c22372a.f157741c.f150263a, 0, c22372a.f157741c.m134269b(8));
            c22372a.f157741c.m134272c(0);
            c22372a.f157745g = 0L;
            if (c22372a.f157742d) {
                c22372a.f157741c.m134274d(4);
                long jM134269b = ((long) c22372a.f157741c.m134269b(3)) << 30;
                c22372a.f157741c.m134274d(1);
                long jM134269b2 = jM134269b | ((long) (c22372a.f157741c.m134269b(15) << 15));
                c22372a.f157741c.m134274d(1);
                long jM134269b3 = jM134269b2 | ((long) c22372a.f157741c.m134269b(15));
                c22372a.f157741c.m134274d(1);
                if (!c22372a.f157744f && c22372a.f157743e) {
                    c22372a.f157741c.m134274d(4);
                    long jM134269b4 = ((long) c22372a.f157741c.m134269b(3)) << 30;
                    c22372a.f157741c.m134274d(1);
                    long jM134269b5 = jM134269b4 | ((long) (c22372a.f157741c.m134269b(15) << 15));
                    c22372a.f157741c.m134274d(1);
                    long jM134269b6 = jM134269b5 | ((long) c22372a.f157741c.m134269b(15));
                    c22372a.f157741c.m134274d(1);
                    c22372a.f157740b.m137878b(jM134269b6);
                    c22372a.f157744f = true;
                }
                c22372a.f157745g = c22372a.f157740b.m137878b(jM134269b3);
            }
            c22372a.f157739a.mo133893a(4, c22372a.f157745g);
            c22372a.f157739a.mo133894a(ca1Var);
            c22372a.f157739a.mo133896b();
            ca1 ca1Var2 = this.f157730c;
            ca1Var2.m134764d(ca1Var2.m134759b());
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        boolean z2 = this.f157728a.m137879c() == C16907C.TIME_UNSET;
        if (!z2) {
            long jM137875a = this.f157728a.m137875a();
            if (jM137875a != C16907C.TIME_UNSET && jM137875a != 0 && jM137875a != j4) {
                this.f157728a.m137880c(j4);
            }
        } else if (z2) {
            this.f157728a.m137880c(j4);
        }
        pg1 pg1Var = this.f157736i;
        if (pg1Var != null) {
            pg1Var.m135798a(j4);
        }
        for (int i3 = 0; i3 < this.f157729b.size(); i3++) {
            C22372a c22372aValueAt = this.f157729b.valueAt(i3);
            c22372aValueAt.f157744f = false;
            c22372aValueAt.f157739a.mo133892a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f157737j = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        byte[] bArr = new byte[14];
        C21435cx c21435cx = (C21435cx) h40Var;
        c21435cx.mo135105b(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        c21435cx.m135100a(false, bArr[13] & 7);
        c21435cx.mo135105b(bArr, 0, 3, false);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
