package com.applovin.impl;

import java.util.ArrayDeque;

/* JADX INFO: renamed from: com.applovin.impl.bk */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC4217bk implements InterfaceC4572l5 {

    /* JADX INFO: renamed from: a */
    private final Thread f53406a;

    /* JADX INFO: renamed from: b */
    private final Object f53407b = new Object();

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f53408c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    private final ArrayDeque f53409d = new ArrayDeque();

    /* JADX INFO: renamed from: e */
    private final C4784o5[] f53410e;

    /* JADX INFO: renamed from: f */
    private final AbstractC5316yg[] f53411f;

    /* JADX INFO: renamed from: g */
    private int f53412g;

    /* JADX INFO: renamed from: h */
    private int f53413h;

    /* JADX INFO: renamed from: i */
    private C4784o5 f53414i;

    /* JADX INFO: renamed from: j */
    private AbstractC4747n5 f53415j;

    /* JADX INFO: renamed from: k */
    private boolean f53416k;

    /* JADX INFO: renamed from: l */
    private boolean f53417l;

    /* JADX INFO: renamed from: m */
    private int f53418m;

    /* JADX INFO: renamed from: com.applovin.impl.bk$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a extends Thread {
        a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            AbstractC4217bk.this.m46647m();
        }
    }

    protected AbstractC4217bk(C4784o5[] c4784o5Arr, AbstractC5316yg[] abstractC5316ygArr) {
        this.f53410e = c4784o5Arr;
        this.f53412g = c4784o5Arr.length;
        for (int i3 = 0; i3 < this.f53412g; i3++) {
            this.f53410e[i3] = mo46653f();
        }
        this.f53411f = abstractC5316ygArr;
        this.f53413h = abstractC5316ygArr.length;
        for (int i4 = 0; i4 < this.f53413h; i4++) {
            this.f53411f[i4] = mo46654g();
        }
        a aVar = new a("ExoPlayer:SimpleDecoder");
        this.f53406a = aVar;
        aVar.start();
    }

    /* JADX INFO: renamed from: b */
    private void m46641b(C4784o5 c4784o5) {
        c4784o5.mo48190b();
        C4784o5[] c4784o5Arr = this.f53410e;
        int i3 = this.f53412g;
        this.f53412g = i3 + 1;
        c4784o5Arr[i3] = c4784o5;
    }

    /* JADX INFO: renamed from: b */
    private void m46642b(AbstractC5316yg abstractC5316yg) {
        abstractC5316yg.mo48190b();
        AbstractC5316yg[] abstractC5316ygArr = this.f53411f;
        int i3 = this.f53413h;
        this.f53413h = i3 + 1;
        abstractC5316ygArr[i3] = abstractC5316yg;
    }

    /* JADX INFO: renamed from: e */
    private boolean m46643e() {
        return !this.f53408c.isEmpty() && this.f53413h > 0;
    }

    /* JADX INFO: renamed from: h */
    private boolean m46644h() {
        AbstractC4747n5 abstractC4747n5Mo46649a;
        synchronized (this.f53407b) {
            while (!this.f53417l && !m46643e()) {
                try {
                    this.f53407b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f53417l) {
                return false;
            }
            C4784o5 c4784o5 = (C4784o5) this.f53408c.removeFirst();
            AbstractC5316yg[] abstractC5316ygArr = this.f53411f;
            int i3 = this.f53413h - 1;
            this.f53413h = i3;
            AbstractC5316yg abstractC5316yg = abstractC5316ygArr[i3];
            boolean z2 = this.f53416k;
            this.f53416k = false;
            if (c4784o5.m49371e()) {
                abstractC5316yg.m49365b(4);
            } else {
                if (c4784o5.m49368d()) {
                    abstractC5316yg.m49365b(Integer.MIN_VALUE);
                }
                try {
                    abstractC4747n5Mo46649a = mo46648a(c4784o5, abstractC5316yg, z2);
                } catch (OutOfMemoryError e3) {
                    abstractC4747n5Mo46649a = mo46649a((Throwable) e3);
                } catch (RuntimeException e4) {
                    abstractC4747n5Mo46649a = mo46649a((Throwable) e4);
                }
                if (abstractC4747n5Mo46649a != null) {
                    synchronized (this.f53407b) {
                        this.f53415j = abstractC4747n5Mo46649a;
                    }
                    return false;
                }
            }
            synchronized (this.f53407b) {
                try {
                    if (this.f53416k) {
                        abstractC5316yg.mo45757g();
                    } else if (abstractC5316yg.m49368d()) {
                        this.f53418m++;
                        abstractC5316yg.mo45757g();
                    } else {
                        abstractC5316yg.f60678c = this.f53418m;
                        this.f53418m = 0;
                        this.f53409d.addLast(abstractC5316yg);
                    }
                    m46641b(c4784o5);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m46645k() {
        if (m46643e()) {
            this.f53407b.notify();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m46646l() throws AbstractC4747n5 {
        AbstractC4747n5 abstractC4747n5 = this.f53415j;
        if (abstractC4747n5 != null) {
            throw abstractC4747n5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m46647m() {
        do {
            try {
            } catch (InterruptedException e3) {
                throw new IllegalStateException(e3);
            }
        } while (m46644h());
    }

    /* JADX INFO: renamed from: a */
    protected abstract AbstractC4747n5 mo46648a(C4784o5 c4784o5, AbstractC5316yg abstractC5316yg, boolean z2);

    /* JADX INFO: renamed from: a */
    protected abstract AbstractC4747n5 mo46649a(Throwable th);

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: a */
    public void mo45740a() {
        synchronized (this.f53407b) {
            this.f53417l = true;
            this.f53407b.notify();
        }
        try {
            this.f53406a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: a */
    protected final void m46650a(int i3) {
        AbstractC4198b1.m46369b(this.f53412g == this.f53410e.length);
        for (C4784o5 c4784o5 : this.f53410e) {
            c4784o5.m50370g(i3);
        }
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo45744a(C4784o5 c4784o5) {
        synchronized (this.f53407b) {
            m46646l();
            AbstractC4198b1.m46366a(c4784o5 == this.f53414i);
            this.f53408c.addLast(c4784o5);
            m46645k();
            this.f53414i = null;
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m46652a(AbstractC5316yg abstractC5316yg) {
        synchronized (this.f53407b) {
            m46642b(abstractC5316yg);
            m46645k();
        }
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: b */
    public final void mo45745b() {
        synchronized (this.f53407b) {
            try {
                this.f53416k = true;
                this.f53418m = 0;
                C4784o5 c4784o5 = this.f53414i;
                if (c4784o5 != null) {
                    m46641b(c4784o5);
                    this.f53414i = null;
                }
                while (!this.f53408c.isEmpty()) {
                    m46641b((C4784o5) this.f53408c.removeFirst());
                }
                while (!this.f53409d.isEmpty()) {
                    ((AbstractC5316yg) this.f53409d.removeFirst()).mo45757g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    protected abstract C4784o5 mo46653f();

    /* JADX INFO: renamed from: g */
    protected abstract AbstractC5316yg mo46654g();

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final C4784o5 mo45748d() {
        C4784o5 c4784o5;
        synchronized (this.f53407b) {
            m46646l();
            AbstractC4198b1.m46369b(this.f53414i == null);
            int i3 = this.f53412g;
            if (i3 == 0) {
                c4784o5 = null;
            } else {
                C4784o5[] c4784o5Arr = this.f53410e;
                int i4 = i3 - 1;
                this.f53412g = i4;
                c4784o5 = c4784o5Arr[i4];
            }
            this.f53414i = c4784o5;
        }
        return c4784o5;
    }

    @Override // com.applovin.impl.InterfaceC4572l5
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final AbstractC5316yg mo45747c() {
        synchronized (this.f53407b) {
            try {
                m46646l();
                if (this.f53409d.isEmpty()) {
                    return null;
                }
                return (AbstractC5316yg) this.f53409d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
