package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes6.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {

    /* JADX INFO: renamed from: b */
    private static final InstanceFactory f162388b = new InstanceFactory(null);

    /* JADX INFO: renamed from: a */
    private final Object f162389a;

    private InstanceFactory(Object obj) {
        this.f162389a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static Factory m143800a(Object obj) {
        return new InstanceFactory(Preconditions.m143818c(obj, "instance cannot be null"));
    }

    /* JADX INFO: renamed from: b */
    public static Factory m143801b(Object obj) {
        return obj == null ? m143802c() : new InstanceFactory(obj);
    }

    /* JADX INFO: renamed from: c */
    private static InstanceFactory m143802c() {
        return f162388b;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f162389a;
    }
}
