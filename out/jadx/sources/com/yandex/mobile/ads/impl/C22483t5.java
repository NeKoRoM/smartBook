package com.yandex.mobile.ads.impl;

import androidx.media3.common.util.Assertions;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t5 */
/* JADX INFO: loaded from: classes.dex */
public final class C22483t5 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22353r5 f158633a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22113n8 f158634b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22420s4 f158635c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final tc1 f158636d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hc1 f158637e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22292q5 f158638f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final oj0 f158639g;

    public C22483t5(@NotNull C21980l8 adStateDataController, @NotNull rc1 playerStateController, @NotNull C22353r5 adPlayerEventsController, @NotNull C22113n8 adStateHolder, @NotNull C22420s4 adInfoStorage, @NotNull tc1 playerStateHolder, @NotNull hc1 playerAdPlaybackController, @NotNull C22292q5 adPlayerDiscardController, @NotNull oj0 instreamSettings) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adInfoStorage, "adInfoStorage");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerAdPlaybackController, "playerAdPlaybackController");
        Intrinsics.m151744j(adPlayerDiscardController, "adPlayerDiscardController");
        Intrinsics.m151744j(instreamSettings, "instreamSettings");
        this.f158633a = adPlayerEventsController;
        this.f158634b = adStateHolder;
        this.f158635c = adInfoStorage;
        this.f158636d = playerStateHolder;
        this.f158637e = playerAdPlaybackController;
        this.f158638f = adPlayerDiscardController;
        this.f158639g = instreamSettings;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140973a(C22483t5 this$0, tj0 videoAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(videoAd, "$videoAd");
        this$0.f158633a.mo133981a(videoAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m140974b(C22483t5 this$0, tj0 videoAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(videoAd, "$videoAd");
        this$0.f158633a.mo133989e(videoAd);
    }

    /* JADX INFO: renamed from: a */
    public final void m140977a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        if (li0.f155135d == this.f158634b.m139072a(videoAd)) {
            this.f158634b.m139075a(videoAd, li0.f155136e);
            ad1 ad1VarM139077c = this.f158634b.m139077c();
            Assertions.m32646g(Intrinsics.m151739e(videoAd, ad1VarM139077c != null ? ad1VarM139077c.m133924d() : null));
            this.f158636d.m141047a(false);
            this.f158637e.m136964a();
            this.f158633a.mo133985b(videoAd);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m140978b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        li0 li0VarM139072a = this.f158634b.m139072a(videoAd);
        if (li0.f155133b == li0VarM139072a || li0.f155134c == li0VarM139072a) {
            this.f158634b.m139075a(videoAd, li0.f155135d);
            Object objM32644e = Assertions.m32644e(this.f158635c.m140611a(videoAd));
            Intrinsics.m151743i(objM32644e, "checkNotNull(...)");
            this.f158634b.m139074a(new ad1((C22107n4) objM32644e, videoAd));
            this.f158633a.mo133987c(videoAd);
            return;
        }
        if (li0.f155136e == li0VarM139072a) {
            ad1 ad1VarM139077c = this.f158634b.m139077c();
            Assertions.m32646g(Intrinsics.m151739e(videoAd, ad1VarM139077c != null ? ad1VarM139077c.m133924d() : null));
            this.f158634b.m139075a(videoAd, li0.f155135d);
            this.f158633a.mo133988d(videoAd);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m140979c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        if (li0.f155136e == this.f158634b.m139072a(videoAd)) {
            this.f158634b.m139075a(videoAd, li0.f155135d);
            ad1 ad1VarM139077c = this.f158634b.m139077c();
            Assertions.m32646g(Intrinsics.m151739e(videoAd, ad1VarM139077c != null ? ad1VarM139077c.m133924d() : null));
            this.f158636d.m141047a(true);
            this.f158637e.m136965b();
            this.f158633a.mo133988d(videoAd);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m140980d(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        C22292q5.b bVar = this.f158639g.m139484e() ? C22292q5.b.f157115c : C22292q5.b.f157114b;
        C22292q5.a aVar = new C22292q5.a() { // from class: com.yandex.mobile.ads.impl.jt2
            @Override // com.yandex.mobile.ads.impl.C22292q5.a
            /* JADX INFO: renamed from: a */
            public final void mo137847a() {
                C22483t5.m140973a(this.f154301a, videoAd);
            }
        };
        li0 li0VarM139072a = this.f158634b.m139072a(videoAd);
        li0 li0Var = li0.f155133b;
        if (li0Var == li0VarM139072a) {
            C22107n4 c22107n4M140611a = this.f158635c.m140611a(videoAd);
            if (c22107n4M140611a != null) {
                this.f158638f.m139958a(c22107n4M140611a, bVar, aVar);
                return;
            }
            return;
        }
        this.f158634b.m139075a(videoAd, li0Var);
        ad1 ad1VarM139077c = this.f158634b.m139077c();
        if (ad1VarM139077c != null) {
            this.f158638f.m139958a(ad1VarM139077c.m133923c(), bVar, aVar);
        } else {
            dl0.m135497b(new Object[0]);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m140981e(@NotNull final tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        C22292q5.b bVar = C22292q5.b.f157114b;
        C22292q5.a aVar = new C22292q5.a() { // from class: com.yandex.mobile.ads.impl.kt2
            @Override // com.yandex.mobile.ads.impl.C22292q5.a
            /* JADX INFO: renamed from: a */
            public final void mo137847a() {
                C22483t5.m140974b(this.f154782a, videoAd);
            }
        };
        li0 li0VarM139072a = this.f158634b.m139072a(videoAd);
        li0 li0Var = li0.f155133b;
        if (li0Var == li0VarM139072a) {
            C22107n4 c22107n4M140611a = this.f158635c.m140611a(videoAd);
            if (c22107n4M140611a != null) {
                this.f158638f.m139958a(c22107n4M140611a, bVar, aVar);
                return;
            }
            return;
        }
        this.f158634b.m139075a(videoAd, li0Var);
        ad1 ad1VarM139077c = this.f158634b.m139077c();
        if (ad1VarM139077c == null) {
            dl0.m135497b(new Object[0]);
        } else {
            this.f158638f.m139958a(ad1VarM139077c.m133923c(), bVar, aVar);
        }
    }
}
