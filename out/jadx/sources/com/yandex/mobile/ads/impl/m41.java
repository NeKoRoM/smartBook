package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f155375a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l41 f155376b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final d01 f155377c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m41$a */
    /* JADX INFO: loaded from: classes12.dex */
    private final class C22041a implements qk1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21976l7<String> f155378a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final InterfaceC22042b f155379b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final qk1 f155380c;

        /* JADX INFO: renamed from: d */
        @NotNull
        private final np1 f155381d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ m41 f155382e;

        public C22041a(m41 m41Var, @NotNull C21976l7<String> adResponse, @NotNull InterfaceC22042b responseCreationListener, @NotNull qk1 responseConverterListener, @NotNull np1 sdkNativeAdFactoriesProviderCreator) {
            Intrinsics.m151744j(adResponse, "adResponse");
            Intrinsics.m151744j(responseCreationListener, "responseCreationListener");
            Intrinsics.m151744j(responseConverterListener, "responseConverterListener");
            Intrinsics.m151744j(sdkNativeAdFactoriesProviderCreator, "sdkNativeAdFactoriesProviderCreator");
            this.f155382e = m41Var;
            this.f155378a = adResponse;
            this.f155379b = responseCreationListener;
            this.f155380c = responseConverterListener;
            this.f155381d = sdkNativeAdFactoriesProviderCreator;
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133847a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            this.f155380c.mo133847a(adRequestError);
            this.f155379b.mo133850a(adRequestError);
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133848a(@NotNull s11 nativeAdResponse) {
            Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
            this.f155380c.mo133848a(nativeAdResponse);
            C21976l7<String> c21976l7 = this.f155378a;
            InterfaceC22042b interfaceC22042b = this.f155379b;
            this.f155382e.f155377c.m135185a(c21976l7, nativeAdResponse, this.f155381d.m139214a(c21976l7), new h31(interfaceC22042b));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.m41$b */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC22042b {
        /* JADX INFO: renamed from: a */
        void mo133849a(@NotNull k11 k11Var);

        /* JADX INFO: renamed from: a */
        void mo133850a(@NotNull C22224p3 c22224p3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ m41(Context context, lo1 lo1Var, C21645g3 c21645g3, C22874z4 c22874z4) {
        int i3 = xn0.f161007f;
        Executor executorM142804c = xn0.C22772a.m142805a().m142804c();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, lo1Var, c21645g3, c22874z4, executorM142804c, applicationContext, new l41(context, lo1Var.mo138625b()), new d01(applicationContext, lo1Var, c21645g3, c22874z4, executorM142804c));
    }

    public m41(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull Executor executor, @NotNull Context appContext, @NotNull l41 nativeResponseConverter, @NotNull d01 nativeAdCreationManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(appContext, "appContext");
        Intrinsics.m151744j(nativeResponseConverter, "nativeResponseConverter");
        Intrinsics.m151744j(nativeAdCreationManager, "nativeAdCreationManager");
        this.f155375a = sdkEnvironmentModule;
        this.f155376b = nativeResponseConverter;
        this.f155377c = nativeAdCreationManager;
        adConfiguration.m136547a(p41.f156587c);
    }

    /* JADX INFO: renamed from: a */
    public final void m138802a() {
        this.f155377c.m135184a();
    }

    /* JADX INFO: renamed from: a */
    public final void m138803a(@NotNull C21976l7<String> adResponse, @NotNull InterfaceC22042b responseCreationListener, @NotNull qk1 converterListener) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(responseCreationListener, "responseCreationListener");
        Intrinsics.m151744j(converterListener, "converterListener");
        this.f155376b.m138381a(adResponse, new C22041a(this, adResponse, responseCreationListener, converterListener, new np1(this.f155375a)));
    }
}
