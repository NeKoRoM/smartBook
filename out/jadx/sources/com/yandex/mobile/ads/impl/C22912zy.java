package com.yandex.mobile.ads.impl;

import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.view2.Div2View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zy */
/* JADX INFO: loaded from: classes3.dex */
public final class C22912zy {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final gr1 m143646a(@NotNull Div2View div2View) {
        Intrinsics.m151744j(div2View, "<this>");
        DivActionHandler actionHandler = div2View.getActionHandler();
        gr1 gr1Var = actionHandler instanceof gr1 ? (gr1) actionHandler : null;
        if (gr1Var == null) {
            gr1Var = new gr1(0);
        }
        div2View.setActionHandler(gr1Var);
        return gr1Var;
    }
}
