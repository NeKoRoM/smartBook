package com.yandex.mobile.ads.impl;

import android.net.Uri;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class e80 implements g40 {

    /* JADX INFO: renamed from: f */
    private i40 f151862f;

    /* JADX INFO: renamed from: h */
    private boolean f151864h;

    /* JADX INFO: renamed from: i */
    private long f151865i;

    /* JADX INFO: renamed from: j */
    private int f151866j;

    /* JADX INFO: renamed from: k */
    private int f151867k;

    /* JADX INFO: renamed from: l */
    private int f151868l;

    /* JADX INFO: renamed from: m */
    private long f151869m;

    /* JADX INFO: renamed from: n */
    private boolean f151870n;

    /* JADX INFO: renamed from: o */
    private C21273ag f151871o;

    /* JADX INFO: renamed from: p */
    private j82 f151872p;

    /* JADX INFO: renamed from: a */
    private final ca1 f151857a = new ca1(4);

    /* JADX INFO: renamed from: b */
    private final ca1 f151858b = new ca1(9);

    /* JADX INFO: renamed from: c */
    private final ca1 f151859c = new ca1(11);

    /* JADX INFO: renamed from: d */
    private final ca1 f151860d = new ca1();

    /* JADX INFO: renamed from: e */
    private final dn1 f151861e = new dn1();

    /* JADX INFO: renamed from: g */
    private int f151863g = 1;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.tj2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return e80.m135725a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private ca1 m135724a(C21435cx c21435cx) throws IOException {
        if (this.f151868l > this.f151860d.m134759b()) {
            ca1 ca1Var = this.f151860d;
            ca1Var.m134756a(0, new byte[Math.max(ca1Var.m134759b() * 2, this.f151868l)]);
        } else {
            this.f151860d.m134766e(0);
        }
        this.f151860d.m134764d(this.f151868l);
        c21435cx.mo135101a(this.f151860d.m134762c(), 0, this.f151868l, false);
        return this.f151860d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ g40[] m135725a() {
        return new g40[]{new e80()};
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0006 A[SYNTHETIC] */
    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        long j3;
        boolean zM135514a;
        boolean z2;
        if (this.f151862f == null) {
            throw new IllegalStateException();
        }
        while (true) {
            int i3 = this.f151863g;
            if (i3 == 1) {
                if (!((C21435cx) h40Var).mo135101a(this.f151858b.m134762c(), 0, 9, true)) {
                    return -1;
                }
                this.f151858b.m134766e(0);
                this.f151858b.m134768f(4);
                int iM134782t = this.f151858b.m134782t();
                boolean z3 = (iM134782t & 4) != 0;
                boolean z4 = (iM134782t & 1) != 0;
                if (z3 && this.f151871o == null) {
                    this.f151871o = new C21273ag(this.f151862f.mo135627a(8, 1));
                }
                if (z4 && this.f151872p == null) {
                    this.f151872p = new j82(this.f151862f.mo135627a(9, 2));
                }
                this.f151862f.mo135628a();
                this.f151866j = this.f151858b.m134770h() - 5;
                this.f151863g = 2;
            } else if (i3 == 2) {
                ((C21435cx) h40Var).mo135098a(this.f151866j);
                this.f151866j = 0;
                this.f151863g = 3;
            } else if (i3 == 3) {
                if (!((C21435cx) h40Var).mo135101a(this.f151859c.m134762c(), 0, 11, true)) {
                    return -1;
                }
                this.f151859c.m134766e(0);
                this.f151867k = this.f151859c.m134782t();
                this.f151868l = this.f151859c.m134785w();
                this.f151869m = this.f151859c.m134785w();
                this.f151869m = (((long) (this.f151859c.m134782t() << 24)) | this.f151869m) * 1000;
                this.f151859c.m134768f(3);
                this.f151863g = 4;
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException();
                }
                if (this.f151864h) {
                    j3 = this.f151865i + this.f151869m;
                } else {
                    j3 = this.f151861e.m135513a() == C16907C.TIME_UNSET ? 0L : this.f151869m;
                }
                int i4 = this.f151867k;
                if (i4 == 8 && this.f151871o != null) {
                    if (!this.f151870n) {
                        this.f151862f.mo135629a(new lq1.C22017b(C16907C.TIME_UNSET, 0L));
                        this.f151870n = true;
                    }
                    C21273ag c21273ag = this.f151871o;
                    ca1 ca1VarM135724a = m135724a((C21435cx) h40Var);
                    c21273ag.m133941a(ca1VarM135724a);
                    zM135514a = c21273ag.m133940a(j3, ca1VarM135724a);
                } else if (i4 != 9 || this.f151872p == null) {
                    if (i4 != 18 || this.f151870n) {
                        ((C21435cx) h40Var).mo135098a(this.f151868l);
                        zM135514a = false;
                        z2 = false;
                    } else {
                        dn1 dn1Var = this.f151861e;
                        ca1 ca1VarM135724a2 = m135724a((C21435cx) h40Var);
                        dn1Var.getClass();
                        zM135514a = dn1Var.m135514a(j3, ca1VarM135724a2);
                        long jM135513a = this.f151861e.m135513a();
                        if (jM135513a != C16907C.TIME_UNSET) {
                            this.f151862f.mo135629a(new ng0(jM135513a, this.f151861e.m135515b(), this.f151861e.m135516c()));
                            this.f151870n = true;
                        }
                    }
                    if (!this.f151864h && zM135514a) {
                        this.f151864h = true;
                        this.f151865i = this.f151861e.m135513a() == C16907C.TIME_UNSET ? -this.f151869m : 0L;
                    }
                    this.f151866j = 4;
                    this.f151863g = 2;
                    if (z2) {
                        return 0;
                    }
                } else {
                    if (!this.f151870n) {
                        this.f151862f.mo135629a(new lq1.C22017b(C16907C.TIME_UNSET, 0L));
                        this.f151870n = true;
                    }
                    j82 j82Var = this.f151872p;
                    ca1 ca1VarM135724a3 = m135724a((C21435cx) h40Var);
                    zM135514a = j82Var.m137708a(ca1VarM135724a3) && j82Var.m137707a(j3, ca1VarM135724a3);
                }
                z2 = true;
                if (!this.f151864h) {
                    this.f151864h = true;
                    this.f151865i = this.f151861e.m135513a() == C16907C.TIME_UNSET ? -this.f151869m : 0L;
                }
                this.f151866j = 4;
                this.f151863g = 2;
                if (z2) {
                    return 0;
                }
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        if (j3 == 0) {
            this.f151863g = 1;
            this.f151864h = false;
        } else {
            this.f151863g = 3;
        }
        this.f151866j = 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f151862f = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        C21435cx c21435cx = (C21435cx) h40Var;
        c21435cx.mo135105b(this.f151857a.m134762c(), 0, 3, false);
        this.f151857a.m134766e(0);
        if (this.f151857a.m134785w() != 4607062) {
            return false;
        }
        c21435cx.mo135105b(this.f151857a.m134762c(), 0, 2, false);
        this.f151857a.m134766e(0);
        if ((this.f151857a.m134788z() & IronSourceConstants.INTERSTITIAL_DAILY_CAPPED) != 0) {
            return false;
        }
        c21435cx.mo135105b(this.f151857a.m134762c(), 0, 4, false);
        this.f151857a.m134766e(0);
        int iM134770h = this.f151857a.m134770h();
        c21435cx.mo135108c();
        c21435cx.m135100a(false, iM134770h);
        c21435cx.mo135105b(this.f151857a.m134762c(), 0, 4, false);
        this.f151857a.m134766e(0);
        return this.f151857a.m134770h() == 0;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
