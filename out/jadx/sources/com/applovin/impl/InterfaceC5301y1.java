package com.applovin.impl;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.applovin.impl.y1 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC5301y1 {

    /* JADX INFO: renamed from: com.applovin.impl.y1$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {

        /* JADX INFO: renamed from: com.applovin.impl.y1$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes6.dex */
        public static final class C28244a {

            /* JADX INFO: renamed from: a */
            private final CopyOnWriteArrayList f60570a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: com.applovin.impl.y1$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: loaded from: classes3.dex */
            static final class C28245a {

                /* JADX INFO: renamed from: a */
                private final Handler f60571a;

                /* JADX INFO: renamed from: b */
                private final a f60572b;

                /* JADX INFO: renamed from: c */
                private boolean f60573c;

                public C28245a(Handler handler, a aVar) {
                    this.f60571a = handler;
                    this.f60572b = aVar;
                }

                /* JADX INFO: renamed from: a */
                public void m54060a() {
                    this.f60573c = true;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public static /* synthetic */ void m54052a(C28245a c28245a, int i3, long j3, long j4) {
                c28245a.f60572b.mo51057a(i3, j3, j4);
            }

            /* JADX INFO: renamed from: a */
            public void m54054a(final int i3, final long j3, final long j4) {
                for (final C28245a c28245a : this.f60570a) {
                    if (!c28245a.f60573c) {
                        c28245a.f60571a.post(new Runnable() { // from class: com.applovin.impl.r90
                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC5301y1.a.C28244a.m54052a(c28245a, i3, j3, j4);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            public void m54055a(Handler handler, a aVar) {
                AbstractC4198b1.m46363a(handler);
                AbstractC4198b1.m46363a(aVar);
                m54056a(aVar);
                this.f60570a.add(new C28245a(handler, aVar));
            }

            /* JADX INFO: renamed from: a */
            public void m54056a(a aVar) {
                for (C28245a c28245a : this.f60570a) {
                    if (c28245a.f60572b == aVar) {
                        c28245a.m54060a();
                        this.f60570a.remove(c28245a);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void mo51057a(int i3, long j3, long j4);
    }

    /* JADX INFO: renamed from: a */
    InterfaceC5287xo mo51421a();

    /* JADX INFO: renamed from: a */
    void mo51422a(Handler handler, a aVar);

    /* JADX INFO: renamed from: a */
    void mo51425a(a aVar);
}
