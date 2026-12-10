package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.widget.PopupMenu;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ju1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f154309a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final uz0 f154310b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final k01 f154311c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final g41 f154312d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ou1 f154313e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final hf0 f154314f;

    public ju1(@NotNull C21645g3 adConfiguration, @NotNull uz0 clickReporterCreator, @NotNull k01 nativeAdEventController, @NotNull a21 nativeAdViewAdapter, @NotNull g41 nativeOpenUrlHandlerCreator, @NotNull ou1 socialMenuCreator) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(clickReporterCreator, "clickReporterCreator");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(nativeOpenUrlHandlerCreator, "nativeOpenUrlHandlerCreator");
        Intrinsics.m151744j(socialMenuCreator, "socialMenuCreator");
        this.f154309a = adConfiguration;
        this.f154310b = clickReporterCreator;
        this.f154311c = nativeAdEventController;
        this.f154312d = nativeOpenUrlHandlerCreator;
        this.f154313e = socialMenuCreator;
        this.f154314f = nativeAdViewAdapter.m133696d();
    }

    /* JADX INFO: renamed from: a */
    public final void m137853a(@NotNull View view, @NotNull au1 action) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        List<du1> listM134099c = action.m134099c();
        if (listM134099c.isEmpty()) {
            return;
        }
        PopupMenu popupMenuM139542a = this.f154313e.m139542a(view, this.f154314f, listM134099c);
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        popupMenuM139542a.setOnMenuItemClickListener(new iu1(new qz1(new C22428s8(context, this.f154309a)), this.f154310b, listM134099c, this.f154311c, this.f154312d));
        popupMenuM139542a.show();
    }
}
