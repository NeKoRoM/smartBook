package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class tb2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final aa1 f158736a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final js1 f158737b;

    public tb2(@NotNull aa1 parentHtmlWebView) {
        Intrinsics.m151744j(parentHtmlWebView, "parentHtmlWebView");
        this.f158736a = parentHtmlWebView;
        this.f158737b = new js1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141041a(tb2 this$0, Map trackingParameters) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(trackingParameters, "$trackingParameters");
        this$0.f158736a.setVisibility(0);
        dl0.m135499d(new Object[0]);
        zc0 zc0VarMo133889i = this$0.f158736a.mo133889i();
        if (zc0VarMo133889i != null) {
            zc0VarMo133889i.mo136923a(this$0.f158736a, trackingParameters);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141043a(@NotNull final Map<String, String> trackingParameters) {
        Intrinsics.m151744j(trackingParameters, "trackingParameters");
        this.f158737b.m137831a(new Runnable() { // from class: com.yandex.mobile.ads.impl.lt2
            @Override // java.lang.Runnable
            public final void run() {
                tb2.m141041a(this.f155230b, trackingParameters);
            }
        });
    }
}
