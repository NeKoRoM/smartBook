package com.yandex.mobile.ads.impl;

import android.app.Dialog;
import android.content.Context;
import com.yandex.div.core.view2.Div2View;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xz */
/* JADX INFO: loaded from: classes3.dex */
public final class C22794xz {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22529ty f161152a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22722wz f161153b;

    public C22794xz(@NotNull C22529ty contentCloseListener, @NotNull C22596uz actionHandler, @NotNull C22722wz binder) {
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(actionHandler, "actionHandler");
        Intrinsics.m151744j(binder, "binder");
        this.f161152a = contentCloseListener;
        this.f161153b = binder;
    }

    /* JADX INFO: renamed from: a */
    public final void m142920a(@NotNull Context context, @NotNull C22531tz action) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(action, "action");
        Div2View div2ViewM142593a = this.f161153b.m142593a(context, action);
        Dialog dialog = new Dialog(div2ViewM142593a.getContext(), C21220R.style.MonetizationAdsInternal_FullscreenDialog);
        this.f161152a.m141254a(dialog);
        dialog.setContentView(div2ViewM142593a);
        dialog.show();
    }
}
