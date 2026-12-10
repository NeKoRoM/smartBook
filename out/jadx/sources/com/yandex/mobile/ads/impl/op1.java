package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class op1 implements InterfaceC21674gh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21409ch f156420a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final m41 f156421b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22247ph f156422c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final n21 f156423d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final in1 f156424e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final v21 f156425f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Handler f156426g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final wp1 f156427h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C21546eh f156428i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final x01 f156429j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final ViewTreeObserver.OnPreDrawListener f156430k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private C21976l7<String> f156431l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private k11 f156432m;

    /* JADX INFO: renamed from: n */
    private boolean f156433n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private C22186oh f156434o;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.op1$a */
    /* JADX INFO: loaded from: classes3.dex */
    public final class C22201a implements qk1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final Context f156435a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C21976l7<?> f156436b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ op1 f156437c;

        public C22201a(op1 op1Var, @NotNull Context context, @NotNull C21976l7<?> adResponse) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(adResponse, "adResponse");
            this.f156437c = op1Var;
            this.f156435a = context;
            this.f156436b = adResponse;
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133847a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            this.f156437c.f156424e.m137552a(this.f156435a, this.f156436b, this.f156437c.f156423d);
            this.f156437c.f156424e.m137553a(this.f156435a, this.f156436b, (o21) null);
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133848a(@NotNull s11 nativeAdResponse) {
            Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
            o21 o21Var = new o21(this.f156436b, nativeAdResponse, this.f156437c.f156420a.m134469e());
            this.f156437c.f156424e.m137552a(this.f156435a, this.f156436b, this.f156437c.f156423d);
            this.f156437c.f156424e.m137553a(this.f156435a, this.f156436b, o21Var);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.op1$b */
    /* JADX INFO: loaded from: classes7.dex */
    public final class C22202b implements m41.InterfaceC22042b {
        public C22202b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m139520a(op1 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.m139519a();
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133849a(@NotNull k11 createdNativeAd) {
            Intrinsics.m151744j(createdNativeAd, "createdNativeAd");
            if (op1.this.f156433n) {
                return;
            }
            op1.this.f156432m = createdNativeAd;
            Handler handler = op1.this.f156426g;
            final op1 op1Var = op1.this;
            handler.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.bp2
                @Override // java.lang.Runnable
                public final void run() {
                    op1.C22202b.m139520a(op1Var);
                }
            });
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133850a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            if (op1.this.f156433n) {
                return;
            }
            op1.m139514f(op1.this);
            op1.this.f156420a.mo134465b(adRequestError);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.op1$c */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C22203c implements InterfaceC21607fh {
        C22203c() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21607fh
        /* JADX INFO: renamed from: a */
        public final void mo136180a() {
            op1.this.f156420a.mo134483s();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21607fh
        /* JADX INFO: renamed from: a */
        public final void mo136181a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            op1.this.f156420a.mo134465b(error);
        }
    }

    public op1(@NotNull C21409ch loadController, @NotNull lo1 sdkEnvironmentModule, @NotNull m41 nativeResponseCreator, @NotNull C22247ph contentControllerCreator, @NotNull n21 requestParameterManager, @NotNull in1 sdkAdapterReporter, @NotNull v21 adEventListener, @NotNull Handler handler, @NotNull wp1 sdkSettings, @NotNull C21546eh sizeValidator, @NotNull x01 infoProvider) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeResponseCreator, "nativeResponseCreator");
        Intrinsics.m151744j(contentControllerCreator, "contentControllerCreator");
        Intrinsics.m151744j(requestParameterManager, "requestParameterManager");
        Intrinsics.m151744j(sdkAdapterReporter, "sdkAdapterReporter");
        Intrinsics.m151744j(adEventListener, "adEventListener");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        Intrinsics.m151744j(sizeValidator, "sizeValidator");
        Intrinsics.m151744j(infoProvider, "infoProvider");
        this.f156420a = loadController;
        this.f156421b = nativeResponseCreator;
        this.f156422c = contentControllerCreator;
        this.f156423d = requestParameterManager;
        this.f156424e = sdkAdapterReporter;
        this.f156425f = adEventListener;
        this.f156426g = handler;
        this.f156427h = sdkSettings;
        this.f156428i = sizeValidator;
        this.f156429j = infoProvider;
        this.f156430k = new ViewTreeObserver.OnPreDrawListener() { // from class: com.yandex.mobile.ads.impl.ap2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return op1.m139515g(this.f150039b);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    public static final void m139514f(op1 op1Var) {
        op1Var.f156431l = null;
        op1Var.f156432m = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m139515g(final op1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.f156426g.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.zo2
            @Override // java.lang.Runnable
            public final void run() {
                op1.m139516h(this.f161982b);
            }
        }, 50L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m139516h(op1 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        a92.m133872a(this$0.f156420a.m134935z(), false);
    }

    /* JADX INFO: renamed from: a */
    public final void m139519a() {
        k11 k11Var;
        if (this.f156433n) {
            this.f156420a.mo134465b(C22485t6.m140999g());
            return;
        }
        C21976l7<String> c21976l7 = this.f156431l;
        zk0 zk0VarM134935z = this.f156420a.m134935z();
        if (c21976l7 == null || (k11Var = this.f156432m) == null) {
            return;
        }
        Intrinsics.m151742h(k11Var, "null cannot be cast to non-null type com.monetization.ads.nativeads.NativeAdPrivate");
        C22186oh c22186ohM139802a = this.f156422c.m139802a(this.f156420a.m134474j(), c21976l7, k11Var, zk0VarM134935z, this.f156425f, this.f156430k, this.f156420a.m134930A());
        this.f156434o = c22186ohM139802a;
        c22186ohM139802a.m139434a(c21976l7.m138403I(), new C22203c());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    /* JADX INFO: renamed from: a */
    public final void mo116365a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        C22186oh c22186oh = this.f156434o;
        if (c22186oh != null) {
            c22186oh.m139433a();
        }
        this.f156421b.m138802a();
        this.f156431l = null;
        this.f156432m = null;
        this.f156433n = true;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    /* JADX INFO: renamed from: a */
    public final void mo116366a(@NotNull Context context, @NotNull C21976l7<String> response) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(response, "response");
        un1 un1VarM142488a = this.f156427h.m142488a(context);
        if (un1VarM142488a == null || !un1VarM142488a.m141531e0()) {
            this.f156420a.mo134465b(C22485t6.m141014v());
            return;
        }
        if (this.f156433n) {
            return;
        }
        ms1 ms1VarM134479o = this.f156420a.m134479o();
        ms1 ms1VarM138403I = response.m138403I();
        this.f156431l = response;
        if (ms1VarM134479o != null && os1.m139534a(context, response, ms1VarM138403I, this.f156428i, ms1VarM134479o)) {
            this.f156421b.m138803a(response, new C22202b(), new C22201a(this, context, response));
            return;
        }
        C22224p3 c22224p3M140990a = C22485t6.m140990a(ms1VarM134479o != null ? ms1VarM134479o.mo138967c(context) : 0, ms1VarM134479o != null ? ms1VarM134479o.mo138964a(context) : 0, ms1VarM138403I.getWidth(), ms1VarM138403I.getHeight(), w92.m142373c(context), w92.m142371b(context));
        tk0.m141121a(c22224p3M140990a.m139732d(), new Object[0]);
        this.f156420a.mo134465b(c22224p3M140990a);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    @Nullable
    public final String getAdInfo() {
        return this.f156429j.m142595a(this.f156432m);
    }
}
