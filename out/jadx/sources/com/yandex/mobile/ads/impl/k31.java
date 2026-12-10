package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class k31 implements y80 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final oa1 f154387a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22718ww f154388b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private InterfaceC21386c3 f154389c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private sf1 f154390d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k31$a */
    /* JADX INFO: loaded from: classes7.dex */
    private final class C21900a implements qa1 {
        public C21900a() {
        }

        @Override // com.yandex.mobile.ads.impl.qa1
        /* JADX INFO: renamed from: a */
        public final void mo136581a() {
            k31.m137923b(k31.this);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.k31$b */
    /* JADX INFO: loaded from: classes8.dex */
    private final class C21901b implements gy1 {

        /* JADX INFO: renamed from: a */
        private final long f154392a;

        public C21901b(long j3) {
            this.f154392a = j3;
        }

        @Override // com.yandex.mobile.ads.impl.gy1
        /* JADX INFO: renamed from: a */
        public final void mo136858a(long j3, long j4) {
            sf1 sf1Var = k31.this.f154390d;
            if (sf1Var != null) {
                long j5 = this.f154392a;
                sf1Var.mo135876a(j5, j5 - j3);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k31(InterfaceC21386c3 interfaceC21386c3, ay1 ay1Var, sf1 sf1Var) {
        this(interfaceC21386c3, ay1Var, sf1Var, oa1.C22172a.m139398a(false), ay1Var.m134125d());
        int i3 = oa1.f156222a;
    }

    @JvmOverloads
    public k31(@NotNull InterfaceC21386c3 adCompleteListener, @NotNull ay1 timeProviderContainer, @NotNull sf1 progressListener, @NotNull oa1 pausableTimer, @NotNull InterfaceC22718ww defaultContentDelayProvider) {
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(progressListener, "progressListener");
        Intrinsics.m151744j(pausableTimer, "pausableTimer");
        Intrinsics.m151744j(defaultContentDelayProvider, "defaultContentDelayProvider");
        this.f154387a = pausableTimer;
        this.f154388b = defaultContentDelayProvider;
        this.f154389c = adCompleteListener;
        this.f154390d = progressListener;
    }

    /* JADX INFO: renamed from: b */
    public static final void m137923b(k31 k31Var) {
        sf1 sf1Var = k31Var.f154390d;
        if (sf1Var != null) {
            sf1Var.mo135875a();
        }
        InterfaceC21386c3 interfaceC21386c3 = k31Var.f154389c;
        if (interfaceC21386c3 != null) {
            interfaceC21386c3.mo134696b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f154387a.invalidate();
        this.f154387a.mo139397a(null);
        this.f154389c = null;
        this.f154390d = null;
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
        this.f154387a.pause();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
        this.f154387a.resume();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        C21900a c21900a = new C21900a();
        long jMo135234a = this.f154388b.mo135234a();
        this.f154387a.mo139397a(new C21901b(jMo135234a));
        this.f154387a.mo139396a(jMo135234a, c21900a);
    }
}
