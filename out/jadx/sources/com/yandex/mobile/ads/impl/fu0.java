package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import com.monetization.ads.base.model.MediationData;
import com.monetization.ads.mediation.rewarded.MediatedRewardedAdapter;
import com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class fu0 implements c90<nl1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedRewardedAdapter, MediatedRewardedAdapterListener> f152540a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hu0 f152541b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vl1 f152542c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final mt0 f152543d;

    public fu0(@NotNull i90<nl1> loadController, @NotNull C21976l7<String> adResponse, @NotNull MediationData mediationData) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        C21645g3 c21645g3M134469e = loadController.m134469e();
        rt0 rt0Var = new rt0(c21645g3M134469e);
        mt0 mt0Var = new mt0(c21645g3M134469e, adResponse);
        this.f152543d = mt0Var;
        gu0 gu0Var = new gu0(new ft0(mediationData.m116047c(), rt0Var, mt0Var));
        C22874z4 c22874z4M134472h = loadController.m134472h();
        ka1 ka1Var = new ka1(loadController, mediationData, c22874z4M134472h);
        hu0 hu0Var = new hu0();
        this.f152541b = hu0Var;
        zs0<MediatedRewardedAdapter, MediatedRewardedAdapterListener> zs0Var = new zs0<>(c21645g3M134469e, c22874z4M134472h, hu0Var, mt0Var, gu0Var, ka1Var);
        this.f152540a = zs0Var;
        this.f152542c = new vl1(loadController, zs0Var);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final Object mo116354a(y90 y90Var, Activity activity) {
        Object objM150685b;
        ys0<T> ys0VarM143606a;
        nl1 contentController = (nl1) y90Var;
        Intrinsics.m151744j(contentController, "contentController");
        Intrinsics.m151744j(activity, "activity");
        try {
            Result.Companion companion = Result.INSTANCE;
            MediatedRewardedAdapter mediatedRewardedAdapterM137092a = this.f152541b.m137092a();
            if (mediatedRewardedAdapterM137092a != null) {
                this.f152542c.m142068a(contentController);
                mediatedRewardedAdapterM137092a.showRewardedAd(activity);
            }
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null && (ys0VarM143606a = this.f152540a.m143606a()) != 0) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
            dl0.m135498c(new Object[0]);
            this.f152543d.m138974a(applicationContext, ys0VarM143606a.m143334b(), MapsKt.m151196g(TuplesKt.m150704a("reason", MapsKt.m151196g(TuplesKt.m150704a("exception_in_adapter", thM150688e.toString())))), ((MediatedRewardedAdapter) ys0VarM143606a.m143332a()).getAdapterInfo().getNetworkName());
        }
        return objM150685b;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116355a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f152540a.m143607a(context);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116356a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f152540a.m143610a(context, this.f152542c);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @Nullable
    public final String getAdInfo() {
        return null;
    }
}
