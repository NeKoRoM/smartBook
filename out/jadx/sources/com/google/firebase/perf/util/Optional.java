package com.google.firebase.perf.util;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class Optional<T> {

    /* JADX INFO: renamed from: a */
    private final Object f91702a;

    private Optional() {
        this.f91702a = null;
    }

    private Optional(Object obj) {
        if (obj == null) {
            throw new NullPointerException("value for optional is empty.");
        }
        this.f91702a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static Optional m86073a() {
        return new Optional();
    }

    /* JADX INFO: renamed from: b */
    public static Optional m86074b(Object obj) {
        return obj == null ? m86073a() : m86075e(obj);
    }

    /* JADX INFO: renamed from: e */
    public static Optional m86075e(Object obj) {
        return new Optional(obj);
    }

    /* JADX INFO: renamed from: c */
    public Object m86076c() {
        Object obj = this.f91702a;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    /* JADX INFO: renamed from: d */
    public boolean m86077d() {
        return this.f91702a != null;
    }
}
