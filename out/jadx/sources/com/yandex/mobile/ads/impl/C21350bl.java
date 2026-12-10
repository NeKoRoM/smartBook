package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bl */
/* JADX INFO: loaded from: classes12.dex */
public final class C21350bl {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final lj1 f150469a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ik1 f150470b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bl$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final lj1 f150471a;

        public a(long j3, @NotNull lj1 request) {
            Intrinsics.m151744j(request, "request");
            this.f150471a = request;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21350bl m134530a() {
            C21350bl c21350bl = new C21350bl(this.f150471a, null);
            return (c21350bl.m134529b() == null || !this.f150471a.m138596b().m139831a()) ? c21350bl : new C21350bl(null, null);
        }
    }

    public C21350bl(@Nullable lj1 lj1Var, @Nullable ik1 ik1Var) {
        this.f150469a = lj1Var;
        this.f150470b = ik1Var;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ik1 m134528a() {
        return this.f150470b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final lj1 m134529b() {
        return this.f150469a;
    }
}
