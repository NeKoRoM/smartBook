package com.yandex.mobile.ads.impl;

import com.yandex.div.core.DivActionHandler;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAction;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class gr1 extends DivActionHandler {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22136nm f152905a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C22345qz f152906b;

    public gr1() {
        this(0);
    }

    public /* synthetic */ gr1(int i3) {
        this(new C22136nm());
    }

    public gr1(@NotNull C22136nm clickConnectorAggregator) {
        Intrinsics.m151744j(clickConnectorAggregator, "clickConnectorAggregator");
        this.f152905a = clickConnectorAggregator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22077mm m136793a(int i3) {
        C22077mm c22077mm = (C22077mm) this.f152905a.m139192a().get(Integer.valueOf(i3));
        if (c22077mm != null) {
            return c22077mm;
        }
        C22077mm c22077mm2 = new C22077mm();
        this.f152905a.m139193a(i3, c22077mm2);
        return c22077mm2;
    }

    /* JADX INFO: renamed from: a */
    public final void m136794a(@Nullable C22345qz c22345qz) {
        C22345qz c22345qz2 = this.f152906b;
        if (c22345qz2 != null) {
            c22345qz2.m140205a(null);
        }
        if (c22345qz != null) {
            c22345qz.m140205a(this.f152905a);
        }
        this.f152906b = c22345qz;
    }

    @Override // com.yandex.div.core.DivActionHandler
    public final boolean handleAction(@NotNull DivAction action, @NotNull DivViewFacade view, @NotNull ExpressionResolver expressionResolver) {
        C22345qz c22345qz;
        Intrinsics.m151744j(action, "action");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        return super.handleAction(action, view, expressionResolver) || ((c22345qz = this.f152906b) != null && c22345qz.handleAction(action, view, expressionResolver));
    }
}
