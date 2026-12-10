package com.arkivanov.decompose.extensions.compose.stack.animation;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "factor", "minAlpha", "a", "(FF)F", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class FadeKt {
    /* JADX INFO: renamed from: a */
    public static final float m54724a(float f3, float f4) {
        return RangesKt.m151911l(1.0f - (Math.abs(f3) * (1.0f - f4)), 0.0f, 1.0f);
    }
}
