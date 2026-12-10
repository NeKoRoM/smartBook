package com.monetization.ads.mediation.appopenad;

import android.app.Activity;
import android.content.Context;
import com.yandex.mobile.ads.impl.C21976l7;
import com.yandex.mobile.ads.impl.c90;
import com.yandex.mobile.ads.impl.dl0;
import com.yandex.mobile.ads.impl.mt0;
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

/* JADX INFO: renamed from: com.monetization.ads.mediation.appopenad.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C17669b<T extends y90<T>> implements c90<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedAppOpenAdAdapter, MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener> f127713a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C17670c f127714b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C17668a<T> f127715c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final mt0 f127716d;

    public C17669b(@NotNull zs0<MediatedAppOpenAdAdapter, MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener> mediatedAdController, @NotNull C17670c mediatedAppOpenAdLoader, @NotNull C17668a<T> mediatedAppOpenAdAdapterListener, @NotNull mt0 mediatedAdapterReporter) {
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        Intrinsics.m151744j(mediatedAppOpenAdLoader, "mediatedAppOpenAdLoader");
        Intrinsics.m151744j(mediatedAppOpenAdAdapterListener, "mediatedAppOpenAdAdapterListener");
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        this.f127713a = mediatedAdController;
        this.f127714b = mediatedAppOpenAdLoader;
        this.f127715c = mediatedAppOpenAdAdapterListener;
        this.f127716d = mediatedAdapterReporter;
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
            MediatedAppOpenAdAdapter mediatedAppOpenAdAdapterM116357a = this.f127714b.m116357a();
            if (mediatedAppOpenAdAdapterM116357a != null) {
                this.f127715c.m116353a(contentController);
                mediatedAppOpenAdAdapterM116357a.showAppOpenAd(activity);
            }
            objM150685b = Result.m150685b(Unit.f175455a);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM150685b = Result.m150685b(ResultKt.m150694a(th));
        }
        Throwable thM150688e = Result.m150688e(objM150685b);
        if (thM150688e != null && (ys0VarM143606a = this.f127713a.m143606a()) != 0) {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
            dl0.m135498c(new Object[0]);
            this.f127716d.m138974a(applicationContext, ys0VarM143606a.m143334b(), MapsKt.m151196g(TuplesKt.m150704a("reason", MapsKt.m151196g(TuplesKt.m150704a("exception_in_adapter", thM150688e.toString())))), ((MediatedAppOpenAdAdapter) ys0VarM143606a.m143332a()).getAdapterInfo().getNetworkName());
        }
        return objM150685b;
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116355a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f127713a.m143607a(context);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    /* JADX INFO: renamed from: a */
    public final void mo116356a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f127713a.m143610a(context, this.f127715c);
    }

    @Override // com.yandex.mobile.ads.impl.c90
    @Nullable
    public final String getAdInfo() {
        return null;
    }
}
