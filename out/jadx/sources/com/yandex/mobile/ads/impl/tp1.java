package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import com.yandex.mobile.ads.impl.y90;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class tp1<T extends y90<T>> implements c90<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i90<T> f158874a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final x01 f158875b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final in1 f158876c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final m41 f158877d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21645g3 f158878e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final n21 f158879f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final r90 f158880g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private C21976l7<String> f158881h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private k11 f158882i;

    /* JADX INFO: renamed from: j */
    private boolean f158883j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tp1$a */
    /* JADX INFO: loaded from: classes13.dex */
    private final class C22515a implements qk1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21976l7<String> f158884a;

        /* JADX INFO: renamed from: b */
        private final Context f158885b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ tp1<T> f158886c;

        public C22515a(tp1 tp1Var, @NotNull Context context, @NotNull C21976l7<String> adResponse) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(adResponse, "adResponse");
            this.f158886c = tp1Var;
            this.f158884a = adResponse;
            this.f158885b = context.getApplicationContext();
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133847a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            in1 in1Var = ((tp1) this.f158886c).f158876c;
            Context context = this.f158885b;
            Intrinsics.m151743i(context, "context");
            in1Var.m137552a(context, this.f158884a, ((tp1) this.f158886c).f158879f);
            in1 in1Var2 = ((tp1) this.f158886c).f158876c;
            Context context2 = this.f158885b;
            Intrinsics.m151743i(context2, "context");
            in1Var2.m137553a(context2, this.f158884a, (o21) null);
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133848a(@NotNull s11 nativeAdResponse) {
            Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
            o21 o21Var = new o21(this.f158884a, nativeAdResponse, ((tp1) this.f158886c).f158878e);
            in1 in1Var = ((tp1) this.f158886c).f158876c;
            Context context = this.f158885b;
            Intrinsics.m151743i(context, "context");
            in1Var.m137552a(context, this.f158884a, ((tp1) this.f158886c).f158879f);
            in1 in1Var2 = ((tp1) this.f158886c).f158876c;
            Context context2 = this.f158885b;
            Intrinsics.m151743i(context2, "context");
            in1Var2.m137553a(context2, this.f158884a, o21Var);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tp1$b */
    /* JADX INFO: loaded from: classes14.dex */
    private final class C22516b implements m41.InterfaceC22042b {
        public C22516b() {
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133849a(@NotNull k11 nativeAdPrivate) {
            Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
            if (((tp1) tp1.this).f158883j) {
                return;
            }
            ((tp1) tp1.this).f158882i = nativeAdPrivate;
            ((tp1) tp1.this).f158874a.mo134483s();
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133850a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            if (((tp1) tp1.this).f158883j) {
                return;
            }
            ((tp1) tp1.this).f158882i = null;
            ((tp1) tp1.this).f158874a.mo134465b(adRequestError);
        }
    }

    public /* synthetic */ tp1(i90 i90Var, lo1 lo1Var) {
        this(i90Var, lo1Var, new x01());
    }

    public tp1(@NotNull i90<T> screenLoadController, @NotNull lo1 sdkEnvironmentModule, @NotNull x01 infoProvider) {
        Intrinsics.m151744j(screenLoadController, "screenLoadController");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(infoProvider, "infoProvider");
        this.f158874a = screenLoadController;
        this.f158875b = infoProvider;
        Context contextM134474j = screenLoadController.m134474j();
        C21645g3 c21645g3M134469e = screenLoadController.m134469e();
        this.f158878e = c21645g3M134469e;
        this.f158879f = new n21(c21645g3M134469e);
        C22874z4 c22874z4M134472h = screenLoadController.m134472h();
        this.f158876c = new in1(c21645g3M134469e);
        this.f158877d = new m41(contextM134474j, sdkEnvironmentModule, c21645g3M134469e, c22874z4M134472h);
        this.f158880g = new r90(sdkEnvironmentModule);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object mo116354a(@NotNull T contentController, @NotNull Activity activity) {
        Intrinsics.m151744j(contentController, "contentController");
        Intrinsics.m151744j(activity, "activity");
        Result.Companion companion = Result.INSTANCE;
        Object objM150685b = Result.m150685b(ResultKt.m150694a(C21906k6.m137933a()));
        C21976l7<String> c21976l7 = this.f158881h;
        k11 k11Var = this.f158882i;
        if (c21976l7 == null || k11Var == null) {
            return objM150685b;
        }
        Object objM140278a = this.f158880g.m140278a(activity, new C22868z0(new C22868z0.a(c21976l7, this.f158878e, contentController.m137422i()).m143470a(this.f158878e.m136571o()).m143471a(k11Var)));
        this.f158881h = null;
        this.f158882i = null;
        return objM140278a;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116355a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f158883j = true;
        this.f158881h = null;
        this.f158882i = null;
        this.f158877d.m138802a();
        dl0.m135499d(new Object[0]);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116356a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        if (this.f158883j) {
            return;
        }
        this.f158881h = adResponse;
        this.f158877d.m138803a(adResponse, new C22516b(), new C22515a(this, context, adResponse));
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @Nullable
    public final String getAdInfo() {
        return this.f158875b.m142595a(this.f158882i);
    }
}
