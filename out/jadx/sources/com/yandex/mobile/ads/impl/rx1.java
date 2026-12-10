package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class rx1 extends AbstractC22319qi implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    private int f158112A;

    /* JADX INFO: renamed from: B */
    private long f158113B;

    /* JADX INFO: renamed from: n */
    @Nullable
    private final Handler f158114n;

    /* JADX INFO: renamed from: o */
    private final qx1 f158115o;

    /* JADX INFO: renamed from: p */
    private final nw1 f158116p;

    /* JADX INFO: renamed from: q */
    private final l80 f158117q;

    /* JADX INFO: renamed from: r */
    private boolean f158118r;

    /* JADX INFO: renamed from: s */
    private boolean f158119s;

    /* JADX INFO: renamed from: t */
    private boolean f158120t;

    /* JADX INFO: renamed from: u */
    private int f158121u;

    /* JADX INFO: renamed from: v */
    @Nullable
    private k80 f158122v;

    /* JADX INFO: renamed from: w */
    @Nullable
    private lw1 f158123w;

    /* JADX INFO: renamed from: x */
    @Nullable
    private ow1 f158124x;

    /* JADX INFO: renamed from: y */
    @Nullable
    private pw1 f158125y;

    /* JADX INFO: renamed from: z */
    @Nullable
    private pw1 f158126z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx1(qx1 qx1Var, @Nullable Looper looper) {
        super(3);
        nw1 nw1Var = nw1.f156048a;
        this.f158115o = (qx1) C21988le.m138527a(qx1Var);
        this.f158114n = looper == null ? null : u12.m141290a(looper, (Handler.Callback) this);
        this.f158116p = nw1Var;
        this.f158117q = new l80();
        this.f158113B = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: A */
    private void m140576A() {
        this.f158124x = null;
        this.f158112A = -1;
        pw1 pw1Var = this.f158125y;
        if (pw1Var != null) {
            pw1Var.mo135584h();
            this.f158125y = null;
        }
        pw1 pw1Var2 = this.f158126z;
        if (pw1Var2 != null) {
            pw1Var2.mo135584h();
            this.f158126z = null;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m140577B() {
        m140576A();
        lw1 lw1Var = this.f158123w;
        lw1Var.getClass();
        lw1Var.release();
        this.f158123w = null;
        this.f158121u = 0;
    }

    /* JADX INFO: renamed from: y */
    private long m140578y() {
        if (this.f158112A == -1) {
            return Long.MAX_VALUE;
        }
        this.f158125y.getClass();
        if (this.f158112A >= this.f158125y.mo135110a()) {
            return Long.MAX_VALUE;
        }
        return this.f158125y.mo135112a(this.f158112A);
    }

    /* JADX INFO: renamed from: z */
    private void m140579z() {
        this.f158120t = true;
        nw1 nw1Var = this.f158116p;
        k80 k80Var = this.f158122v;
        k80Var.getClass();
        this.f158123w = ((nw1.C22150a) nw1Var).m139260a(k80Var);
    }

    @Override // com.yandex.mobile.ads.impl.oi1
    /* JADX INFO: renamed from: a */
    public final int mo116251a(k80 k80Var) {
        if (((nw1.C22150a) this.f158116p).m139261b(k80Var)) {
            return yo2.m143305b(k80Var.f154442F == 0 ? 4 : 2, 0, 0);
        }
        return xv0.m142845e(k80Var.f154455m) ? yo2.m143305b(1, 0, 0) : yo2.m143305b(0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final void mo116252a(long j3, long j4) throws C21373bw {
        boolean z2;
        List<C22460ss> listMo135113b;
        Handler handler;
        if (mo139152k()) {
            long j5 = this.f158113B;
            if (j5 != C16907C.TIME_UNSET && j3 >= j5) {
                m140576A();
                this.f158119s = true;
            }
        }
        if (this.f158119s) {
            return;
        }
        if (this.f158126z == null) {
            lw1 lw1Var = this.f158123w;
            lw1Var.getClass();
            lw1Var.mo134085a(j3);
            try {
                lw1 lw1Var2 = this.f158123w;
                lw1Var2.getClass();
                this.f158126z = lw1Var2.mo139944a();
            } catch (mw1 e3) {
                oo0.m139502a("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f158122v, e3);
                List<C22460ss> listEmptyList = Collections.emptyList();
                Handler handler2 = this.f158114n;
                if (handler2 != null) {
                    handler2.obtainMessage(0, listEmptyList).sendToTarget();
                } else {
                    this.f158115o.onCues(listEmptyList);
                    this.f158115o.mo140197a(new C22580us(listEmptyList));
                }
                m140577B();
                m140579z();
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f158125y != null) {
            long jM140578y = m140578y();
            z2 = false;
            while (jM140578y <= j3) {
                this.f158112A++;
                jM140578y = m140578y();
                z2 = true;
            }
        } else {
            z2 = false;
        }
        pw1 pw1Var = this.f158126z;
        if (pw1Var != null) {
            if (!pw1Var.m134519f()) {
                if (pw1Var.f151690c <= j3) {
                    pw1 pw1Var2 = this.f158125y;
                    if (pw1Var2 != null) {
                        pw1Var2.mo135584h();
                    }
                    this.f158112A = pw1Var.mo135111a(j3);
                    this.f158125y = pw1Var;
                    this.f158126z = null;
                }
                this.f158125y.getClass();
                listMo135113b = this.f158125y.mo135113b(j3);
                handler = this.f158114n;
                if (handler != null) {
                    handler.obtainMessage(0, listMo135113b).sendToTarget();
                } else {
                    this.f158115o.onCues(listMo135113b);
                    this.f158115o.mo140197a(new C22580us(listMo135113b));
                }
            } else if (!z2 && m140578y() == Long.MAX_VALUE) {
                if (this.f158121u == 2) {
                    m140577B();
                    m140579z();
                } else {
                    m140576A();
                    this.f158119s = true;
                }
            }
            if (z2) {
                this.f158125y.getClass();
                listMo135113b = this.f158125y.mo135113b(j3);
                handler = this.f158114n;
                if (handler != null) {
                    handler.obtainMessage(0, listMo135113b).sendToTarget();
                } else {
                    this.f158115o.onCues(listMo135113b);
                    this.f158115o.mo140197a(new C22580us(listMo135113b));
                }
            }
        } else if (z2) {
            this.f158125y.getClass();
            listMo135113b = this.f158125y.mo135113b(j3);
            handler = this.f158114n;
            if (handler != null) {
                handler.obtainMessage(0, listMo135113b).sendToTarget();
            } else {
                this.f158115o.onCues(listMo135113b);
                this.f158115o.mo140197a(new C22580us(listMo135113b));
            }
        }
        if (this.f158121u == 2) {
            return;
        }
        while (!this.f158118r) {
            try {
                ow1 ow1VarMo139946b = this.f158124x;
                if (ow1VarMo139946b == null) {
                    lw1 lw1Var3 = this.f158123w;
                    lw1Var3.getClass();
                    ow1VarMo139946b = lw1Var3.mo139946b();
                    if (ow1VarMo139946b == null) {
                        return;
                    } else {
                        this.f158124x = ow1VarMo139946b;
                    }
                }
                if (this.f158121u == 1) {
                    ow1VarMo139946b.m134516d(4);
                    lw1 lw1Var4 = this.f158123w;
                    lw1Var4.getClass();
                    lw1Var4.mo139945a(ow1VarMo139946b);
                    this.f158124x = null;
                    this.f158121u = 2;
                    return;
                }
                int iM140071a = m140071a(this.f158117q, ow1VarMo139946b, 0);
                if (iM140071a == -4) {
                    if (ow1VarMo139946b.m134519f()) {
                        this.f158118r = true;
                        this.f158120t = false;
                    } else {
                        k80 k80Var = this.f158117q.f155015b;
                        if (k80Var == null) {
                            return;
                        }
                        ow1VarMo139946b.f156507j = k80Var.f154459q;
                        ow1VarMo139946b.m135088h();
                        this.f158120t &= !ow1VarMo139946b.m134520g();
                    }
                    if (!this.f158120t) {
                        lw1 lw1Var5 = this.f158123w;
                        lw1Var5.getClass();
                        lw1Var5.mo139945a(ow1VarMo139946b);
                        this.f158124x = null;
                    }
                } else if (iM140071a == -3) {
                    return;
                }
            } catch (mw1 e4) {
                oo0.m139502a("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f158122v, e4);
                List<C22460ss> listEmptyList2 = Collections.emptyList();
                Handler handler3 = this.f158114n;
                if (handler3 != null) {
                    handler3.obtainMessage(0, listEmptyList2).sendToTarget();
                } else {
                    this.f158115o.onCues(listEmptyList2);
                    this.f158115o.mo140197a(new C22580us(listEmptyList2));
                }
                m140577B();
                m140579z();
                return;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116253a(long j3, boolean z2) {
        List<C22460ss> listEmptyList = Collections.emptyList();
        Handler handler = this.f158114n;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            this.f158115o.onCues(listEmptyList);
            this.f158115o.mo140197a(new C22580us(listEmptyList));
        }
        this.f158118r = false;
        this.f158119s = false;
        this.f158113B = C16907C.TIME_UNSET;
        if (this.f158121u != 0) {
            m140577B();
            m140579z();
        } else {
            m140576A();
            lw1 lw1Var = this.f158123w;
            lw1Var.getClass();
            lw1Var.flush();
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: a */
    protected final void mo116254a(k80[] k80VarArr, long j3, long j4) {
        this.f158122v = k80VarArr[0];
        if (this.f158123w != null) {
            this.f158121u = 1;
        } else {
            m140579z();
        }
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi, com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: a */
    public final boolean mo116255a() {
        return this.f158119s;
    }

    /* JADX INFO: renamed from: c */
    public final void m140580c(long j3) {
        if (!mo139152k()) {
            throw new IllegalStateException();
        }
        this.f158113B = j3;
    }

    @Override // com.yandex.mobile.ads.impl.ni1
    /* JADX INFO: renamed from: d */
    public final boolean mo116256d() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.ni1, com.yandex.mobile.ads.impl.oi1
    public final String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        List<C22460ss> list = (List) message.obj;
        this.f158115o.onCues(list);
        this.f158115o.mo140197a(new C22580us(list));
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22319qi
    /* JADX INFO: renamed from: u */
    protected final void mo116257u() {
        this.f158122v = null;
        this.f158113B = C16907C.TIME_UNSET;
        List<C22460ss> listEmptyList = Collections.emptyList();
        Handler handler = this.f158114n;
        if (handler != null) {
            handler.obtainMessage(0, listEmptyList).sendToTarget();
        } else {
            this.f158115o.onCues(listEmptyList);
            this.f158115o.mo140197a(new C22580us(listEmptyList));
        }
        m140577B();
    }
}
