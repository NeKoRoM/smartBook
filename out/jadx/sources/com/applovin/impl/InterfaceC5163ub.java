package com.applovin.impl;

import java.lang.ref.WeakReference;
import java.util.Stack;

/* JADX INFO: renamed from: com.applovin.impl.ub */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5163ub {

    /* JADX INFO: renamed from: com.applovin.impl.ub$a */
    /* JADX INFO: loaded from: classes14.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        Object mo45991a();
    }

    /* JADX INFO: renamed from: com.applovin.impl.ub$b */
    /* JADX INFO: loaded from: classes11.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo46041a(Object obj);
    }

    /* JADX INFO: renamed from: com.applovin.impl.ub$c */
    /* JADX INFO: loaded from: classes.dex */
    public static class c implements InterfaceC5163ub {

        /* JADX INFO: renamed from: a */
        private final int f59491a;

        /* JADX INFO: renamed from: b */
        private final Stack f59492b;

        public c() {
            this(3);
        }

        public c(int i3) {
            this.f59492b = new Stack();
            this.f59491a = i3;
        }

        @Override // com.applovin.impl.InterfaceC5163ub
        /* JADX INFO: renamed from: a */
        public synchronized Object mo52903a(a aVar) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            return this.f59492b.isEmpty() ? aVar.mo45991a() : this.f59492b.pop();
        }

        @Override // com.applovin.impl.InterfaceC5163ub
        /* JADX INFO: renamed from: a */
        public synchronized void mo52904a(Object obj, b bVar) {
            if (this.f59492b.size() < this.f59491a) {
                this.f59492b.push(obj);
            } else {
                try {
                    bVar.mo46041a(obj);
                } catch (RuntimeException e3) {
                    AbstractC4822p6.m50637a((Throwable) e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.ub$d */
    public static class d implements InterfaceC5163ub {

        /* JADX INFO: renamed from: a */
        private final c f59493a = new c();

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ WeakReference m52906b(a aVar) {
            return new WeakReference(aVar.mo45991a());
        }

        @Override // com.applovin.impl.InterfaceC5163ub
        /* JADX INFO: renamed from: a */
        public Object mo52903a(final a aVar) {
            Object obj;
            do {
                obj = ((WeakReference) this.f59493a.mo52903a(new a() { // from class: com.applovin.impl.j70
                    @Override // com.applovin.impl.InterfaceC5163ub.a
                    /* JADX INFO: renamed from: a */
                    public final Object mo45991a() {
                        return InterfaceC5163ub.d.m52906b(aVar);
                    }
                })).get();
            } while (obj == null);
            return obj;
        }

        @Override // com.applovin.impl.InterfaceC5163ub
        /* JADX INFO: renamed from: a */
        public void mo52904a(final Object obj, final b bVar) {
            AbstractC4822p6.m50639a(obj);
            this.f59493a.mo52904a(new WeakReference(obj), new b() { // from class: com.applovin.impl.i70
                @Override // com.applovin.impl.InterfaceC5163ub.b
                /* JADX INFO: renamed from: a */
                public final void mo46041a(Object obj2) {
                    bVar.mo46041a(obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo52903a(a aVar);

    /* JADX INFO: renamed from: a */
    void mo52904a(Object obj, b bVar);
}
