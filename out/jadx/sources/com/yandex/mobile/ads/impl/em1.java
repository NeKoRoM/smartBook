package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class em1<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21305b1 f152022a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hy1 f152023b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final r41 f152024c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC21382c1 f152025d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.em1$a */
    /* JADX INFO: loaded from: classes.dex */
    static final class C21558a implements InterfaceC21382c1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final r41 f152026a;

        public C21558a(@NotNull r41 nativeRewardViewController) {
            Intrinsics.m151744j(nativeRewardViewController, "nativeRewardViewController");
            this.f152026a = nativeRewardViewController;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
        /* JADX INFO: renamed from: a */
        public final void mo134620a() {
            this.f152026a.m140244c();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
        /* JADX INFO: renamed from: b */
        public final void mo134621b() {
            this.f152026a.m140243b();
        }
    }

    public /* synthetic */ em1(C21305b1 c21305b1, iy1 iy1Var, c41 c41Var, ay1 ay1Var) {
        r41 r41Var = new r41(iy1Var, c41Var, ay1Var);
        this(c21305b1, iy1Var, c41Var, ay1Var, r41Var, new C21558a(r41Var));
    }

    @JvmOverloads
    public em1(@NotNull C21305b1 adActivityEventController, @NotNull iy1 timerViewProvider, @NotNull c41 nativeMediaContent, @NotNull ay1 timeProviderContainer, @NotNull r41 nativeRewardViewController, @NotNull InterfaceC21382c1 adActivityFocusListener) {
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(timerViewProvider, "timerViewProvider");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(nativeRewardViewController, "nativeRewardViewController");
        Intrinsics.m151744j(adActivityFocusListener, "adActivityFocusListener");
        this.f152022a = adActivityEventController;
        this.f152023b = timerViewProvider;
        this.f152024c = nativeRewardViewController;
        this.f152025d = adActivityFocusListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f152022a.m134149a(this.f152025d);
        this.f152024c.m140242a(this.f152023b.mo137127b(container));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f152022a.m134151b(this.f152025d);
        this.f152024c.m140241a();
    }
}
