package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;

/* JADX INFO: loaded from: classes10.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {

    /* JADX INFO: renamed from: b */
    private static final InstanceFactory f73084b = new InstanceFactory(null);

    /* JADX INFO: renamed from: a */
    private final Object f73085a;

    private InstanceFactory(Object obj) {
        this.f73085a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static Factory m66857a(Object obj) {
        return new InstanceFactory(Preconditions.m66860c(obj, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f73085a;
    }
}
