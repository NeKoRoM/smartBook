package com.yandex.div.core.view2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/core/view2/Div2View;", "scope", "", "actionLogId", "Lcom/yandex/div/core/view2/CompositeLogId;", "a", "(Lcom/yandex/div/core/view2/Div2View;Ljava/lang/String;)Lcom/yandex/div/core/view2/CompositeLogId;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class CompositeLogIdKt {
    /* JADX INFO: renamed from: a */
    public static final CompositeLogId m120951a(Div2View scope, String actionLogId) {
        Intrinsics.m151744j(scope, "scope");
        Intrinsics.m151744j(actionLogId, "actionLogId");
        String strM119933a = scope.getDataTag().m119933a();
        Intrinsics.m151743i(strM119933a, "scope.dataTag.id");
        return new CompositeLogId(strM119933a, scope.getLogId(), actionLogId);
    }
}
