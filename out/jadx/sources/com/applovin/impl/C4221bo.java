package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.bo */
/* JADX INFO: loaded from: classes14.dex */
public final class C4221bo extends AbstractC4311e2 implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    private int f53444A;

    /* JADX INFO: renamed from: B */
    private long f53445B;

    /* JADX INFO: renamed from: n */
    private final Handler f53446n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4184ao f53447o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC4880ql f53448p;

    /* JADX INFO: renamed from: q */
    private final C4355f9 f53449q;

    /* JADX INFO: renamed from: r */
    private boolean f53450r;

    /* JADX INFO: renamed from: s */
    private boolean f53451s;

    /* JADX INFO: renamed from: t */
    private boolean f53452t;

    /* JADX INFO: renamed from: u */
    private int f53453u;

    /* JADX INFO: renamed from: v */
    private C4318e9 f53454v;

    /* JADX INFO: renamed from: w */
    private InterfaceC4800ol f53455w;

    /* JADX INFO: renamed from: x */
    private C4917rl f53456x;

    /* JADX INFO: renamed from: y */
    private AbstractC5099sl f53457y;

    /* JADX INFO: renamed from: z */
    private AbstractC5099sl f53458z;

    public C4221bo(InterfaceC4184ao interfaceC4184ao, Looper looper) {
        this(interfaceC4184ao, looper, InterfaceC4880ql.f57579a);
    }

    public C4221bo(InterfaceC4184ao interfaceC4184ao, Looper looper, InterfaceC4880ql interfaceC4880ql) {
        super(3);
        this.f53447o = (InterfaceC4184ao) AbstractC4198b1.m46363a(interfaceC4184ao);
        this.f53446n = looper == null ? null : AbstractC5288xp.m53930a(looper, (Handler.Callback) this);
        this.f53448p = interfaceC4880ql;
        this.f53449q = new C4355f9();
        this.f53445B = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    private long m46694A() {
        if (this.f53444A == -1) {
            return Long.MAX_VALUE;
        }
        AbstractC4198b1.m46363a(this.f53457y);
        if (this.f53444A >= this.f53457y.mo46228a()) {
            return Long.MAX_VALUE;
        }
        return this.f53457y.mo46230a(this.f53444A);
    }

    /* JADX INFO: renamed from: B */
    private void m46695B() {
        this.f53452t = true;
        this.f53455w = this.f53448p.mo50881b((C4318e9) AbstractC4198b1.m46363a(this.f53454v));
    }

    /* JADX INFO: renamed from: C */
    private void m46696C() {
        this.f53456x = null;
        this.f53444A = -1;
        AbstractC5099sl abstractC5099sl = this.f53457y;
        if (abstractC5099sl != null) {
            abstractC5099sl.mo45757g();
            this.f53457y = null;
        }
        AbstractC5099sl abstractC5099sl2 = this.f53458z;
        if (abstractC5099sl2 != null) {
            abstractC5099sl2.mo45757g();
            this.f53458z = null;
        }
    }

    /* JADX INFO: renamed from: D */
    private void m46697D() {
        m46696C();
        ((InterfaceC4800ol) AbstractC4198b1.m46363a(this.f53455w)).mo45740a();
        this.f53455w = null;
        this.f53453u = 0;
    }

    /* JADX INFO: renamed from: E */
    private void m46698E() {
        m46697D();
        m46695B();
    }

    /* JADX INFO: renamed from: a */
    private void m46699a(C4837pl c4837pl) {
        AbstractC4791oc.m50446a("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f53454v, c4837pl);
        m46702z();
        m46698E();
    }

    /* JADX INFO: renamed from: a */
    private void m46700a(List list) {
        this.f53447o.mo46235a(list);
    }

    /* JADX INFO: renamed from: b */
    private void m46701b(List list) {
        Handler handler = this.f53446n;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m46700a(list);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m46702z() {
        m46701b(Collections.emptyList());
    }

    @Override // com.applovin.impl.InterfaceC4914ri
    /* JADX INFO: renamed from: a */
    public int mo46703a(C4318e9 c4318e9) {
        if (this.f53448p.mo50880a(c4318e9)) {
            return d50.m47099a(c4318e9.f54133F == 0 ? 4 : 2);
        }
        return AbstractC4435hf.m48542h(c4318e9.f54146m) ? d50.m47099a(1) : d50.m47099a(0);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public void mo46704a(long j3, long j4) {
        boolean z2;
        if (mo47441k()) {
            long j5 = this.f53445B;
            if (j5 != C16907C.TIME_UNSET && j3 >= j5) {
                m46696C();
                this.f53451s = true;
            }
        }
        if (this.f53451s) {
            return;
        }
        if (this.f53458z == null) {
            ((InterfaceC4800ol) AbstractC4198b1.m46363a(this.f53455w)).mo45741a(j3);
            try {
                this.f53458z = (AbstractC5099sl) ((InterfaceC4800ol) AbstractC4198b1.m46363a(this.f53455w)).mo45747c();
            } catch (C4837pl e3) {
                m46699a(e3);
                return;
            }
        }
        if (mo47432b() != 2) {
            return;
        }
        if (this.f53457y != null) {
            long jM46694A = m46694A();
            z2 = false;
            while (jM46694A <= j3) {
                this.f53444A++;
                jM46694A = m46694A();
                z2 = true;
            }
        } else {
            z2 = false;
        }
        AbstractC5099sl abstractC5099sl = this.f53458z;
        if (abstractC5099sl != null) {
            if (!abstractC5099sl.m49371e()) {
                if (abstractC5099sl.f60677b <= j3) {
                    AbstractC5099sl abstractC5099sl2 = this.f53457y;
                    if (abstractC5099sl2 != null) {
                        abstractC5099sl2.mo45757g();
                    }
                    this.f53444A = abstractC5099sl.mo46229a(j3);
                    this.f53457y = abstractC5099sl;
                    this.f53458z = null;
                }
                AbstractC4198b1.m46363a(this.f53457y);
                m46701b(this.f53457y.mo46231b(j3));
            } else if (!z2 && m46694A() == Long.MAX_VALUE) {
                if (this.f53453u == 2) {
                    m46698E();
                } else {
                    m46696C();
                    this.f53451s = true;
                }
            }
            if (z2) {
                AbstractC4198b1.m46363a(this.f53457y);
                m46701b(this.f53457y.mo46231b(j3));
            }
        } else if (z2) {
            AbstractC4198b1.m46363a(this.f53457y);
            m46701b(this.f53457y.mo46231b(j3));
        }
        if (this.f53453u == 2) {
            return;
        }
        while (!this.f53450r) {
            try {
                C4917rl c4917rl = this.f53456x;
                if (c4917rl == null) {
                    c4917rl = (C4917rl) ((InterfaceC4800ol) AbstractC4198b1.m46363a(this.f53455w)).mo45748d();
                    if (c4917rl == null) {
                        return;
                    } else {
                        this.f53456x = c4917rl;
                    }
                }
                if (this.f53453u == 1) {
                    c4917rl.m49370e(4);
                    ((InterfaceC4800ol) AbstractC4198b1.m46363a(this.f53455w)).mo45744a(c4917rl);
                    this.f53456x = null;
                    this.f53453u = 2;
                    return;
                }
                int iM47424a = m47424a(this.f53449q, c4917rl, 0);
                if (iM47424a == -4) {
                    if (c4917rl.m49371e()) {
                        this.f53450r = true;
                        this.f53452t = false;
                    } else {
                        C4318e9 c4318e9 = this.f53449q.f54389b;
                        if (c4318e9 == null) {
                            return;
                        }
                        c4917rl.f57846j = c4318e9.f54150q;
                        c4917rl.m50369g();
                        this.f53452t &= !c4917rl.m49372f();
                    }
                    if (!this.f53452t) {
                        ((InterfaceC4800ol) AbstractC4198b1.m46363a(this.f53455w)).mo45744a(c4917rl);
                        this.f53456x = null;
                    }
                } else if (iM47424a == -3) {
                    return;
                }
            } catch (C4837pl e4) {
                m46699a(e4);
                return;
            }
        }
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46705a(long j3, boolean z2) {
        m46702z();
        this.f53450r = false;
        this.f53451s = false;
        this.f53445B = C16907C.TIME_UNSET;
        if (this.f53453u != 0) {
            m46698E();
        } else {
            m46696C();
            ((InterfaceC4800ol) AbstractC4198b1.m46363a(this.f53455w)).mo45745b();
        }
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46706a(C4318e9[] c4318e9Arr, long j3, long j4) {
        this.f53454v = c4318e9Arr[0];
        if (this.f53455w != null) {
            this.f53453u = 1;
        } else {
            m46695B();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m46707c(long j3) {
        AbstractC4198b1.m46369b(mo47441k());
        this.f53445B = j3;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: c */
    public boolean mo46708c() {
        return this.f53451s;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: d */
    public boolean mo46709d() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4877qi, com.applovin.impl.InterfaceC4914ri
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m46700a((List) message.obj);
        return true;
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: v */
    protected void mo46710v() {
        this.f53454v = null;
        this.f53445B = C16907C.TIME_UNSET;
        m46702z();
        m46697D();
    }
}
