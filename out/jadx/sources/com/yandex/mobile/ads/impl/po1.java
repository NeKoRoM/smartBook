package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import com.yandex.mobile.ads.impl.y90;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class po1<T extends y90<T>> implements c90<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i90<T> f156809a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final in1 f156810b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final to1<qo1> f156811c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private qo1 f156812d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.po1$a */
    /* JADX INFO: loaded from: classes14.dex */
    public final class C22259a implements uo1<qo1> {
        public C22259a() {
        }

        @Override // com.yandex.mobile.ads.impl.uo1
        /* JADX INFO: renamed from: a */
        public final void mo138292a(@NotNull C22224p3 adFetchRequestError) {
            Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
            ((po1) po1.this).f156809a.mo134465b(adFetchRequestError);
        }

        @Override // com.yandex.mobile.ads.impl.uo1
        /* JADX INFO: renamed from: a */
        public final void mo138293a(qo1 qo1Var) {
            qo1 ad = qo1Var;
            Intrinsics.m151744j(ad, "ad");
            ((po1) po1.this).f156812d = ad;
            ((po1) po1.this).f156809a.mo134483s();
        }
    }

    public /* synthetic */ po1(i90 i90Var, lo1 lo1Var) {
        C21645g3 c21645g3M134469e = i90Var.m134469e();
        t90 t90Var = new t90();
        ro1 ro1Var = new ro1(i90Var.m134474j(), lo1Var, c21645g3M134469e);
        this(i90Var, lo1Var, c21645g3M134469e, t90Var, ro1Var, new in1(c21645g3M134469e), new to1(c21645g3M134469e, t90Var, ro1Var));
    }

    @JvmOverloads
    public po1(@NotNull i90<T> loadController, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull t90 fullscreenAdSizeValidator, @NotNull ro1 fullscreenHtmlAdCreateController, @NotNull in1 sdkAdapterReporter, @NotNull to1<qo1> htmlAdCreationHandler) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(fullscreenAdSizeValidator, "fullscreenAdSizeValidator");
        Intrinsics.m151744j(fullscreenHtmlAdCreateController, "fullscreenHtmlAdCreateController");
        Intrinsics.m151744j(sdkAdapterReporter, "sdkAdapterReporter");
        Intrinsics.m151744j(htmlAdCreationHandler, "htmlAdCreationHandler");
        this.f156809a = loadController;
        this.f156810b = sdkAdapterReporter;
        this.f156811c = htmlAdCreationHandler;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object mo116354a(@NotNull T contentController, @NotNull Activity activity) {
        Intrinsics.m151744j(contentController, "contentController");
        Intrinsics.m151744j(activity, "activity");
        Result.Companion companion = Result.INSTANCE;
        Object objM150685b = Result.m150685b(ResultKt.m150694a(C21906k6.m137933a()));
        qo1 qo1Var = this.f156812d;
        if (qo1Var == null) {
            return objM150685b;
        }
        Object objM140111a = qo1Var.m140111a(activity, contentController.m137422i());
        this.f156812d = null;
        return objM140111a;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116355a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        dl0.m135499d(new Object[0]);
        this.f156811c.m141138a();
        qo1 qo1Var = this.f156812d;
        if (qo1Var != null) {
            qo1Var.m140115d();
        }
        this.f156812d = null;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116356a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f156810b.m137552a(context, adResponse, (n21) null);
        this.f156810b.m137551a(context, adResponse);
        this.f156811c.m141139a(context, adResponse, new C22259a());
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @Nullable
    public final String getAdInfo() {
        qo1 qo1Var = this.f156812d;
        if (qo1Var != null) {
            return qo1Var.m140116e();
        }
        return null;
    }
}
