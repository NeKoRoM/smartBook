package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i31 implements y80 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22257pn f153448a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22326qn f153449b;

    /* JADX INFO: renamed from: c */
    private final long f153450c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final oa1 f153451d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21768a f153452e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i31$a */
    private final class C21768a implements qa1 {
        public C21768a() {
        }

        @Override // com.yandex.mobile.ads.impl.qa1
        /* JADX INFO: renamed from: a */
        public final void mo136581a() {
            i31.m137213a(i31.this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i31(C21976l7 c21976l7, InterfaceC22257pn interfaceC22257pn, ay1 ay1Var) {
        C22326qn c22326qnM134124c = ay1Var.m134124c();
        long jM137680a = j31.m137680a(c21976l7);
        int i3 = oa1.f156222a;
        this(c21976l7, interfaceC22257pn, ay1Var, c22326qnM134124c, jM137680a, oa1.C22172a.m139398a(false));
    }

    public i31(@NotNull C21976l7<?> adResponse, @NotNull InterfaceC22257pn closeShowListener, @NotNull ay1 timeProviderContainer, @NotNull C22326qn closeTimerProgressIncrementer, long j3, @NotNull oa1 pausableTimer) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(closeShowListener, "closeShowListener");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(closeTimerProgressIncrementer, "closeTimerProgressIncrementer");
        Intrinsics.m151744j(pausableTimer, "pausableTimer");
        this.f153448a = closeShowListener;
        this.f153449b = closeTimerProgressIncrementer;
        this.f153450c = j3;
        this.f153451d = pausableTimer;
        this.f153452e = new C21768a();
    }

    /* JADX INFO: renamed from: a */
    public static final void m137213a(i31 i31Var) {
        i31Var.f153448a.mo139843a();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f153451d.invalidate();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
        this.f153451d.pause();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
        this.f153451d.resume();
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        long jMax = Math.max(0L, this.f153450c - this.f153449b.m140099a());
        this.f153451d.mo139397a(this.f153449b);
        this.f153451d.mo139396a(jMax, this.f153452e);
    }
}
