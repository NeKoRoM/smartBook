package com.applovin.impl;

import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.applovin.impl.rh */
/* JADX INFO: loaded from: classes.dex */
public final class C4913rh {

    /* JADX INFO: renamed from: a */
    private final b f57804a;

    /* JADX INFO: renamed from: b */
    private final a f57805b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC4570l3 f57806c;

    /* JADX INFO: renamed from: d */
    private final AbstractC4370fo f57807d;

    /* JADX INFO: renamed from: e */
    private int f57808e;

    /* JADX INFO: renamed from: f */
    private Object f57809f;

    /* JADX INFO: renamed from: g */
    private Looper f57810g;

    /* JADX INFO: renamed from: h */
    private int f57811h;

    /* JADX INFO: renamed from: i */
    private long f57812i = C16907C.TIME_UNSET;

    /* JADX INFO: renamed from: j */
    private boolean f57813j = true;

    /* JADX INFO: renamed from: k */
    private boolean f57814k;

    /* JADX INFO: renamed from: l */
    private boolean f57815l;

    /* JADX INFO: renamed from: m */
    private boolean f57816m;

    /* JADX INFO: renamed from: n */
    private boolean f57817n;

    /* JADX INFO: renamed from: com.applovin.impl.rh$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo47223a(C4913rh c4913rh);
    }

    /* JADX INFO: renamed from: com.applovin.impl.rh$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo46964a(int i3, Object obj);
    }

    public C4913rh(a aVar, b bVar, AbstractC4370fo abstractC4370fo, int i3, InterfaceC4570l3 interfaceC4570l3, Looper looper) {
        this.f57805b = aVar;
        this.f57804a = bVar;
        this.f57807d = abstractC4370fo;
        this.f57810g = looper;
        this.f57806c = interfaceC4570l3;
        this.f57811h = i3;
    }

    /* JADX INFO: renamed from: a */
    public C4913rh m51263a(int i3) {
        AbstractC4198b1.m46369b(!this.f57814k);
        this.f57808e = i3;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C4913rh m51264a(Object obj) {
        AbstractC4198b1.m46369b(!this.f57814k);
        this.f57809f = obj;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m51265a(boolean z2) {
        this.f57815l = z2 | this.f57815l;
        this.f57816m = true;
        notifyAll();
    }

    /* JADX INFO: renamed from: a */
    public boolean m51266a() {
        return this.f57813j;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m51267a(long j3) {
        boolean z2;
        try {
            AbstractC4198b1.m46369b(this.f57814k);
            AbstractC4198b1.m46369b(this.f57810g.getThread() != Thread.currentThread());
            long jMo49376c = this.f57806c.mo49376c() + j3;
            while (true) {
                z2 = this.f57816m;
                if (z2 || j3 <= 0) {
                    break;
                }
                this.f57806c.mo49375b();
                wait(j3);
                j3 = jMo49376c - this.f57806c.mo49376c();
            }
            if (!z2) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f57815l;
    }

    /* JADX INFO: renamed from: b */
    public Looper m51268b() {
        return this.f57810g;
    }

    /* JADX INFO: renamed from: c */
    public Object m51269c() {
        return this.f57809f;
    }

    /* JADX INFO: renamed from: d */
    public long m51270d() {
        return this.f57812i;
    }

    /* JADX INFO: renamed from: e */
    public b m51271e() {
        return this.f57804a;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC4370fo m51272f() {
        return this.f57807d;
    }

    /* JADX INFO: renamed from: g */
    public int m51273g() {
        return this.f57808e;
    }

    /* JADX INFO: renamed from: h */
    public int m51274h() {
        return this.f57811h;
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m51275i() {
        return this.f57817n;
    }

    /* JADX INFO: renamed from: j */
    public C4913rh m51276j() {
        AbstractC4198b1.m46369b(!this.f57814k);
        if (this.f57812i == C16907C.TIME_UNSET) {
            AbstractC4198b1.m46366a(this.f57813j);
        }
        this.f57814k = true;
        this.f57805b.mo47223a(this);
        return this;
    }
}
