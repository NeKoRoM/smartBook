package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gl */
/* JADX INFO: loaded from: classes2.dex */
public final class C21678gl implements jl0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f152824a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vo0 f152825b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ro0 f152826c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final il0 f152827d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ql0 f152828e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ue1 f152829f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final CopyOnWriteArrayList<hl0> f152830g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private InterfaceC21422cr f152831h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gl$a */
    /* JADX INFO: loaded from: classes6.dex */
    public final class a implements l90 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22422s6 f152832a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21678gl f152833b;

        public a(C21678gl c21678gl, @NotNull C22422s6 adRequestData) {
            Intrinsics.m151744j(adRequestData, "adRequestData");
            this.f152833b = c21678gl;
            this.f152832a = adRequestData;
        }

        @Override // com.yandex.mobile.ads.impl.l90
        public final void onAdShown() {
            this.f152833b.m136740b(this.f152832a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gl$b */
    /* JADX INFO: loaded from: classes4.dex */
    public final class b implements InterfaceC21422cr {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22422s6 f152834a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C21678gl f152835b;

        public b(C21678gl c21678gl, @NotNull C22422s6 adRequestData) {
            Intrinsics.m151744j(adRequestData, "adRequestData");
            this.f152835b = c21678gl;
            this.f152834a = adRequestData;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21422cr
        /* JADX INFO: renamed from: a */
        public final void mo135009a(@NotNull InterfaceC21292ar interstitialAd) {
            Intrinsics.m151744j(interstitialAd, "interstitialAd");
            this.f152835b.f152828e.m140093a(this.f152834a, interstitialAd);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21422cr
        /* JADX INFO: renamed from: a */
        public final void mo135010a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gl$c */
    /* JADX INFO: loaded from: classes7.dex */
    public final class c implements InterfaceC21422cr {
        public c() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21422cr
        /* JADX INFO: renamed from: a */
        public final void mo135009a(@NotNull InterfaceC21292ar interstitialAd) {
            Intrinsics.m151744j(interstitialAd, "interstitialAd");
            InterfaceC21422cr interfaceC21422cr = C21678gl.this.f152831h;
            if (interfaceC21422cr != null) {
                interfaceC21422cr.mo135009a(interstitialAd);
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21422cr
        /* JADX INFO: renamed from: a */
        public final void mo135010a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            InterfaceC21422cr interfaceC21422cr = C21678gl.this.f152831h;
            if (interfaceC21422cr != null) {
                interfaceC21422cr.mo135010a(error);
            }
        }
    }

    @JvmOverloads
    public C21678gl(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor, @NotNull il0 adItemLoadControllerFactory, @NotNull ql0 preloadingCache, @NotNull ue1 preloadingAvailabilityValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(adItemLoadControllerFactory, "adItemLoadControllerFactory");
        Intrinsics.m151744j(preloadingCache, "preloadingCache");
        Intrinsics.m151744j(preloadingAvailabilityValidator, "preloadingAvailabilityValidator");
        this.f152824a = context;
        this.f152825b = mainThreadUsageValidator;
        this.f152826c = mainThreadExecutor;
        this.f152827d = adItemLoadControllerFactory;
        this.f152828e = preloadingCache;
        this.f152829f = preloadingAvailabilityValidator;
        this.f152830g = new CopyOnWriteArrayList<>();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private final void m136737a(C22422s6 c22422s6, InterfaceC21422cr interfaceC21422cr, String str) {
        C22422s6 c22422s6M140622a = C22422s6.m140622a(c22422s6, null, str, 2047);
        hl0 hl0VarM137538a = this.f152827d.m137538a(this.f152824a, this, c22422s6M140622a, new a(this, c22422s6M140622a));
        this.f152830g.add(hl0VarM137538a);
        hl0VarM137538a.mo134461a(c22422s6M140622a.m140623a());
        hl0VarM137538a.m137058a(interfaceC21422cr);
        hl0VarM137538a.mo133682b(c22422s6M140622a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m136739b(C21678gl this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        this$0.f152829f.getClass();
        if (!ue1.m141401a(adRequestData)) {
            this$0.m136737a(adRequestData, this$0.new c(), "default");
            return;
        }
        InterfaceC21292ar interfaceC21292arM140092a = this$0.f152828e.m140092a(adRequestData);
        if (interfaceC21292arM140092a == null) {
            this$0.m136737a(adRequestData, this$0.new c(), "default");
            return;
        }
        InterfaceC21422cr interfaceC21422cr = this$0.f152831h;
        if (interfaceC21422cr != null) {
            interfaceC21422cr.mo135009a(interfaceC21292arM140092a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @MainThread
    /* JADX INFO: renamed from: b */
    public final void m136740b(final C22422s6 c22422s6) {
        this.f152826c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.wk2
            @Override // java.lang.Runnable
            public final void run() {
                C21678gl.m136741c(this.f160567b, c22422s6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m136741c(C21678gl this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        this$0.f152829f.getClass();
        if (ue1.m141401a(adRequestData) && this$0.f152828e.m140094c()) {
            this$0.m136737a(adRequestData, new b(this$0, adRequestData), "render");
        }
    }

    @Override // com.yandex.mobile.ads.impl.jl0
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo136744a() {
        this.f152825b.m142103a();
        this.f152826c.m140429a();
        for (hl0 hl0Var : this.f152830g) {
            hl0Var.m137058a((InterfaceC21422cr) null);
            hl0Var.mo134468d();
        }
        this.f152830g.clear();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22541u4
    /* JADX INFO: renamed from: a */
    public final void mo135491a(i90 i90Var) {
        hl0 loadController = (hl0) i90Var;
        Intrinsics.m151744j(loadController, "loadController");
        if (this.f152831h == null) {
            tk0.m141124c("InterstitialAdLoader. InterstitialAdLoadListener is null on finished ad loading. Please, keep active listener until ad loading finished or use cancelLoading().", new Object[0]);
        }
        loadController.m137058a((InterfaceC21422cr) null);
        this.f152830g.remove(loadController);
    }

    @Override // com.yandex.mobile.ads.impl.jl0
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo136745a(@Nullable je2 je2Var) {
        this.f152825b.m142103a();
        this.f152831h = je2Var;
    }

    @Override // com.yandex.mobile.ads.impl.jl0
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo136746a(@NotNull final C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f152825b.m142103a();
        if (this.f152831h == null) {
            tk0.m141124c("InterstitialAdLoader. InterstitialAdLoadListener is null on loading start. Please, use setAdLoadListener before loading Ad.", new Object[0]);
        }
        this.f152826c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.vk2
            @Override // java.lang.Runnable
            public final void run() {
                C21678gl.m136739b(this.f159896b, adRequestData);
            }
        });
    }
}
