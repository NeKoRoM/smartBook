package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.ff */
/* JADX INFO: loaded from: classes10.dex */
public final class C4361ff extends AbstractC4311e2 implements Handler.Callback {

    /* JADX INFO: renamed from: n */
    private final InterfaceC4248cf f54439n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4324ef f54440o;

    /* JADX INFO: renamed from: p */
    private final Handler f54441p;

    /* JADX INFO: renamed from: q */
    private final C4287df f54442q;

    /* JADX INFO: renamed from: r */
    private InterfaceC4212bf f54443r;

    /* JADX INFO: renamed from: s */
    private boolean f54444s;

    /* JADX INFO: renamed from: t */
    private boolean f54445t;

    /* JADX INFO: renamed from: u */
    private long f54446u;

    /* JADX INFO: renamed from: v */
    private long f54447v;

    /* JADX INFO: renamed from: w */
    private C4175af f54448w;

    public C4361ff(InterfaceC4324ef interfaceC4324ef, Looper looper) {
        this(interfaceC4324ef, looper, InterfaceC4248cf.f53616a);
    }

    public C4361ff(InterfaceC4324ef interfaceC4324ef, Looper looper, InterfaceC4248cf interfaceC4248cf) {
        super(5);
        this.f54440o = (InterfaceC4324ef) AbstractC4198b1.m46363a(interfaceC4324ef);
        this.f54441p = looper == null ? null : AbstractC5288xp.m53930a(looper, (Handler.Callback) this);
        this.f54439n = (InterfaceC4248cf) AbstractC4198b1.m46363a(interfaceC4248cf);
        this.f54442q = new C4287df();
        this.f54447v = C16907C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: a */
    private void m48011a(C4175af c4175af) {
        Handler handler = this.f54441p;
        if (handler != null) {
            handler.obtainMessage(0, c4175af).sendToTarget();
        } else {
            m48013b(c4175af);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m48012a(C4175af c4175af, List list) {
        for (int i3 = 0; i3 < c4175af.m46061c(); i3++) {
            C4318e9 c4318e9Mo46066b = c4175af.m46058a(i3).mo46066b();
            if (c4318e9Mo46066b == null || !this.f54439n.mo46844a(c4318e9Mo46066b)) {
                list.add(c4175af.m46058a(i3));
            } else {
                InterfaceC4212bf interfaceC4212bfMo46845b = this.f54439n.mo46845b(c4318e9Mo46066b);
                byte[] bArr = (byte[]) AbstractC4198b1.m46363a(c4175af.m46058a(i3).mo46065a());
                this.f54442q.mo48190b();
                this.f54442q.m50370g(bArr.length);
                ((ByteBuffer) AbstractC5288xp.m53932a(this.f54442q.f57078c)).put(bArr);
                this.f54442q.m50369g();
                C4175af c4175afMo46567a = interfaceC4212bfMo46845b.mo46567a(this.f54442q);
                if (c4175afMo46567a != null) {
                    m48012a(c4175afMo46567a, list);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m48013b(C4175af c4175af) {
        this.f54440o.mo46938a(c4175af);
    }

    /* JADX INFO: renamed from: c */
    private boolean m48014c(long j3) {
        boolean z2;
        C4175af c4175af = this.f54448w;
        if (c4175af == null || this.f54447v > j3) {
            z2 = false;
        } else {
            m48011a(c4175af);
            this.f54448w = null;
            this.f54447v = C16907C.TIME_UNSET;
            z2 = true;
        }
        if (this.f54444s && this.f54448w == null) {
            this.f54445t = true;
        }
        return z2;
    }

    /* JADX INFO: renamed from: z */
    private void m48015z() {
        if (this.f54444s || this.f54448w != null) {
            return;
        }
        this.f54442q.mo48190b();
        C4355f9 c4355f9M47447r = m47447r();
        int iM47424a = m47424a(c4355f9M47447r, this.f54442q, 0);
        if (iM47424a != -4) {
            if (iM47424a == -5) {
                this.f54446u = ((C4318e9) AbstractC4198b1.m46363a(c4355f9M47447r.f54389b)).f54150q;
                return;
            }
            return;
        }
        if (this.f54442q.m49371e()) {
            this.f54444s = true;
            return;
        }
        C4287df c4287df = this.f54442q;
        c4287df.f53957j = this.f54446u;
        c4287df.m50369g();
        C4175af c4175afMo46567a = ((InterfaceC4212bf) AbstractC5288xp.m53932a(this.f54443r)).mo46567a(this.f54442q);
        if (c4175afMo46567a != null) {
            ArrayList arrayList = new ArrayList(c4175afMo46567a.m46061c());
            m48012a(c4175afMo46567a, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.f54448w = new C4175af(arrayList);
            this.f54447v = this.f54442q.f57080f;
        }
    }

    @Override // com.applovin.impl.InterfaceC4914ri
    /* JADX INFO: renamed from: a */
    public int mo46703a(C4318e9 c4318e9) {
        if (this.f54439n.mo46844a(c4318e9)) {
            return d50.m47099a(c4318e9.f54133F == 0 ? 4 : 2);
        }
        return d50.m47099a(0);
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: a */
    public void mo46704a(long j3, long j4) {
        boolean zM48014c = true;
        while (zM48014c) {
            m48015z();
            zM48014c = m48014c(j3);
        }
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46705a(long j3, boolean z2) {
        this.f54448w = null;
        this.f54447v = C16907C.TIME_UNSET;
        this.f54444s = false;
        this.f54445t = false;
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: a */
    protected void mo46706a(C4318e9[] c4318e9Arr, long j3, long j4) {
        this.f54443r = this.f54439n.mo46845b(c4318e9Arr[0]);
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: c */
    public boolean mo46708c() {
        return this.f54445t;
    }

    @Override // com.applovin.impl.InterfaceC4877qi
    /* JADX INFO: renamed from: d */
    public boolean mo46709d() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4877qi, com.applovin.impl.InterfaceC4914ri
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m48013b((C4175af) message.obj);
        return true;
    }

    @Override // com.applovin.impl.AbstractC4311e2
    /* JADX INFO: renamed from: v */
    protected void mo46710v() {
        this.f54448w = null;
        this.f54447v = C16907C.TIME_UNSET;
        this.f54443r = null;
    }
}
