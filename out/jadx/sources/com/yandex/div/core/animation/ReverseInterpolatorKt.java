package com.yandex.div.core.animation;

import android.view.animation.Interpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroid/view/animation/Interpolator;", "a", "(Landroid/view/animation/Interpolator;)Landroid/view/animation/Interpolator;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ReverseInterpolatorKt {
    /* JADX INFO: renamed from: a */
    public static final Interpolator m120138a(Interpolator interpolator) {
        Intrinsics.m151744j(interpolator, "<this>");
        return new ReverseInterpolator(interpolator);
    }
}
