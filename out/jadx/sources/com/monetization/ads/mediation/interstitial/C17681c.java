package com.monetization.ads.mediation.interstitial;

import android.app.Activity;
import android.content.Context;
import com.monetization.ads.base.model.MediationData;
import com.yandex.mobile.ads.impl.C21645g3;
import com.yandex.mobile.ads.impl.C21976l7;
import com.yandex.mobile.ads.impl.C22874z4;
import com.yandex.mobile.ads.impl.c90;
import com.yandex.mobile.ads.impl.dl0;
import com.yandex.mobile.ads.impl.ft0;
import com.yandex.mobile.ads.impl.i90;
import com.yandex.mobile.ads.impl.ka1;
import com.yandex.mobile.ads.impl.mt0;
import com.yandex.mobile.ads.impl.rt0;
import com.yandex.mobile.ads.impl.vt0;
import com.yandex.mobile.ads.impl.y90;
import com.yandex.mobile.ads.impl.ys0;
import com.yandex.mobile.ads.impl.zs0;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.mediation.interstitial.c */
/* JADX INFO: loaded from: classes9.dex */
public final class C17681c<T extends y90<T>> implements c90<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> f127759a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C17680b f127760b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C17679a<T> f127761c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final mt0 f127762d;

    public C17681c(@NotNull i90<T> loadController, @NotNull C21976l7<String> adResponse, @NotNull MediationData mediationData) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        C21645g3 c21645g3M134469e = loadController.m134469e();
        rt0 rt0Var = new rt0(c21645g3M134469e);
        mt0 mt0Var = new mt0(c21645g3M134469e, adResponse);
        this.f127762d = mt0Var;
        vt0 vt0Var = new vt0(new ft0(mediationData.m116047c(), rt0Var, mt0Var));
        C22874z4 c22874z4M134472h = loadController.m134472h();
        ka1 ka1Var = new ka1(loadController, mediationData, c22874z4M134472h);
        C17680b c17680b = new C17680b();
        this.f127760b = c17680b;
        zs0<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> zs0Var = new zs0<>(c21645g3M134469e, c22874z4M134472h, c17680b, mt0Var, vt0Var, ka1Var);
        this.f127759a = zs0Var;
        this.f127761c = new C17679a<>(loadController, zs0Var);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Object mo116354a(@NotNull T contentController, @NotNull Activity activity) {
        Object objM150685b;
        ys0<T> ys0VarM143606a;
        Intrinsics.m151744j(contentController, "contentController");
        Intrinsics.m151744j(activity, "activity");
        try {
            Result.Companion companion = Result.INSTANCE;
            MediatedInterstitialAdapter mediatedInterstitialAdapterM116375a = this.f127760b.m116375a();
            if (mediatedInterstitialAdapterM116375a != null) {
                this.f127761c.m116374a(contentController);
                mediatedInterstitialAdapterM116375a.showInterstitial(activity);
            }
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null && (ys0VarM143606a = this.f127759a.m143606a()) != 0) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
            dl0.m135498c(new Object[0]);
            this.f127762d.m138974a(applicationContext, ys0VarM143606a.m143334b(), MapsKt.m151196g(TuplesKt.m150704a("reason", MapsKt.m151196g(TuplesKt.m150704a("exception_in_adapter", thM150688e.toString())))), ((MediatedInterstitialAdapter) ys0VarM143606a.m143332a()).getAdapterInfo().getNetworkName());
        }
        return objM150685b;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116355a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f127759a.m143607a(context);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116356a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f127759a.m143610a(context, this.f127761c);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @Nullable
    public final String getAdInfo() {
        return null;
    }
}
