package ru.yoomoney.sdk.kassa.payments.p472ui;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m150671d2 = {"getViewHeight", "", "Landroid/view/View;", "library_metricaRealRelease"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ViewExtensionsKt {
    public static final int getViewHeight(@NotNull View view) {
        Intrinsics.m151744j(view, "<this>");
        Context context = view.getContext();
        Intrinsics.m151743i(context, "context");
        view.measure(View.MeasureSpec.makeMeasureSpec(ContextExtensionsKt.getScreenWidth(context), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        Context context2 = view.getContext();
        Intrinsics.m151743i(context2, "context");
        return RangesKt.m151907h(measuredHeight, ContextExtensionsKt.getScreenHeight(context2));
    }
}
