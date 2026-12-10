package androidx.p504lifecycle;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.SafeIterableMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: k */
    static final Object f38227k = new Object();

    /* JADX INFO: renamed from: a */
    final Object f38228a = new Object();

    /* JADX INFO: renamed from: b */
    private SafeIterableMap f38229b = new SafeIterableMap();

    /* JADX INFO: renamed from: c */
    int f38230c = 0;

    /* JADX INFO: renamed from: d */
    private boolean f38231d;

    /* JADX INFO: renamed from: e */
    private volatile Object f38232e;

    /* JADX INFO: renamed from: f */
    volatile Object f38233f;

    /* JADX INFO: renamed from: g */
    private int f38234g;

    /* JADX INFO: renamed from: h */
    private boolean f38235h;

    /* JADX INFO: renamed from: i */
    private boolean f38236i;

    /* JADX INFO: renamed from: j */
    private final Runnable f38237j;

    /* JADX INFO: loaded from: classes5.dex */
    private class AlwaysActiveObserver extends LiveData<T>.ObserverWrapper {
        AlwaysActiveObserver(Observer observer) {
            super(observer);
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: e */
        boolean mo31385e() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class LifecycleBoundObserver extends LiveData<T>.ObserverWrapper implements LifecycleEventObserver {

        /* JADX INFO: renamed from: g */
        final LifecycleOwner f38240g;

        LifecycleBoundObserver(LifecycleOwner lifecycleOwner, Observer observer) {
            super(observer);
            this.f38240g = lifecycleOwner;
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: c */
        void mo31386c() {
            this.f38240g.getLifecycle().mo31330d(this);
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: d */
        boolean mo31387d(LifecycleOwner lifecycleOwner) {
            return this.f38240g == lifecycleOwner;
        }

        @Override // androidx.lifecycle.LiveData.ObserverWrapper
        /* JADX INFO: renamed from: e */
        boolean mo31385e() {
            return this.f38240g.getLifecycle().mo31328b().m31339b(Lifecycle.State.STARTED);
        }

        @Override // androidx.p504lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Lifecycle.State stateMo31328b = this.f38240g.getLifecycle().mo31328b();
            if (stateMo31328b == Lifecycle.State.DESTROYED) {
                LiveData.this.mo31383n(this.f38242b);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateMo31328b) {
                m31388a(mo31385e());
                state = stateMo31328b;
                stateMo31328b = this.f38240g.getLifecycle().mo31328b();
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private abstract class ObserverWrapper {

        /* JADX INFO: renamed from: b */
        final Observer f38242b;

        /* JADX INFO: renamed from: c */
        boolean f38243c;

        /* JADX INFO: renamed from: d */
        int f38244d = -1;

        ObserverWrapper(Observer observer) {
            this.f38242b = observer;
        }

        /* JADX INFO: renamed from: a */
        void m31388a(boolean z2) {
            if (z2 == this.f38243c) {
                return;
            }
            this.f38243c = z2;
            LiveData.this.m31375c(z2 ? 1 : -1);
            if (this.f38243c) {
                LiveData.this.m31376e(this);
            }
        }

        /* JADX INFO: renamed from: c */
        void mo31386c() {
        }

        /* JADX INFO: renamed from: d */
        boolean mo31387d(LifecycleOwner lifecycleOwner) {
            return false;
        }

        /* JADX INFO: renamed from: e */
        abstract boolean mo31385e();
    }

    public LiveData() {
        Object obj = f38227k;
        this.f38233f = obj;
        this.f38237j = new Runnable() { // from class: androidx.lifecycle.LiveData.1
            @Override // java.lang.Runnable
            public void run() {
                Object obj2;
                synchronized (LiveData.this.f38228a) {
                    obj2 = LiveData.this.f38233f;
                    LiveData.this.f38233f = LiveData.f38227k;
                }
                LiveData.this.mo31384o(obj2);
            }
        };
        this.f38232e = obj;
        this.f38234g = -1;
    }

    /* JADX INFO: renamed from: b */
    static void m31373b(String str) {
        if (ArchTaskExecutor.m1953h().mo1957c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* JADX INFO: renamed from: d */
    private void m31374d(ObserverWrapper observerWrapper) {
        if (observerWrapper.f38243c) {
            if (!observerWrapper.mo31385e()) {
                observerWrapper.m31388a(false);
                return;
            }
            int i3 = observerWrapper.f38244d;
            int i4 = this.f38234g;
            if (i3 >= i4) {
                return;
            }
            observerWrapper.f38244d = i4;
            observerWrapper.f38242b.mo30816a(this.f38232e);
        }
    }

    /* JADX INFO: renamed from: c */
    void m31375c(int i3) {
        int i4 = this.f38230c;
        this.f38230c = i3 + i4;
        if (this.f38231d) {
            return;
        }
        this.f38231d = true;
        while (true) {
            try {
                int i5 = this.f38230c;
                if (i4 == i5) {
                    this.f38231d = false;
                    return;
                }
                boolean z2 = i4 == 0 && i5 > 0;
                boolean z3 = i4 > 0 && i5 == 0;
                if (z2) {
                    mo31300k();
                } else if (z3) {
                    mo31302l();
                }
                i4 = i5;
            } catch (Throwable th) {
                this.f38231d = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m31376e(ObserverWrapper observerWrapper) {
        if (this.f38235h) {
            this.f38236i = true;
            return;
        }
        this.f38235h = true;
        do {
            this.f38236i = false;
            if (observerWrapper != null) {
                m31374d(observerWrapper);
                observerWrapper = null;
            } else {
                SafeIterableMap.IteratorWithAdditions iteratorWithAdditionsM1967e = this.f38229b.m1967e();
                while (iteratorWithAdditionsM1967e.hasNext()) {
                    m31374d((ObserverWrapper) iteratorWithAdditionsM1967e.next().getValue());
                    if (this.f38236i) {
                        break;
                    }
                }
            }
        } while (this.f38236i);
        this.f38235h = false;
    }

    /* JADX INFO: renamed from: f */
    public Object m31377f() {
        Object obj = this.f38232e;
        if (obj != f38227k) {
            return obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    int m31378g() {
        return this.f38234g;
    }

    /* JADX INFO: renamed from: h */
    public boolean m31379h() {
        return this.f38230c > 0;
    }

    /* JADX INFO: renamed from: i */
    public void m31380i(LifecycleOwner lifecycleOwner, Observer observer) {
        m31373b("observe");
        if (lifecycleOwner.getLifecycle().mo31328b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lifecycleOwner, observer);
        ObserverWrapper observerWrapper = (ObserverWrapper) this.f38229b.mo1963h(observer, lifecycleBoundObserver);
        if (observerWrapper != null && !observerWrapper.mo31387d(lifecycleOwner)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (observerWrapper != null) {
            return;
        }
        lifecycleOwner.getLifecycle().mo31327a(lifecycleBoundObserver);
    }

    /* JADX INFO: renamed from: j */
    public void m31381j(Observer observer) {
        m31373b("observeForever");
        AlwaysActiveObserver alwaysActiveObserver = new AlwaysActiveObserver(observer);
        ObserverWrapper observerWrapper = (ObserverWrapper) this.f38229b.mo1963h(observer, alwaysActiveObserver);
        if (observerWrapper instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (observerWrapper != null) {
            return;
        }
        alwaysActiveObserver.m31388a(true);
    }

    /* JADX INFO: renamed from: k */
    protected void mo31300k() {
    }

    /* JADX INFO: renamed from: l */
    protected void mo31302l() {
    }

    /* JADX INFO: renamed from: m */
    protected void mo31382m(Object obj) {
        boolean z2;
        synchronized (this.f38228a) {
            z2 = this.f38233f == f38227k;
            this.f38233f = obj;
        }
        if (z2) {
            ArchTaskExecutor.m1953h().mo1958d(this.f38237j);
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo31383n(Observer observer) {
        m31373b("removeObserver");
        ObserverWrapper observerWrapper = (ObserverWrapper) this.f38229b.mo1964j(observer);
        if (observerWrapper == null) {
            return;
        }
        observerWrapper.mo31386c();
        observerWrapper.m31388a(false);
    }

    /* JADX INFO: renamed from: o */
    protected void mo31384o(Object obj) {
        m31373b("setValue");
        this.f38234g++;
        this.f38232e = obj;
        m31376e(null);
    }
}
