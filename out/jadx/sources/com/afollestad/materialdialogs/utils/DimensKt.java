package com.afollestad.materialdialogs.utils;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroid/view/View;", "", "value", "", "a", "(Landroid/view/View;I)F", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DimensKt {
    /* JADX INFO: renamed from: a */
    public static final float m43529a(View dp, int i3) {
        Intrinsics.m151745k(dp, "$this$dp");
        Resources resources = dp.getResources();
        Intrinsics.m151740f(resources, "resources");
        return TypedValue.applyDimension(1, i3, resources.getDisplayMetrics());
    }
}
