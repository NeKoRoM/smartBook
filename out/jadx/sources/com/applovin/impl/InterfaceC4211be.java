package com.applovin.impl;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.applovin.impl.be */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC4211be {

    /* JADX INFO: renamed from: com.applovin.impl.be$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f53335a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4174ae.a f53336b;

        /* JADX INFO: renamed from: c */
        private final CopyOnWriteArrayList f53337c;

        /* JADX INFO: renamed from: d */
        private final long f53338d;

        /* JADX INFO: renamed from: com.applovin.impl.be$a$a, reason: collision with other inner class name */
        private static final class C28231a {

            /* JADX INFO: renamed from: a */
            public Handler f53339a;

            /* JADX INFO: renamed from: b */
            public InterfaceC4211be f53340b;

            public C28231a(Handler handler, InterfaceC4211be interfaceC4211be) {
                this.f53339a = handler;
                this.f53340b = interfaceC4211be;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null, 0L);
        }

        private a(CopyOnWriteArrayList copyOnWriteArrayList, int i3, InterfaceC4174ae.a aVar, long j3) {
            this.f53337c = copyOnWriteArrayList;
            this.f53335a = i3;
            this.f53336b = aVar;
            this.f53338d = j3;
        }

        /* JADX INFO: renamed from: a */
        private long m46543a(long j3) {
            long jM52560b = AbstractC5117t2.m52560b(j3);
            return jM52560b == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : this.f53338d + jM52560b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m46545a(InterfaceC4211be interfaceC4211be, C4616mc c4616mc, C5128td c5128td) {
            interfaceC4211be.mo46386a(this.f53335a, this.f53336b, c4616mc, c5128td);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m46546a(InterfaceC4211be interfaceC4211be, C4616mc c4616mc, C5128td c5128td, IOException iOException, boolean z2) {
            interfaceC4211be.mo46387a(this.f53335a, this.f53336b, c4616mc, c5128td, iOException, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void m46547a(InterfaceC4211be interfaceC4211be, C5128td c5128td) {
            interfaceC4211be.mo46388a(this.f53335a, this.f53336b, c5128td);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void m46549b(InterfaceC4211be interfaceC4211be, C4616mc c4616mc, C5128td c5128td) {
            interfaceC4211be.mo46393c(this.f53335a, this.f53336b, c4616mc, c5128td);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m46551c(InterfaceC4211be interfaceC4211be, C4616mc c4616mc, C5128td c5128td) {
            interfaceC4211be.mo46391b(this.f53335a, this.f53336b, c4616mc, c5128td);
        }

        /* JADX INFO: renamed from: a */
        public a m46554a(int i3, InterfaceC4174ae.a aVar, long j3) {
            return new a(this.f53337c, i3, aVar, j3);
        }

        /* JADX INFO: renamed from: a */
        public void m46555a(int i3, C4318e9 c4318e9, int i4, Object obj, long j3) {
            m46562a(new C5128td(1, i3, c4318e9, i4, obj, m46543a(j3), C16907C.TIME_UNSET));
        }

        /* JADX INFO: renamed from: a */
        public void m46556a(Handler handler, InterfaceC4211be interfaceC4211be) {
            AbstractC4198b1.m46363a(handler);
            AbstractC4198b1.m46363a(interfaceC4211be);
            this.f53337c.add(new C28231a(handler, interfaceC4211be));
        }

        /* JADX INFO: renamed from: a */
        public void m46557a(InterfaceC4211be interfaceC4211be) {
            for (C28231a c28231a : this.f53337c) {
                if (c28231a.f53340b == interfaceC4211be) {
                    this.f53337c.remove(c28231a);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m46558a(C4616mc c4616mc, int i3, int i4, C4318e9 c4318e9, int i5, Object obj, long j3, long j4) {
            m46560a(c4616mc, new C5128td(i3, i4, c4318e9, i5, obj, m46543a(j3), m46543a(j4)));
        }

        /* JADX INFO: renamed from: a */
        public void m46559a(C4616mc c4616mc, int i3, int i4, C4318e9 c4318e9, int i5, Object obj, long j3, long j4, IOException iOException, boolean z2) {
            m46561a(c4616mc, new C5128td(i3, i4, c4318e9, i5, obj, m46543a(j3), m46543a(j4)), iOException, z2);
        }

        /* JADX INFO: renamed from: a */
        public void m46560a(final C4616mc c4616mc, final C5128td c5128td) {
            for (C28231a c28231a : this.f53337c) {
                final InterfaceC4211be interfaceC4211be = c28231a.f53340b;
                AbstractC5288xp.m53946a(c28231a.f53339a, new Runnable() { // from class: com.applovin.impl.bu
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53488b.m46545a(interfaceC4211be, c4616mc, c5128td);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m46561a(final C4616mc c4616mc, final C5128td c5128td, final IOException iOException, final boolean z2) {
            for (C28231a c28231a : this.f53337c) {
                final InterfaceC4211be interfaceC4211be = c28231a.f53340b;
                AbstractC5288xp.m53946a(c28231a.f53339a, new Runnable() { // from class: com.applovin.impl.au
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53196b.m46546a(interfaceC4211be, c4616mc, c5128td, iOException, z2);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: a */
        public void m46562a(final C5128td c5128td) {
            for (C28231a c28231a : this.f53337c) {
                final InterfaceC4211be interfaceC4211be = c28231a.f53340b;
                AbstractC5288xp.m53946a(c28231a.f53339a, new Runnable() { // from class: com.applovin.impl.yt
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60728b.m46547a(interfaceC4211be, c5128td);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: b */
        public void m46563b(C4616mc c4616mc, int i3, int i4, C4318e9 c4318e9, int i5, Object obj, long j3, long j4) {
            m46564b(c4616mc, new C5128td(i3, i4, c4318e9, i5, obj, m46543a(j3), m46543a(j4)));
        }

        /* JADX INFO: renamed from: b */
        public void m46564b(final C4616mc c4616mc, final C5128td c5128td) {
            for (C28231a c28231a : this.f53337c) {
                final InterfaceC4211be interfaceC4211be = c28231a.f53340b;
                AbstractC5288xp.m53946a(c28231a.f53339a, new Runnable() { // from class: com.applovin.impl.zt
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f60958b.m46549b(interfaceC4211be, c4616mc, c5128td);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: c */
        public void m46565c(C4616mc c4616mc, int i3, int i4, C4318e9 c4318e9, int i5, Object obj, long j3, long j4) {
            m46566c(c4616mc, new C5128td(i3, i4, c4318e9, i5, obj, m46543a(j3), m46543a(j4)));
        }

        /* JADX INFO: renamed from: c */
        public void m46566c(final C4616mc c4616mc, final C5128td c5128td) {
            for (C28231a c28231a : this.f53337c) {
                final InterfaceC4211be interfaceC4211be = c28231a.f53340b;
                AbstractC5288xp.m53946a(c28231a.f53339a, new Runnable() { // from class: com.applovin.impl.cu
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f53755b.m46551c(interfaceC4211be, c4616mc, c5128td);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo46386a(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td);

    /* JADX INFO: renamed from: a */
    void mo46387a(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td, IOException iOException, boolean z2);

    /* JADX INFO: renamed from: a */
    void mo46388a(int i3, InterfaceC4174ae.a aVar, C5128td c5128td);

    /* JADX INFO: renamed from: b */
    void mo46391b(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td);

    /* JADX INFO: renamed from: c */
    void mo46393c(int i3, InterfaceC4174ae.a aVar, C4616mc c4616mc, C5128td c5128td);
}
