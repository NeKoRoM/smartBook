package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hl */
/* JADX INFO: loaded from: classes5.dex */
public final class C21740hl implements rl1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f153243a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vo0 f153244b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ro0 f153245c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ql1 f153246d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final dm1 f153247e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ue1 f153248f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final CopyOnWriteArrayList<pl1> f153249g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private InterfaceC22649vr f153250h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hl$a */
    /* JADX INFO: loaded from: classes14.dex */
    public final class a implements InterfaceC22649vr {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22422s6 f153251a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21740hl f153252b;

        public a(C21740hl c21740hl, @NotNull C22422s6 adRequestData) {
            Intrinsics.m151744j(adRequestData, "adRequestData");
            this.f153252b = c21740hl;
            this.f153251a = adRequestData;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22649vr
        /* JADX INFO: renamed from: a */
        public final void mo137056a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22649vr
        /* JADX INFO: renamed from: a */
        public final void mo137057a(@NotNull InterfaceC22519tr rewardedAd) {
            Intrinsics.m151744j(rewardedAd, "rewardedAd");
            this.f153252b.f153247e.m135508a(this.f153251a, rewardedAd);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hl$b */
    /* JADX INFO: loaded from: classes13.dex */
    public final class b implements InterfaceC22649vr {
        public b() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22649vr
        /* JADX INFO: renamed from: a */
        public final void mo137056a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            InterfaceC22649vr interfaceC22649vr = C21740hl.this.f153250h;
            if (interfaceC22649vr != null) {
                interfaceC22649vr.mo137056a(error);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22649vr
        /* JADX INFO: renamed from: a */
        public final void mo137057a(@NotNull InterfaceC22519tr rewardedAd) {
            Intrinsics.m151744j(rewardedAd, "rewardedAd");
            InterfaceC22649vr interfaceC22649vr = C21740hl.this.f153250h;
            if (interfaceC22649vr != null) {
                interfaceC22649vr.mo137057a(rewardedAd);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hl$c */
    public final class c implements l90 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22422s6 f153254a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21740hl f153255b;

        public c(C21740hl c21740hl, @NotNull C22422s6 adRequestData) {
            Intrinsics.m151744j(adRequestData, "adRequestData");
            this.f153255b = c21740hl;
            this.f153254a = adRequestData;
        }

        @Override // com.yandex.mobile.ads.impl.l90
        public final void onAdShown() {
            this.f153255b.m137049b(this.f153254a);
        }
    }

    @JvmOverloads
    public C21740hl(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor, @NotNull ql1 adItemLoadControllerFactory, @NotNull dm1 preloadingCache, @NotNull ue1 preloadingAvailabilityValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(adItemLoadControllerFactory, "adItemLoadControllerFactory");
        Intrinsics.m151744j(preloadingCache, "preloadingCache");
        Intrinsics.m151744j(preloadingAvailabilityValidator, "preloadingAvailabilityValidator");
        this.f153243a = context;
        this.f153244b = mainThreadUsageValidator;
        this.f153245c = mainThreadExecutor;
        this.f153246d = adItemLoadControllerFactory;
        this.f153247e = preloadingCache;
        this.f153248f = preloadingAvailabilityValidator;
        this.f153249g = new CopyOnWriteArrayList<>();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private final void m137046a(C22422s6 c22422s6, InterfaceC22649vr interfaceC22649vr, String str) {
        C22422s6 c22422s6M140622a = C22422s6.m140622a(c22422s6, null, str, 2047);
        pl1 pl1VarM140096a = this.f153246d.m140096a(this.f153243a, this, c22422s6M140622a, new c(this, c22422s6M140622a));
        this.f153249g.add(pl1VarM140096a);
        pl1VarM140096a.mo134461a(c22422s6M140622a.m140623a());
        pl1VarM140096a.m139836a(interfaceC22649vr);
        pl1VarM140096a.mo133682b(c22422s6M140622a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m137048b(C21740hl this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        this$0.f153248f.getClass();
        if (!ue1.m141401a(adRequestData)) {
            this$0.m137046a(adRequestData, this$0.new b(), "default");
            return;
        }
        InterfaceC22519tr interfaceC22519trM135507a = this$0.f153247e.m135507a(adRequestData);
        if (interfaceC22519trM135507a == null) {
            this$0.m137046a(adRequestData, this$0.new b(), "default");
            return;
        }
        InterfaceC22649vr interfaceC22649vr = this$0.f153250h;
        if (interfaceC22649vr != null) {
            interfaceC22649vr.mo137057a(interfaceC22519trM135507a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: b */
    public final void m137049b(final C22422s6 c22422s6) {
        this.f153245c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.el2
            @Override // java.lang.Runnable
            public final void run() {
                C21740hl.m137050c(this.f152015b, c22422s6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m137050c(C21740hl this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        this$0.f153248f.getClass();
        if (ue1.m141401a(adRequestData) && this$0.f153247e.m135509c()) {
            this$0.m137046a(adRequestData, new a(this$0, adRequestData), "render");
        }
    }

    @Override // com.yandex.mobile.ads.impl.rl1
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo137053a() {
        this.f153244b.m142103a();
        this.f153245c.m140429a();
        for (pl1 pl1Var : this.f153249g) {
            pl1Var.m139836a((InterfaceC22649vr) null);
            pl1Var.mo134468d();
        }
        this.f153249g.clear();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22541u4
    /* JADX INFO: renamed from: a */
    public final void mo135491a(i90 i90Var) {
        pl1 loadController = (pl1) i90Var;
        Intrinsics.m151744j(loadController, "loadController");
        if (this.f153250h == null) {
            tk0.m141124c("RewardedAdLoader. RewardedAdLoadListener is null on finished ad loading. Please, keep active listener until ad loading finished or use cancelLoading().", new Object[0]);
        }
        loadController.m139836a((InterfaceC22649vr) null);
        this.f153249g.remove(loadController);
    }

    @Override // com.yandex.mobile.ads.impl.rl1
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo137054a(@NotNull final C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f153244b.m142103a();
        if (this.f153250h == null) {
            tk0.m141124c("RewardedAdLoader. RewardedAdLoadListener is on loading start. Please, use setAdLoadListener before loading Ad.", new Object[0]);
        }
        this.f153245c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.dl2
            @Override // java.lang.Runnable
            public final void run() {
                C21740hl.m137048b(this.f151603b, adRequestData);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.rl1
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo137055a(@Nullable ye2 ye2Var) {
        this.f153244b.m142103a();
        this.f153250h = ye2Var;
    }
}
