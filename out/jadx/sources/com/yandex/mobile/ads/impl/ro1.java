package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ro1 implements so1<qo1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f157860a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f157861b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f157862c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private qo1 f157863d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ro1$a */
    /* JADX INFO: loaded from: classes13.dex */
    private final class C22391a implements InterfaceC22512tp {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final qo1 f157864a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final uo1<qo1> f157865b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ro1 f157866c;

        public C22391a(ro1 ro1Var, @NotNull qo1 fullscreenHtmlAd, @NotNull uo1<qo1> creationListener) {
            Intrinsics.m151744j(fullscreenHtmlAd, "fullscreenHtmlAd");
            Intrinsics.m151744j(creationListener, "creationListener");
            this.f157866c = ro1Var;
            this.f157864a = fullscreenHtmlAd;
            this.f157865b = creationListener;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22512tp
        /* JADX INFO: renamed from: a */
        public final void mo140432a() {
            ro1.m140431a(this.f157866c);
            this.f157865b.mo138293a(this.f157864a);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22512tp
        /* JADX INFO: renamed from: a */
        public final void mo140433a(@NotNull C22224p3 adFetchRequestError) {
            Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
            ro1.m140431a(this.f157866c);
            this.f157865b.mo138292a(adFetchRequestError);
        }
    }

    public ro1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f157860a = context;
        this.f157861b = sdkEnvironmentModule;
        this.f157862c = adConfiguration;
    }

    /* JADX INFO: renamed from: a */
    public static final void m140431a(ro1 ro1Var) {
        qo1 qo1Var = ro1Var.f157863d;
        if (qo1Var != null) {
            qo1Var.m140114a((InterfaceC22512tp) null);
        }
        ro1Var.f157863d = null;
    }

    @Override // com.yandex.mobile.ads.impl.so1
    /* JADX INFO: renamed from: a */
    public final void mo139199a() {
        qo1 qo1Var = this.f157863d;
        if (qo1Var != null) {
            qo1Var.m140115d();
        }
        qo1 qo1Var2 = this.f157863d;
        if (qo1Var2 != null) {
            qo1Var2.m140114a((InterfaceC22512tp) null);
        }
        this.f157863d = null;
    }

    @Override // com.yandex.mobile.ads.impl.so1
    /* JADX INFO: renamed from: a */
    public final void mo139200a(@NotNull C21976l7<String> adResponse, @NotNull ms1 sizeInfo, @NotNull String htmlResponse, @NotNull uo1<qo1> creationListener) throws rb2 {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        Intrinsics.m151744j(creationListener, "creationListener");
        Context context = this.f157860a;
        lo1 lo1Var = this.f157861b;
        C21645g3 c21645g3 = this.f157862c;
        C22296q7 c22296q7 = new C22296q7();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        h90 h90Var = new h90(applicationContext, lo1Var, c21645g3, adResponse, c22296q7);
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext2, "getApplicationContext(...)");
        qo1 qo1Var = new qo1(context, lo1Var, c21645g3, adResponse, htmlResponse, c22296q7, h90Var, new k90(applicationContext2, c21645g3, adResponse, c22296q7), new x80(), new vc0(), new r90(lo1Var, lo1Var.mo138625b(), new q90(lo1Var.mo138627d())));
        this.f157863d = qo1Var;
        qo1Var.m140114a(new C22391a(this, qo1Var, creationListener));
        qo1Var.m140119h();
    }
}
