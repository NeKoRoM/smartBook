package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cs */
/* JADX INFO: loaded from: classes14.dex */
public final class C21427cs {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static C21368bs m135057a(@NotNull Context context, @NotNull View roundView, @Nullable AttributeSet attributeSet, int i3) {
        float f3;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(roundView, "view");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C21220R.styleable.MonetizationAdsInternalRoundImageView, i3, 0);
            Intrinsics.m151743i(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C21220R.styleable.f149548xe4619fe7, 0);
            typedArrayObtainStyledAttributes.recycle();
            f3 = dimensionPixelSize;
        } else {
            f3 = 0.0f;
        }
        Intrinsics.m151744j(roundView, "roundView");
        return new C21368bs(roundView, f3, f3, f3, f3);
    }
}
