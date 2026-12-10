package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gn */
/* JADX INFO: loaded from: classes10.dex */
public final class ViewOnClickListenerC21681gn implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final x80 f152858a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final g90 f152859b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22269pt f152860c;

    public ViewOnClickListenerC21681gn(@NotNull x80 fullScreenCloseButtonListener, @NotNull g90 fullScreenHtmlWebViewAdapter, @NotNull InterfaceC22269pt debugEventsReporter) {
        Intrinsics.m151744j(fullScreenCloseButtonListener, "fullScreenCloseButtonListener");
        Intrinsics.m151744j(fullScreenHtmlWebViewAdapter, "fullScreenHtmlWebViewAdapter");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        this.f152858a = fullScreenCloseButtonListener;
        this.f152859b = fullScreenHtmlWebViewAdapter;
        this.f152860c = debugEventsReporter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@Nullable View view) {
        this.f152859b.mo136627a();
        this.f152858a.mo135733c();
        this.f152860c.mo139862a(EnumC22209ot.f156457c);
    }
}
