package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.op */
/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class C22200op<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f156409a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21305b1 f156410b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21386c3 f156411c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final c41 f156412d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ay1 f156413e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final d00 f156414f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C22334qp f156415g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final en0 f156416h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private y80 f156417i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private InterfaceC21382c1 f156418j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.op$a */
    /* JADX INFO: loaded from: classes.dex */
    private final class a implements InterfaceC21382c1 {
        public a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
        /* JADX INFO: renamed from: a */
        public final void mo134620a() {
            y80 y80Var = ((C22200op) C22200op.this).f156417i;
            if (y80Var != null) {
                y80Var.resume();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
        /* JADX INFO: renamed from: b */
        public final void mo134621b() {
            y80 y80Var = ((C22200op) C22200op.this).f156417i;
            if (y80Var != null) {
                y80Var.pause();
            }
        }
    }

    public /* synthetic */ C22200op(C21976l7 c21976l7, C21305b1 c21305b1, InterfaceC21386c3 interfaceC21386c3, c41 c41Var, ay1 ay1Var, d00 d00Var) {
        this(c21976l7, c21305b1, interfaceC21386c3, c41Var, ay1Var, d00Var, new C22334qp(), new en0(0));
    }

    @JvmOverloads
    public C22200op(@NotNull C21976l7<?> adResponse, @NotNull C21305b1 adActivityEventController, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull c41 nativeMediaContent, @NotNull ay1 timeProviderContainer, @Nullable d00 d00Var, @NotNull C22334qp contentCompleteControllerProvider, @NotNull en0 progressListener) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(contentCompleteControllerProvider, "contentCompleteControllerProvider");
        Intrinsics.m151744j(progressListener, "progressListener");
        this.f156409a = adResponse;
        this.f156410b = adActivityEventController;
        this.f156411c = adCompleteListener;
        this.f156412d = nativeMediaContent;
        this.f156413e = timeProviderContainer;
        this.f156414f = d00Var;
        this.f156415g = contentCompleteControllerProvider;
        this.f156416h = progressListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        a aVar = new a();
        this.f156410b.m134149a(aVar);
        this.f156418j = aVar;
        this.f156416h.m135877a(container);
        C22334qp c22334qp = this.f156415g;
        C21976l7<?> adResponse = this.f156409a;
        InterfaceC21386c3 adCompleteListener = this.f156411c;
        c41 nativeMediaContent = this.f156412d;
        ay1 timeProviderContainer = this.f156413e;
        d00 d00Var = this.f156414f;
        en0 progressListener = this.f156416h;
        c22334qp.getClass();
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(progressListener, "progressListener");
        y80 y80VarM139852a = new C22260pp(adResponse, adCompleteListener, nativeMediaContent, timeProviderContainer, d00Var, progressListener).m139852a();
        y80VarM139852a.start();
        this.f156417i = y80VarM139852a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        InterfaceC21382c1 interfaceC21382c1 = this.f156418j;
        if (interfaceC21382c1 != null) {
            this.f156410b.m134151b(interfaceC21382c1);
        }
        y80 y80Var = this.f156417i;
        if (y80Var != null) {
            y80Var.invalidate();
        }
        this.f156416h.m135878b();
    }
}
