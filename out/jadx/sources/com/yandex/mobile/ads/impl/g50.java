package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public class g50 extends AbstractC21342bi<String> {

    /* JADX INFO: renamed from: w */
    @Nullable
    private final p60 f152686w;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g50(Context context, C21645g3 c21645g3, C22874z4 c22874z4, p60 p60Var) {
        this(context, c21645g3, c22874z4, p60Var, xn0.C22772a.m142805a().m142804c(), wn0.m142469a());
        int i3 = xn0.f161007f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected g50(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @Nullable p60 p60Var, @NotNull Executor executor, @NotNull CoroutineScope coroutineScope) {
        super(context, adLoadingPhasesManager, adConfiguration, executor, coroutineScope);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        this.f152686w = p60Var;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final AbstractC22839yh<String> mo133673a(@NotNull String url, @NotNull String query) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(query, "query");
        Context contextM134474j = m134474j();
        C21645g3 c21645g3M134469e = m134469e();
        p60 p60Var = this.f152686w;
        yq1.f161531a.getClass();
        return new d50(contextM134474j, c21645g3M134469e, url, query, this, p60Var, yq1.C22855a.m143313a(contextM134474j), new mc0(), new C21251a7());
    }
}
