package com.yandex.div.internal.widget.indicator.forms;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.widget.indicator.IndicatorParams;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;", TtmlNode.TAG_STYLE, "Lcom/yandex/div/internal/widget/indicator/forms/SingleIndicatorDrawer;", "a", "(Lcom/yandex/div/internal/widget/indicator/IndicatorParams$Style;)Lcom/yandex/div/internal/widget/indicator/forms/SingleIndicatorDrawer;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SingleIndicatorDrawerKt {
    /* JADX INFO: renamed from: a */
    public static final SingleIndicatorDrawer m123863a(IndicatorParams.Style style) {
        Intrinsics.m151744j(style, "style");
        IndicatorParams.Shape activeShape = style.getActiveShape();
        if (activeShape instanceof IndicatorParams.Shape.RoundedRect) {
            return new RoundedRect(style);
        }
        if (activeShape instanceof IndicatorParams.Shape.Circle) {
            return new Circle(style);
        }
        throw new NoWhenBranchMatchedException();
    }
}
