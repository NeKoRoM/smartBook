package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class ConstructorDetector implements Serializable {

    /* JADX INFO: renamed from: f */
    public static final ConstructorDetector f70312f = new ConstructorDetector(SingleArgConstructor.HEURISTIC);

    /* JADX INFO: renamed from: g */
    public static final ConstructorDetector f70313g = new ConstructorDetector(SingleArgConstructor.PROPERTIES);

    /* JADX INFO: renamed from: h */
    public static final ConstructorDetector f70314h = new ConstructorDetector(SingleArgConstructor.DELEGATING);

    /* JADX INFO: renamed from: i */
    public static final ConstructorDetector f70315i = new ConstructorDetector(SingleArgConstructor.REQUIRE_MODE);

    /* JADX INFO: renamed from: b */
    protected final SingleArgConstructor f70316b;

    /* JADX INFO: renamed from: c */
    protected final boolean f70317c;

    /* JADX INFO: renamed from: d */
    protected final boolean f70318d;

    /* JADX INFO: loaded from: classes5.dex */
    public enum SingleArgConstructor {
        DELEGATING,
        PROPERTIES,
        HEURISTIC,
        REQUIRE_MODE
    }

    protected ConstructorDetector(SingleArgConstructor singleArgConstructor) {
        this(singleArgConstructor, false, false);
    }

    protected ConstructorDetector(SingleArgConstructor singleArgConstructor, boolean z2, boolean z3) {
        this.f70316b = singleArgConstructor;
        this.f70317c = z2;
        this.f70318d = z3;
    }

    /* JADX INFO: renamed from: a */
    public boolean m63455a() {
        return this.f70317c;
    }

    /* JADX INFO: renamed from: b */
    public boolean m63456b(Class cls) {
        if (this.f70317c) {
            return false;
        }
        return this.f70318d || !ClassUtil.m65494M(cls) || Throwable.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: c */
    public boolean m63457c() {
        return this.f70316b == SingleArgConstructor.DELEGATING;
    }

    /* JADX INFO: renamed from: d */
    public boolean m63458d() {
        return this.f70316b == SingleArgConstructor.PROPERTIES;
    }

    /* JADX INFO: renamed from: e */
    public SingleArgConstructor m63459e() {
        return this.f70316b;
    }
}
