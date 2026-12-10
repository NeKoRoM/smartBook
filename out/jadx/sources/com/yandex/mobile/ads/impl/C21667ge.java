package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ge */
/* JADX INFO: loaded from: classes7.dex */
public final class C21667ge {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final l90 f152760a;

    /* JADX INFO: renamed from: b */
    private final Context f152761b;

    public C21667ge(@NotNull Context context, @Nullable l90 l90Var) {
        Intrinsics.m151744j(context, "context");
        this.f152760a = l90Var;
        this.f152761b = context.getApplicationContext();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21598fe m136675a(@NotNull C22826yd appOpenAdContentController) {
        Intrinsics.m151744j(appOpenAdContentController, "appOpenAdContentController");
        Context appContext = this.f152761b;
        Intrinsics.m151743i(appContext, "appContext");
        return new C21598fe(appContext, appOpenAdContentController, new ig1(this.f152760a), new vo0(appContext), new ro0());
    }
}
