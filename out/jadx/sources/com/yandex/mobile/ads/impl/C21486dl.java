package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dl */
/* JADX INFO: loaded from: classes2.dex */
@MainThread
public final class C21486dl implements InterfaceC21332be {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151587a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vo0 f151588b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ro0 f151589c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21474de f151590d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21538ee f151591e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ue1 f151592f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final CopyOnWriteArrayList<C21264ae> f151593g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private InterfaceC21950kq f151594h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dl$a */
    /* JADX INFO: loaded from: classes.dex */
    public final class a implements l90 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22422s6 f151595a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21486dl f151596b;

        public a(C21486dl c21486dl, @NotNull C22422s6 adRequestData) {
            Intrinsics.m151744j(adRequestData, "adRequestData");
            this.f151596b = c21486dl;
            this.f151595a = adRequestData;
        }

        @Override // com.yandex.mobile.ads.impl.l90
        public final void onAdShown() {
            this.f151596b.m135487b(this.f151595a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dl$b */
    /* JADX INFO: loaded from: classes6.dex */
    public final class b implements InterfaceC21950kq {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22422s6 f151597a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21486dl f151598b;

        public b(C21486dl c21486dl, @NotNull C22422s6 adRequestData) {
            Intrinsics.m151744j(adRequestData, "adRequestData");
            this.f151598b = c21486dl;
            this.f151597a = adRequestData;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21950kq
        /* JADX INFO: renamed from: a */
        public final void mo135492a(@NotNull InterfaceC21811iq appOpenAd) {
            Intrinsics.m151744j(appOpenAd, "appOpenAd");
            this.f151598b.f151591e.m135774a(this.f151597a, appOpenAd);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21950kq
        /* JADX INFO: renamed from: a */
        public final void mo135493a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dl$c */
    /* JADX INFO: loaded from: classes4.dex */
    public final class c implements InterfaceC21950kq {
        public c() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21950kq
        /* JADX INFO: renamed from: a */
        public final void mo135492a(@NotNull InterfaceC21811iq appOpenAd) {
            Intrinsics.m151744j(appOpenAd, "appOpenAd");
            InterfaceC21950kq interfaceC21950kq = C21486dl.this.f151594h;
            if (interfaceC21950kq != null) {
                interfaceC21950kq.mo135492a(appOpenAd);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21950kq
        /* JADX INFO: renamed from: a */
        public final void mo135493a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            InterfaceC21950kq interfaceC21950kq = C21486dl.this.f151594h;
            if (interfaceC21950kq != null) {
                interfaceC21950kq.mo135493a(error);
            }
        }
    }

    @JvmOverloads
    public C21486dl(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor, @NotNull C21474de adLoadControllerFactory, @NotNull C21538ee preloadingCache, @NotNull ue1 preloadingAvailabilityValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(adLoadControllerFactory, "adLoadControllerFactory");
        Intrinsics.m151744j(preloadingCache, "preloadingCache");
        Intrinsics.m151744j(preloadingAvailabilityValidator, "preloadingAvailabilityValidator");
        this.f151587a = context;
        this.f151588b = mainThreadUsageValidator;
        this.f151589c = mainThreadExecutor;
        this.f151590d = adLoadControllerFactory;
        this.f151591e = preloadingCache;
        this.f151592f = preloadingAvailabilityValidator;
        this.f151593g = new CopyOnWriteArrayList<>();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private final void m135484a(C22422s6 c22422s6, InterfaceC21950kq interfaceC21950kq, String str) {
        C22422s6 c22422s6M140622a = C22422s6.m140622a(c22422s6, null, str, 2047);
        C21264ae c21264aeM135435a = this.f151590d.m135435a(this.f151587a, this, c22422s6M140622a, new a(this, c22422s6M140622a));
        this.f151593g.add(c21264aeM135435a);
        c21264aeM135435a.mo134461a(c22422s6M140622a.m140623a());
        c21264aeM135435a.m133930a(interfaceC21950kq);
        c21264aeM135435a.mo133682b(c22422s6M140622a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m135486b(C21486dl this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        this$0.f151592f.getClass();
        if (!ue1.m141401a(adRequestData)) {
            this$0.m135484a(adRequestData, this$0.new c(), "default");
            return;
        }
        InterfaceC21811iq interfaceC21811iqM135773a = this$0.f151591e.m135773a(adRequestData);
        if (interfaceC21811iqM135773a == null) {
            this$0.m135484a(adRequestData, this$0.new c(), "default");
            return;
        }
        InterfaceC21950kq interfaceC21950kq = this$0.f151594h;
        if (interfaceC21950kq != null) {
            interfaceC21950kq.mo135492a(interfaceC21811iqM135773a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: b */
    public final void m135487b(final C22422s6 c22422s6) {
        this.f151589c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.oj2
            @Override // java.lang.Runnable
            public final void run() {
                C21486dl.m135488c(this.f156350b, c22422s6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m135488c(C21486dl this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        this$0.f151592f.getClass();
        if (ue1.m141401a(adRequestData) && this$0.f151591e.m135775c()) {
            this$0.m135484a(adRequestData, new b(this$0, adRequestData), "render");
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21332be
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo134357a() {
        this.f151588b.m142103a();
        this.f151589c.m140429a();
        for (C21264ae c21264ae : this.f151593g) {
            c21264ae.m133930a((InterfaceC21950kq) null);
            c21264ae.mo134468d();
        }
        this.f151593g.clear();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22541u4
    /* JADX INFO: renamed from: a */
    public final void mo135491a(i90 i90Var) {
        C21264ae loadController = (C21264ae) i90Var;
        Intrinsics.m151744j(loadController, "loadController");
        if (this.f151594h == null) {
            tk0.m141124c("AppOpenAdLoader. AppOpenAdLoadListener is null on finished ad loading. Please, keep active listener until ad loading finished or use cancelLoading().", new Object[0]);
        }
        loadController.m133930a((InterfaceC21950kq) null);
        this.f151593g.remove(loadController);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21332be
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo134358a(@Nullable nd2 nd2Var) {
        this.f151588b.m142103a();
        this.f151594h = nd2Var;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21332be
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo134359a(@NotNull final C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f151588b.m142103a();
        if (this.f151594h == null) {
            tk0.m141124c("AppOpenAdLoader. AppOpenAdLoadListener is null on loading start. Please, use setAdLoadListener before loading Ad.", new Object[0]);
        }
        this.f151589c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.pj2
            @Override // java.lang.Runnable
            public final void run() {
                C21486dl.m135486b(this.f156761b, adRequestData);
            }
        });
    }
}
