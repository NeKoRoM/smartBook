package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public class Lazy<T> implements Provider<T> {

    /* JADX INFO: renamed from: c */
    private static final Object f88966c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile Object f88967a = f88966c;

    /* JADX INFO: renamed from: b */
    private volatile Provider f88968b;

    public Lazy(Provider provider) {
        this.f88968b = provider;
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        Object obj = this.f88967a;
        Object obj2 = f88966c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f88967a;
                    if (obj == obj2) {
                        obj = this.f88968b.get();
                        this.f88967a = obj;
                        this.f88968b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
