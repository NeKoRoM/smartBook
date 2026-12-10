package com.yandex.mobile.ads.impl;

import android.app.Dialog;
import android.content.Context;
import android.view.ViewGroup;
import android.view.Window;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ka */
/* JADX INFO: loaded from: classes9.dex */
public final class C21916ka {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f154558a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21721ha f154559b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21851ja f154560c;

    public C21916ka(@NotNull Context context, @NotNull C22233pa adtuneWebView, @NotNull C21721ha adtuneContainerCreator, @NotNull C21851ja adtuneControlsConfigurator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adtuneWebView, "adtuneWebView");
        Intrinsics.m151744j(adtuneContainerCreator, "adtuneContainerCreator");
        Intrinsics.m151744j(adtuneControlsConfigurator, "adtuneControlsConfigurator");
        this.f154558a = context;
        this.f154559b = adtuneContainerCreator;
        this.f154560c = adtuneControlsConfigurator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Dialog m138107a() {
        Dialog dialog = new Dialog(this.f154558a, C21220R.style.MonetizationAdsInternal_BottomAdtuneDialog);
        ViewGroup viewGroupM136931a = this.f154559b.m136931a();
        this.f154560c.m137717a(viewGroupM136931a, dialog);
        dialog.setContentView(viewGroupM136931a);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        return dialog;
    }
}
