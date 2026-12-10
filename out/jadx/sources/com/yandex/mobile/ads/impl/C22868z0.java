package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C22868z0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f161725a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f161726b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final qo1 f161727c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final k11 f161728d;

    /* JADX INFO: renamed from: e */
    private final int f161729e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22296q7 f161730f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21976l7<?> f161731a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C21645g3 f161732b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final C22296q7 f161733c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private qo1 f161734d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private k11 f161735e;

        /* JADX INFO: renamed from: f */
        private int f161736f;

        public a(@NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @NotNull C22296q7 adResultReceiver) {
            Intrinsics.m151744j(adResponse, "adResponse");
            Intrinsics.m151744j(adConfiguration, "adConfiguration");
            Intrinsics.m151744j(adResultReceiver, "adResultReceiver");
            this.f161731a = adResponse;
            this.f161732b = adConfiguration;
            this.f161733c = adResultReceiver;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21645g3 m143469a() {
            return this.f161732b;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m143470a(int i3) {
            this.f161736f = i3;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m143471a(@NotNull k11 nativeAd) {
            Intrinsics.m151744j(nativeAd, "nativeAd");
            this.f161735e = nativeAd;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m143472a(@NotNull qo1 contentController) {
            Intrinsics.m151744j(contentController, "contentController");
            this.f161734d = contentController;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21976l7<?> m143473b() {
            return this.f161731a;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C22296q7 m143474c() {
            return this.f161733c;
        }

        @Nullable
        /* JADX INFO: renamed from: d */
        public final k11 m143475d() {
            return this.f161735e;
        }

        /* JADX INFO: renamed from: e */
        public final int m143476e() {
            return this.f161736f;
        }

        @Nullable
        /* JADX INFO: renamed from: f */
        public final qo1 m143477f() {
            return this.f161734d;
        }
    }

    public C22868z0(@NotNull a builder) {
        Intrinsics.m151744j(builder, "builder");
        this.f161725a = builder.m143473b();
        this.f161726b = builder.m143469a();
        this.f161727c = builder.m143477f();
        this.f161728d = builder.m143475d();
        this.f161729e = builder.m143476e();
        this.f161730f = builder.m143474c();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21645g3 m143463a() {
        return this.f161726b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21976l7<?> m143464b() {
        return this.f161725a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C22296q7 m143465c() {
        return this.f161730f;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final k11 m143466d() {
        return this.f161728d;
    }

    /* JADX INFO: renamed from: e */
    public final int m143467e() {
        return this.f161729e;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final qo1 m143468f() {
        return this.f161727c;
    }
}
