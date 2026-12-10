package com.applovin.impl;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.applovin.impl.z6 */
/* JADX INFO: loaded from: classes12.dex */
public interface InterfaceC5343z6 {

    /* JADX INFO: renamed from: com.applovin.impl.z6$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f60842a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4174ae.a f60843b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f60844c;

        /* JADX INFO: renamed from: com.applovin.impl.z6$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes.dex */
        private static final class C28248a {

            /* JADX INFO: renamed from: a */
            public Handler f60845a;

            /* JADX INFO: renamed from: b */
            public InterfaceC5343z6 f60846b;

            public C28248a(Handler handler, InterfaceC5343z6 interfaceC5343z6) {
                this.f60845a = handler;
                this.f60846b = interfaceC5343z6;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i3, InterfaceC4174ae.a aVar) {
            this.f60844c = copyOnWriteArrayList;
            this.f60842a = i3;
            this.f60843b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m54382a(InterfaceC5343z6 interfaceC5343z6) {
            interfaceC5343z6.mo46394d(this.f60842a, this.f60843b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m54383a(InterfaceC5343z6 interfaceC5343z6, int i3) {
            interfaceC5343z6.mo46395e(this.f60842a, this.f60843b);
            interfaceC5343z6.mo46385a(this.f60842a, this.f60843b, i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m54384a(InterfaceC5343z6 interfaceC5343z6, Exception exc) {
            interfaceC5343z6.mo46389a(this.f60842a, this.f60843b, exc);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m54386b(InterfaceC5343z6 interfaceC5343z6) {
            interfaceC5343z6.mo46384a(this.f60842a, this.f60843b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m54388c(InterfaceC5343z6 interfaceC5343z6) {
            interfaceC5343z6.mo46392c(this.f60842a, this.f60843b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void m54390d(InterfaceC5343z6 interfaceC5343z6) {
            interfaceC5343z6.mo46390b(this.f60842a, this.f60843b);
        }

        /* JADX INFO: renamed from: a */
        public a m54393a(int i3, InterfaceC4174ae.a aVar) {
            return new a(this.f60844c, i3, aVar);
        }

        /* JADX INFO: renamed from: a */
        public void m54394a() {
            for (C28248a c28248a : this.f60844c) {
                final InterfaceC5343z6 interfaceC5343z6 = c28248a.f60846b;
                AbstractC5288xp.m53946a(c28248a.f60845a, new Runnable() { // from class: com.applovin.impl.ba0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53322b.m54382a(interfaceC5343z6);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m54395a(final int i3) {
            for (C28248a c28248a : this.f60844c) {
                final InterfaceC5343z6 interfaceC5343z6 = c28248a.f60846b;
                AbstractC5288xp.m53946a(c28248a.f60845a, new Runnable() { // from class: com.applovin.impl.da0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53939b.m54383a(interfaceC5343z6, i3);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m54396a(Handler handler, InterfaceC5343z6 interfaceC5343z6) {
            AbstractC4198b1.m46363a(handler);
            AbstractC4198b1.m46363a(interfaceC5343z6);
            this.f60844c.add(new C28248a(handler, interfaceC5343z6));
        }

        /* JADX INFO: renamed from: a */
        public void m54397a(final Exception exc) {
            for (C28248a c28248a : this.f60844c) {
                final InterfaceC5343z6 interfaceC5343z6 = c28248a.f60846b;
                AbstractC5288xp.m53946a(c28248a.f60845a, new Runnable() { // from class: com.applovin.impl.aa0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f52880b.m54384a(interfaceC5343z6, exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m54398b() {
            for (C28248a c28248a : this.f60844c) {
                final InterfaceC5343z6 interfaceC5343z6 = c28248a.f60846b;
                AbstractC5288xp.m53946a(c28248a.f60845a, new Runnable() { // from class: com.applovin.impl.ea0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54213b.m54386b(interfaceC5343z6);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: c */
        public void m54399c() {
            for (C28248a c28248a : this.f60844c) {
                final InterfaceC5343z6 interfaceC5343z6 = c28248a.f60846b;
                AbstractC5288xp.m53946a(c28248a.f60845a, new Runnable() { // from class: com.applovin.impl.fa0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54417b.m54388c(interfaceC5343z6);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: d */
        public void m54400d() {
            for (C28248a c28248a : this.f60844c) {
                final InterfaceC5343z6 interfaceC5343z6 = c28248a.f60846b;
                AbstractC5288xp.m53946a(c28248a.f60845a, new Runnable() { // from class: com.applovin.impl.ca0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53571b.m54390d(interfaceC5343z6);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: e */
        public void m54401e(InterfaceC5343z6 interfaceC5343z6) {
            for (C28248a c28248a : this.f60844c) {
                if (c28248a.f60846b == interfaceC5343z6) {
                    this.f60844c.remove(c28248a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo46384a(int i3, InterfaceC4174ae.a aVar);

    /* JADX INFO: renamed from: a */
    void mo46385a(int i3, InterfaceC4174ae.a aVar, int i4);

    /* JADX INFO: renamed from: a */
    void mo46389a(int i3, InterfaceC4174ae.a aVar, Exception exc);

    /* JADX INFO: renamed from: b */
    void mo46390b(int i3, InterfaceC4174ae.a aVar);

    /* JADX INFO: renamed from: c */
    void mo46392c(int i3, InterfaceC4174ae.a aVar);

    /* JADX INFO: renamed from: d */
    void mo46394d(int i3, InterfaceC4174ae.a aVar);

    /* JADX INFO: renamed from: e */
    void mo46395e(int i3, InterfaceC4174ae.a aVar);
}
