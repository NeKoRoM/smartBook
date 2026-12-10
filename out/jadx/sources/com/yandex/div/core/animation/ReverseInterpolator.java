package com.yandex.div.core.animation;

import android.view.animation.Interpolator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/animation/ReverseInterpolator;", "Landroid/view/animation/Interpolator;", "base", "<init>", "(Landroid/view/animation/Interpolator;)V", "", "input", "getInterpolation", "(F)F", "a", "Landroid/view/animation/Interpolator;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ReverseInterpolator implements Interpolator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Interpolator base;

    public ReverseInterpolator(Interpolator base) {
        Intrinsics.m151744j(base, "base");
        this.base = base;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float input) {
        return 1.0f - this.base.getInterpolation(1.0f - input);
    }
}
