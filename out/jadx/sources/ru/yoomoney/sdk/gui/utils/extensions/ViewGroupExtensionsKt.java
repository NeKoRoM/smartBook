package ru.yoomoney.sdk.gui.utils.extensions;

import android.view.ViewGroup;
import android.view.WindowInsets;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Landroid/view/ViewGroup;", "Landroid/view/WindowInsets;", "insets", "a", "(Landroid/view/ViewGroup;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ViewGroupExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final WindowInsets m166280a(ViewGroup viewGroup, WindowInsets insets) {
        Intrinsics.m151744j(viewGroup, "<this>");
        Intrinsics.m151744j(insets, "insets");
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            viewGroup.getChildAt(i3).dispatchApplyWindowInsets(insets);
        }
        return insets;
    }
}
