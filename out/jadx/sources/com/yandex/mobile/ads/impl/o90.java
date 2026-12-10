package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.webkit.WebSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@SuppressLint({"ViewConstructor"})
public final class o90 extends sc0 {

    /* JADX INFO: renamed from: n */
    @NotNull
    private final tb2 f156216n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o90(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration) {
        super(context, adResponse, adConfiguration);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f156216n = new tb2(this);
    }

    @Override // com.yandex.mobile.ads.impl.aa1
    /* JADX INFO: renamed from: a */
    protected final void mo133882a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        super.mo133882a(context);
        WebSettings settings = getSettings();
        Intrinsics.m151743i(settings, "getSettings(...)");
        settings.setDatabasePath(getContext().getDatabasePath("com.monetization.ads.db").getAbsolutePath());
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setCacheMode(-1);
    }

    @Override // com.yandex.mobile.ads.impl.sc0
    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: a */
    protected final void mo139388a(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        addJavascriptInterface(m140682b(context), "AdPerformActionsJSI");
    }

    @Override // com.yandex.mobile.ads.impl.aa1
    /* JADX INFO: renamed from: h */
    public final void mo133888h() {
        this.f156216n.m141043a(m140685k());
    }
}
