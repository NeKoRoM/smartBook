package androidx.compose.foundation.layout;

import androidx.compose.animation.core.FloatDecayAnimationSpec;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/foundation/layout/SplineBasedFloatDecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(Landroidx/compose/ui/unit/Density;)V", "", "velocity", "", "g", "(F)D", "f", "(F)F", "initialValue", "initialVelocity", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FF)F", "", "playTimeNanos", "e", "(JFF)F", "c", "(FF)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "F", "magicPhysicalCoefficient", "()F", "absVelocityThreshold", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class SplineBasedFloatDecayAnimationSpec implements FloatDecayAnimationSpec {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float magicPhysicalCoefficient;

    public SplineBasedFloatDecayAnimationSpec(Density density) {
        this.magicPhysicalCoefficient = density.getDensity() * 386.0878f * 160.0f * 0.84f;
    }

    /* JADX INFO: renamed from: g */
    private final double m5504g(float velocity) {
        return AndroidFlingSpline.f7223a.m5005a(velocity, WindowInsetsConnection_androidKt.f7794a * this.magicPhysicalCoefficient);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: a */
    public float getAbsVelocityThreshold() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: b */
    public float mo3163b(long playTimeNanos, float initialValue, float initialVelocity) {
        long jMo3164c = mo3164c(0.0f, initialVelocity);
        return ((AndroidFlingSpline.FlingResult.m5010d(AndroidFlingSpline.f7223a.m5006b(jMo3164c > 0 ? playTimeNanos / jMo3164c : 1.0f)) * m5505f(initialVelocity)) / jMo3164c) * 1.0E9f;
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: c */
    public long mo3164c(float initialValue, float initialVelocity) {
        return (long) (Math.exp(m5504g(initialVelocity) / WindowInsetsConnection_androidKt.f7796c) * 1.0E9d);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: d */
    public float mo3165d(float initialValue, float initialVelocity) {
        return initialValue + m5505f(initialVelocity);
    }

    @Override // androidx.compose.animation.core.FloatDecayAnimationSpec
    /* JADX INFO: renamed from: e */
    public float mo3166e(long playTimeNanos, float initialValue, float initialVelocity) {
        long jMo3164c = mo3164c(0.0f, initialVelocity);
        return initialValue + (m5505f(initialVelocity) * AndroidFlingSpline.FlingResult.m5009c(AndroidFlingSpline.f7223a.m5006b(jMo3164c > 0 ? playTimeNanos / jMo3164c : 1.0f)));
    }

    /* JADX INFO: renamed from: f */
    public final float m5505f(float velocity) {
        return ((float) (((double) (WindowInsetsConnection_androidKt.f7794a * this.magicPhysicalCoefficient)) * Math.exp((WindowInsetsConnection_androidKt.f7795b / WindowInsetsConnection_androidKt.f7796c) * m5504g(velocity)))) * Math.signum(velocity);
    }
}
