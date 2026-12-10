package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class up1 implements c90<nl1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i90<nl1> f159468a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final x01 f159469b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final in1 f159470c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final m41 f159471d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21645g3 f159472e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final n21 f159473f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final r90 f159474g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private C21976l7<String> f159475h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private k11 f159476i;

    /* JADX INFO: renamed from: j */
    private boolean f159477j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.up1$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class C22575a implements qk1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21976l7<String> f159478a;

        /* JADX INFO: renamed from: b */
        private final Context f159479b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ up1 f159480c;

        public C22575a(up1 up1Var, @NotNull Context context, @NotNull C21976l7<String> adResponse) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(adResponse, "adResponse");
            this.f159480c = up1Var;
            this.f159478a = adResponse;
            this.f159479b = context.getApplicationContext();
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133847a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            in1 in1Var = this.f159480c.f159470c;
            Context context = this.f159479b;
            Intrinsics.m151743i(context, "context");
            in1Var.m137552a(context, this.f159478a, this.f159480c.f159473f);
            in1 in1Var2 = this.f159480c.f159470c;
            Context context2 = this.f159479b;
            Intrinsics.m151743i(context2, "context");
            in1Var2.m137553a(context2, this.f159478a, (o21) null);
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133848a(@NotNull s11 nativeAdResponse) {
            Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
            o21 o21Var = new o21(this.f159478a, nativeAdResponse, this.f159480c.f159472e);
            in1 in1Var = this.f159480c.f159470c;
            Context context = this.f159479b;
            Intrinsics.m151743i(context, "context");
            in1Var.m137552a(context, this.f159478a, this.f159480c.f159473f);
            in1 in1Var2 = this.f159480c.f159470c;
            Context context2 = this.f159479b;
            Intrinsics.m151743i(context2, "context");
            in1Var2.m137553a(context2, this.f159478a, o21Var);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.up1$b */
    private final class C22576b implements m41.InterfaceC22042b {
        public C22576b() {
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133849a(@NotNull k11 nativeAdPrivate) {
            Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
            if (up1.this.f159477j) {
                return;
            }
            up1.this.f159476i = nativeAdPrivate;
            up1.this.f159468a.mo134483s();
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133850a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            if (up1.this.f159477j) {
                return;
            }
            up1.this.f159476i = null;
            up1.this.f159468a.mo134465b(adRequestError);
        }
    }

    public up1(@NotNull i90<nl1> rewardedAdLoadController, @NotNull lo1 sdkEnvironmentModule, @NotNull x01 infoProvider) {
        Intrinsics.m151744j(rewardedAdLoadController, "rewardedAdLoadController");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(infoProvider, "infoProvider");
        this.f159468a = rewardedAdLoadController;
        this.f159469b = infoProvider;
        Context contextM134474j = rewardedAdLoadController.m134474j();
        C21645g3 c21645g3M134469e = rewardedAdLoadController.m134469e();
        this.f159472e = c21645g3M134469e;
        this.f159473f = new n21(c21645g3M134469e);
        C22874z4 c22874z4M134472h = rewardedAdLoadController.m134472h();
        this.f159470c = new in1(c21645g3M134469e);
        this.f159471d = new m41(contextM134474j, sdkEnvironmentModule, c21645g3M134469e, c22874z4M134472h);
        this.f159474g = new r90(sdkEnvironmentModule);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final Object mo116354a(y90 y90Var, Activity activity) {
        nl1 contentController = (nl1) y90Var;
        Intrinsics.m151744j(contentController, "contentController");
        Intrinsics.m151744j(activity, "activity");
        Result.Companion companion = Result.INSTANCE;
        Object objM150685b = Result.m150685b(ResultKt.m150694a(C21906k6.m137933a()));
        C21976l7<String> c21976l7 = this.f159475h;
        k11 k11Var = this.f159476i;
        if (c21976l7 == null || k11Var == null) {
            return objM150685b;
        }
        Object objM140278a = this.f159474g.m140278a(activity, new C22868z0(new C22868z0.a(c21976l7, this.f159472e, contentController.m137422i()).m143470a(this.f159472e.m136571o()).m143471a(k11Var)));
        this.f159475h = null;
        this.f159476i = null;
        return objM140278a;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116355a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f159477j = true;
        this.f159475h = null;
        this.f159476i = null;
        this.f159471d.m138802a();
        dl0.m135499d(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116356a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        if (this.f159477j) {
            return;
        }
        this.f159475h = adResponse;
        this.f159471d.m138803a(adResponse, new C22576b(), new C22575a(this, context, adResponse));
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @Nullable
    public final String getAdInfo() {
        return this.f159469b.m142595a(this.f159476i);
    }
}
