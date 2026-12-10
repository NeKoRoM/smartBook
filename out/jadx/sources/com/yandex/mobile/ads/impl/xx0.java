package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class xx0 extends w82<vx0, fq0> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx0(@NotNull vx0 mraidWebView) {
        super(mraidWebView);
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo136782a(C22061me asset, z82 viewConfigurator, fq0 fq0Var) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        vx0 vx0VarM142356b = m142356b();
        if (vx0VarM142356b == null) {
            return;
        }
        viewConfigurator.mo135729a(vx0VarM142356b, asset);
        viewConfigurator.mo135730a((C22061me<?>) asset, new hx0(vx0VarM142356b));
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, fq0 fq0Var) {
        vx0 mraidWebView = (vx0) view;
        fq0 media = fq0Var;
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
        Intrinsics.m151744j(media, "media");
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, fq0 fq0Var) {
        vx0 mraidWebView = (vx0) view;
        fq0 media = fq0Var;
        Intrinsics.m151744j(mraidWebView, "mraidWebView");
        Intrinsics.m151744j(media, "media");
        String strM136273b = media.m136273b();
        if (strM136273b != null && strM136273b.length() > 0) {
            mraidWebView.setAspectRatio(media.m136272a());
            mraidWebView.m142263c(strM136273b);
        }
    }
}
