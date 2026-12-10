package androidx.compose.animation;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\b\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"", "friction", "density", "c", "(FF)F", "a", "F", "DecelerationRate", "animation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FlingCalculatorKt {

    /* JADX INFO: renamed from: a */
    private static final float f4579a = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final float m2952c(float f3, float f4) {
        return f4 * 386.0878f * 160.0f * f3;
    }
}
