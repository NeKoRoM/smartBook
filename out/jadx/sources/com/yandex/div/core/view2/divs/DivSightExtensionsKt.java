package com.yandex.div.core.view2.divs;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div2.DivDisappearAction;
import com.yandex.div2.DivSightAction;
import com.yandex.div2.DivVisibilityAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\"\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m150671d2 = {"Lcom/yandex/div2/DivSightAction;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "(Lcom/yandex/div2/DivSightAction;)Lcom/yandex/div/json/expressions/Expression;", IronSourceConstants.EVENTS_DURATION, "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivSightExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final Expression m121817a(DivSightAction divSightAction) {
        Intrinsics.m151744j(divSightAction, "<this>");
        if (divSightAction instanceof DivVisibilityAction) {
            return ((DivVisibilityAction) divSightAction).visibilityDuration;
        }
        if (divSightAction instanceof DivDisappearAction) {
            return ((DivDisappearAction) divSightAction).disappearDuration;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("Trying to get duration field for unsupported DivSightAction class");
        }
        return Expression.INSTANCE.m124188a(0L);
    }
}
