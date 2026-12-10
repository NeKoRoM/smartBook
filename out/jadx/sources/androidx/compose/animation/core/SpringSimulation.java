package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0005R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\u0016\u0010\u001e\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0016\u0010 \u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R*\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013\"\u0004\b\u001c\u0010\u0005R$\u0010#\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u001f\u0010\u0005\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m150671d2 = {"Landroidx/compose/animation/core/SpringSimulation;", "", "", "finalPosition", "<init>", "(F)V", "", "c", "()V", "lastDisplacement", "lastVelocity", "", "timeElapsed", "Landroidx/compose/animation/core/Motion;", "g", "(FFJ)J", "a", "F", "getFinalPosition", "()F", "e", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "D", "naturalFreq", "", "Z", "initialized", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "gammaPlus", "gammaMinus", "f", "dampedFreq", "value", "dampingRatio", "stiffness", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SpringSimulation {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private float finalPosition;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private double gammaPlus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private double gammaMinus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private double dampedFreq;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private double naturalFreq = Math.sqrt(50.0d);

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private float dampingRatio = 1.0f;

    public SpringSimulation(float f3) {
        this.finalPosition = f3;
    }

    /* JADX INFO: renamed from: c */
    private final void m3513c() {
        if (this.initialized) {
            return;
        }
        if (this.finalPosition == SpringSimulationKt.m3521b()) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        float f3 = this.dampingRatio;
        double d3 = ((double) f3) * ((double) f3);
        if (f3 > 1.0f) {
            double d4 = this.naturalFreq;
            double d5 = d3 - ((double) 1);
            this.gammaPlus = (((double) (-f3)) * d4) + (d4 * Math.sqrt(d5));
            double d6 = -this.dampingRatio;
            double d7 = this.naturalFreq;
            this.gammaMinus = (d6 * d7) - (d7 * Math.sqrt(d5));
        } else if (f3 >= 0.0f && f3 < 1.0f) {
            this.dampedFreq = this.naturalFreq * Math.sqrt(((double) 1) - d3);
        }
        this.initialized = true;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getDampingRatio() {
        return this.dampingRatio;
    }

    /* JADX INFO: renamed from: b */
    public final float m3515b() {
        double d3 = this.naturalFreq;
        return (float) (d3 * d3);
    }

    /* JADX INFO: renamed from: d */
    public final void m3516d(float f3) {
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.dampingRatio = f3;
        this.initialized = false;
    }

    /* JADX INFO: renamed from: e */
    public final void m3517e(float f3) {
        this.finalPosition = f3;
    }

    /* JADX INFO: renamed from: f */
    public final void m3518f(float f3) {
        if (m3515b() <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.naturalFreq = Math.sqrt(f3);
        this.initialized = false;
    }

    /* JADX INFO: renamed from: g */
    public final long m3519g(float lastDisplacement, float lastVelocity, long timeElapsed) {
        double dCos;
        double dExp;
        m3513c();
        float f3 = lastDisplacement - this.finalPosition;
        double d3 = timeElapsed / 1000.0d;
        float f4 = this.dampingRatio;
        if (f4 > 1.0f) {
            double d4 = f3;
            double d5 = this.gammaMinus;
            double d6 = lastVelocity;
            double d7 = this.gammaPlus;
            double d8 = d4 - (((d5 * d4) - d6) / (d5 - d7));
            double d9 = ((d4 * d5) - d6) / (d5 - d7);
            dExp = (Math.exp(d5 * d3) * d8) + (Math.exp(this.gammaPlus * d3) * d9);
            double d10 = this.gammaMinus;
            double dExp2 = d8 * d10 * Math.exp(d10 * d3);
            double d11 = this.gammaPlus;
            dCos = dExp2 + (d9 * d11 * Math.exp(d11 * d3));
        } else if (f4 == 1.0f) {
            double d12 = this.naturalFreq;
            double d13 = f3;
            double d14 = ((double) lastVelocity) + (d12 * d13);
            double d15 = d13 + (d14 * d3);
            double dExp3 = Math.exp((-d12) * d3) * d15;
            double dExp4 = d15 * Math.exp((-this.naturalFreq) * d3);
            double d16 = this.naturalFreq;
            dCos = (dExp4 * (-d16)) + (d14 * Math.exp((-d16) * d3));
            dExp = dExp3;
        } else {
            double d17 = ((double) 1) / this.dampedFreq;
            double d18 = this.naturalFreq;
            double d19 = f3;
            double d20 = d17 * ((((double) f4) * d18 * d19) + ((double) lastVelocity));
            double dExp5 = Math.exp(((double) (-f4)) * d18 * d3) * ((Math.cos(this.dampedFreq * d3) * d19) + (Math.sin(this.dampedFreq * d3) * d20));
            double d21 = this.naturalFreq;
            float f5 = this.dampingRatio;
            double d22 = (-d21) * dExp5 * ((double) f5);
            double dExp6 = Math.exp(((double) (-f5)) * d21 * d3);
            double d23 = this.dampedFreq;
            double dSin = (-d23) * d19 * Math.sin(d23 * d3);
            double d24 = this.dampedFreq;
            dCos = d22 + (dExp6 * (dSin + (d20 * d24 * Math.cos(d24 * d3))));
            dExp = dExp5;
        }
        return SpringSimulationKt.m3520a((float) (dExp + ((double) this.finalPosition)), (float) dCos);
    }
}
