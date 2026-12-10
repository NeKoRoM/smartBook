package androidx.compose.animation;

import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/animation/FlingCalculator;", "", "", "friction", "Landroidx/compose/ui/unit/Density;", "density", "<init>", "(FLandroidx/compose/ui/unit/Density;)V", "a", "(Landroidx/compose/ui/unit/Density;)F", "velocity", "", "e", "(F)D", "", "c", "(F)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)F", "Landroidx/compose/animation/FlingCalculator$FlingInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(F)Landroidx/compose/animation/FlingCalculator$FlingInfo;", "F", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "magicPhysicalCoefficient", "FlingInfo", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FlingCalculator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final float friction;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Density density;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float magicPhysicalCoefficient;

    /* JADX INFO: loaded from: classes5.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/animation/FlingCalculator$FlingInfo;", "", "", "initialVelocity", "distance", "", IronSourceConstants.EVENTS_DURATION, "<init>", "(FFJ)V", "time", "a", "(J)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getInitialVelocity", "()F", "getDistance", "c", "J", "getDuration", "()J", "animation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final /* data */ class FlingInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final float initialVelocity;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final float distance;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final long duration;

        public FlingInfo(float f3, float f4, long j3) {
            this.initialVelocity = f3;
            this.distance = f4;
            this.duration = j3;
        }

        /* JADX INFO: renamed from: a */
        public final float m2948a(long time) {
            long j3 = this.duration;
            return this.distance * Math.signum(this.initialVelocity) * AndroidFlingSpline.f4215a.m2673b(j3 > 0 ? time / j3 : 1.0f).getDistanceCoefficient();
        }

        /* JADX INFO: renamed from: b */
        public final float m2949b(long time) {
            long j3 = this.duration;
            return (((AndroidFlingSpline.f4215a.m2673b(j3 > 0 ? time / j3 : 1.0f).getVelocityCoefficient() * Math.signum(this.initialVelocity)) * this.distance) / this.duration) * 1000.0f;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlingInfo)) {
                return false;
            }
            FlingInfo flingInfo = (FlingInfo) other;
            return Float.compare(this.initialVelocity, flingInfo.initialVelocity) == 0 && Float.compare(this.distance, flingInfo.distance) == 0 && this.duration == flingInfo.duration;
        }

        public int hashCode() {
            return (((Float.floatToIntBits(this.initialVelocity) * 31) + Float.floatToIntBits(this.distance)) * 31) + AbstractC3742q.m42684a(this.duration);
        }

        public String toString() {
            return "FlingInfo(initialVelocity=" + this.initialVelocity + ", distance=" + this.distance + ", duration=" + this.duration + ')';
        }
    }

    public FlingCalculator(float f3, Density density) {
        this.friction = f3;
        this.density = density;
        this.magicPhysicalCoefficient = m2943a(density);
    }

    /* JADX INFO: renamed from: a */
    private final float m2943a(Density density) {
        return FlingCalculatorKt.m2952c(0.84f, density.getDensity());
    }

    /* JADX INFO: renamed from: e */
    private final double m2944e(float velocity) {
        return AndroidFlingSpline.f4215a.m2672a(velocity, this.friction * this.magicPhysicalCoefficient);
    }

    /* JADX INFO: renamed from: b */
    public final float m2945b(float velocity) {
        return (float) (((double) (this.friction * this.magicPhysicalCoefficient)) * Math.exp((((double) FlingCalculatorKt.f4579a) / (((double) FlingCalculatorKt.f4579a) - 1.0d)) * m2944e(velocity)));
    }

    /* JADX INFO: renamed from: c */
    public final long m2946c(float velocity) {
        return (long) (Math.exp(m2944e(velocity) / (((double) FlingCalculatorKt.f4579a) - 1.0d)) * 1000.0d);
    }

    /* JADX INFO: renamed from: d */
    public final FlingInfo m2947d(float velocity) {
        double dM2944e = m2944e(velocity);
        double d3 = ((double) FlingCalculatorKt.f4579a) - 1.0d;
        return new FlingInfo(velocity, (float) (((double) (this.friction * this.magicPhysicalCoefficient)) * Math.exp((((double) FlingCalculatorKt.f4579a) / d3) * dM2944e)), (long) (Math.exp(dM2944e / d3) * 1000.0d));
    }
}
