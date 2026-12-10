package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class oj0 {

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final Object f156344d = new Object();

    /* JADX INFO: renamed from: e */
    @Nullable
    private static volatile oj0 f156345e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f156346f = 0;

    /* JADX INFO: renamed from: a */
    private boolean f156347a;

    /* JADX INFO: renamed from: b */
    private boolean f156348b;

    /* JADX INFO: renamed from: c */
    private boolean f156349c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oj0$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class C22192a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static oj0 m139485a() {
            if (oj0.f156345e == null) {
                synchronized (oj0.f156344d) {
                    try {
                        if (oj0.f156345e == null) {
                            oj0.f156345e = new oj0(0);
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            oj0 oj0Var = oj0.f156345e;
            if (oj0Var != null) {
                return oj0Var;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    private oj0() {
        this.f156347a = true;
        this.f156348b = true;
        this.f156349c = true;
    }

    public /* synthetic */ oj0(int i3) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final void m139479a(boolean z2) {
        this.f156349c = z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m139480b(boolean z2) {
        this.f156347a = z2;
    }

    /* JADX INFO: renamed from: c */
    public final void m139481c(boolean z2) {
        this.f156348b = z2;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m139482c() {
        return this.f156349c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m139483d() {
        return this.f156347a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m139484e() {
        return this.f156348b;
    }
}
