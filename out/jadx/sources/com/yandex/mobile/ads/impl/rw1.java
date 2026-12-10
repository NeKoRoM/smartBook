package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class rw1 implements dm0 {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final View f158104b;

    public rw1(@NotNull aa1 htmlWebView) {
        Intrinsics.m151744j(htmlWebView, "htmlWebView");
        this.f158104b = htmlWebView;
    }

    @Override // com.yandex.mobile.ads.impl.dm0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134789a() {
        boolean zIsHardwareAccelerated = this.f158104b.isHardwareAccelerated();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        return C22666w0.m142272a(new Object[]{Boolean.valueOf(zIsHardwareAccelerated)}, 1, "supports: {inlineVideo: %s}", "format(...)");
    }
}
