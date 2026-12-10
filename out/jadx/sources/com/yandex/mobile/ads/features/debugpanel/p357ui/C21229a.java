package com.yandex.mobile.ads.features.debugpanel.p357ui;

import com.yandex.mobile.ads.impl.InterfaceC22211ov;
import com.yandex.mobile.ads.impl.rk0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.mobile.ads.features.debugpanel.ui.a */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class C21229a extends FunctionReferenceImpl implements Function1<InterfaceC22211ov, Unit> {
    C21229a(rk0 rk0Var) {
        super(1, rk0Var, rk0.class, "onAction", "onAction(Lcom/yandex/mobile/ads/features/debugpanel/ui/model/DebugPanelUiAction;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC22211ov p2 = (InterfaceC22211ov) obj;
        Intrinsics.m151744j(p2, "p0");
        ((rk0) this.receiver).m140379a(p2);
        return Unit.f175455a;
    }
}
