package androidx.compose.animation.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00012\b\b\u0003\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u000b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroidx/compose/animation/core/DecayAnimationSpec;", "", "initialValue", "initialVelocity", "a", "(Landroidx/compose/animation/core/DecayAnimationSpec;FF)F", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "frictionMultiplier", "absVelocityThreshold", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FF)Landroidx/compose/animation/core/DecayAnimationSpec;", "Landroidx/compose/animation/core/FloatDecayAnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/FloatDecayAnimationSpec;)Landroidx/compose/animation/core/DecayAnimationSpec;", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DecayAnimationSpecKt {
    /* JADX INFO: renamed from: a */
    public static final float m3341a(DecayAnimationSpec decayAnimationSpec, float f3, float f4) {
        return ((AnimationVector1D) decayAnimationSpec.mo3340a(VectorConvertersKt.m3696i(FloatCompanionObject.f175956a)).mo3726d(AnimationVectorsKt.m3296a(f3), AnimationVectorsKt.m3296a(f4))).getValue();
    }

    /* JADX INFO: renamed from: b */
    public static final DecayAnimationSpec m3342b(float f3, float f4) {
        return m3344d(new FloatExponentialDecaySpec(f3, f4));
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ DecayAnimationSpec m3343c(float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = 1.0f;
        }
        if ((i3 & 2) != 0) {
            f4 = 0.1f;
        }
        return m3342b(f3, f4);
    }

    /* JADX INFO: renamed from: d */
    public static final DecayAnimationSpec m3344d(FloatDecayAnimationSpec floatDecayAnimationSpec) {
        return new DecayAnimationSpecImpl(floatDecayAnimationSpec);
    }
}
