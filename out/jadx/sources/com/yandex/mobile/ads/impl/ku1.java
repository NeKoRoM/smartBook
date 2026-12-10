package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ku1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final mu1 f154791a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final n12 f154792b;

    @JvmOverloads
    public ku1(@NotNull mu1 socialAdInfo, @NotNull n12 urlViewerLauncher) {
        Intrinsics.m151744j(socialAdInfo, "socialAdInfo");
        Intrinsics.m151744j(urlViewerLauncher, "urlViewerLauncher");
        this.f154791a = socialAdInfo;
        this.f154792b = urlViewerLauncher;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View v2) {
        Intrinsics.m151744j(v2, "v");
        Context context = v2.getContext();
        String strM138989a = this.f154791a.m138989a();
        n12 n12Var = this.f154792b;
        Intrinsics.m151741g(context);
        n12Var.m139011a(context, strM138989a);
    }
}
