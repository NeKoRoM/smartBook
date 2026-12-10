package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
class OptionalProvider<T> implements Provider<T>, Deferred<T> {

    /* JADX INFO: renamed from: c */
    private static final Deferred.DeferredHandler f88971c = new Deferred.DeferredHandler() { // from class: com.google.firebase.components.l
        @Override // com.google.firebase.inject.Deferred.DeferredHandler
        /* JADX INFO: renamed from: a */
        public final void mo82570a(Provider provider) {
            OptionalProvider.m82552f(provider);
        }
    };

    /* JADX INFO: renamed from: d */
    private static final Provider f88972d = new Provider() { // from class: com.google.firebase.components.m
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return OptionalProvider.m82553g();
        }
    };

    /* JADX INFO: renamed from: a */
    private Deferred.DeferredHandler f88973a;

    /* JADX INFO: renamed from: b */
    private volatile Provider f88974b;

    private OptionalProvider(Deferred.DeferredHandler deferredHandler, Provider provider) {
        this.f88973a = deferredHandler;
        this.f88974b = provider;
    }

    /* JADX INFO: renamed from: e */
    static OptionalProvider m82551e() {
        return new OptionalProvider(f88971c, f88972d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m82552f(Provider provider) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m82553g() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m82554h(Deferred.DeferredHandler deferredHandler, Deferred.DeferredHandler deferredHandler2, Provider provider) {
        deferredHandler.mo82570a(provider);
        deferredHandler2.mo82570a(provider);
    }

    /* JADX INFO: renamed from: i */
    static OptionalProvider m82555i(Provider provider) {
        return new OptionalProvider(null, provider);
    }

    @Override // com.google.firebase.inject.Deferred
    /* JADX INFO: renamed from: a */
    public void mo82556a(final Deferred.DeferredHandler deferredHandler) {
        Provider provider;
        Provider provider2;
        Provider provider3 = this.f88974b;
        Provider provider4 = f88972d;
        if (provider3 != provider4) {
            deferredHandler.mo82570a(provider3);
            return;
        }
        synchronized (this) {
            provider = this.f88974b;
            if (provider != provider4) {
                provider2 = provider;
            } else {
                final Deferred.DeferredHandler deferredHandler2 = this.f88973a;
                this.f88973a = new Deferred.DeferredHandler() { // from class: com.google.firebase.components.n
                    @Override // com.google.firebase.inject.Deferred.DeferredHandler
                    /* JADX INFO: renamed from: a */
                    public final void mo82570a(Provider provider5) {
                        OptionalProvider.m82554h(deferredHandler2, deferredHandler, provider5);
                    }
                };
                provider2 = null;
            }
        }
        if (provider2 != null) {
            deferredHandler.mo82570a(provider);
        }
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        return this.f88974b.get();
    }

    /* JADX INFO: renamed from: j */
    void m82557j(Provider provider) {
        Deferred.DeferredHandler deferredHandler;
        if (this.f88974b != f88972d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            deferredHandler = this.f88973a;
            this.f88973a = null;
            this.f88974b = provider;
        }
        deferredHandler.mo82570a(provider);
    }
}
