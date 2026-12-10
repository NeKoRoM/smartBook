package ru.yoomoney.sdk.gui.widget.tooltip;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\bJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/tooltip/TooltipOnboardingActionView;", "Lru/yoomoney/sdk/gui/widget/tooltip/TooltipDefaultView;", "Landroid/view/View$OnClickListener;", "value", "", "m", "(Landroid/view/View$OnClickListener;)V", "l", "Companion", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TooltipOnboardingActionView extends TooltipDefaultView {
    /* JADX INFO: renamed from: m */
    public final void m166542m(View.OnClickListener value) {
        Intrinsics.m151744j(value, "value");
        getContainerView().setOnClickListener(value);
    }
}
