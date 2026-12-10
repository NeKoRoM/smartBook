package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "num", "Landroidx/compose/animation/core/ComplexDouble;", "a", "(D)Landroidx/compose/animation/core/ComplexDouble;", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComplexDoubleKt {
    /* JADX INFO: renamed from: a */
    public static final ComplexDouble m3337a(double d3) {
        return d3 < 0.0d ? new ComplexDouble(0.0d, Math.sqrt(Math.abs(d3))) : new ComplexDouble(Math.sqrt(d3), 0.0d);
    }
}
