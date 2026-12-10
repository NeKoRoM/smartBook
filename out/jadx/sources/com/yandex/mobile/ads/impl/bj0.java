package com.yandex.mobile.ads.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class bj0 {

    /* JADX INFO: renamed from: a */
    private final boolean f150447a;

    /* JADX INFO: renamed from: b */
    private final float f150448b;

    /* JADX INFO: renamed from: c */
    private final boolean f150449c;

    /* JADX INFO: renamed from: d */
    private final float f150450d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bj0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C21347a {

        /* JADX INFO: renamed from: a */
        private boolean f150451a;

        /* JADX INFO: renamed from: b */
        private float f150452b;

        /* JADX INFO: renamed from: c */
        private boolean f150453c;

        /* JADX INFO: renamed from: d */
        private float f150454d;

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21347a m134502a(float f3) {
            this.f150452b = f3;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final bj0 m134503a() {
            return new bj0(this);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final void m134504a(boolean z2) {
            this.f150453c = z2;
        }

        /* JADX INFO: renamed from: b */
        public final float m134505b() {
            return this.f150452b;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21347a m134506b(boolean z2) {
            this.f150451a = z2;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final void m134507b(float f3) {
            this.f150454d = f3;
        }

        /* JADX INFO: renamed from: c */
        public final float m134508c() {
            return this.f150454d;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m134509d() {
            return this.f150453c;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m134510e() {
            return this.f150451a;
        }
    }

    /* synthetic */ bj0(C21347a c21347a) {
        this(c21347a.m134510e(), c21347a.m134505b(), c21347a.m134509d(), c21347a.m134508c());
    }

    private bj0(boolean z2, float f3, boolean z3, float f4) {
        this.f150447a = z2;
        this.f150448b = f3;
        this.f150449c = z3;
        this.f150450d = f4;
    }

    /* JADX INFO: renamed from: a */
    public final float m134498a() {
        return this.f150448b;
    }

    /* JADX INFO: renamed from: b */
    public final float m134499b() {
        return this.f150450d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m134500c() {
        return this.f150449c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m134501d() {
        return this.f150447a;
    }
}
