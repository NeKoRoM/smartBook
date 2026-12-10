package androidx.compose.foundation.pager;

import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0003\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerDefaults;", "", "<init>", "()V", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "pagerSnapDistance", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "decayAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "snapAnimationSpec", "snapPositionalThreshold", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "a", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/pager/PagerSnapDistance;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;FLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagerDefaults {

    /* JADX INFO: renamed from: a */
    public static final PagerDefaults f9169a = new PagerDefaults();

    /* JADX INFO: renamed from: b */
    public static final int f9170b = 0;

    private PagerDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final TargetedFlingBehavior m6651a(final PagerState pagerState, PagerSnapDistance pagerSnapDistance, DecayAnimationSpec decayAnimationSpec, AnimationSpec animationSpec, final float f3, Composer composer, int i3, int i4) {
        boolean z2 = true;
        if ((i4 & 2) != 0) {
            pagerSnapDistance = PagerSnapDistance.INSTANCE.m6720a(1);
        }
        if ((i4 & 4) != 0) {
            decayAnimationSpec = SplineBasedFloatDecayAnimationSpec_androidKt.m3168b(composer, 0);
        }
        if ((i4 & 8) != 0) {
            animationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, Float.valueOf(VisibilityThresholdsKt.m3746b(IntCompanionObject.f175958a)), 1, null);
        }
        if ((i4 & 16) != 0) {
            f3 = 0.5f;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1559769181, i3, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:301)");
        }
        if (0.0f > f3 || f3 > 1.0f) {
            throw new IllegalArgumentException(("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f3).toString());
        }
        Object obj = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        final LayoutDirection layoutDirection = (LayoutDirection) composer.mo14900C(CompositionLocalsKt.m21165k());
        boolean zMo14935p = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(pagerState)) || (i3 & 6) == 4) | composer.mo14935p(decayAnimationSpec) | composer.mo14935p(animationSpec);
        if ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) <= 32 || !composer.mo14935p(pagerSnapDistance)) && (i3 & 48) != 32) {
            z2 = false;
        }
        boolean zMo14935p2 = zMo14935p | z2 | composer.mo14935p(obj) | composer.mo14935p(layoutDirection);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapFlingBehaviorKt.m4949o(PagerSnapLayoutInfoProviderKt.m4914a(pagerState, pagerSnapDistance, new Function3<Float, Float, Float, Float>() { // from class: androidx.compose.foundation.pager.PagerDefaults$flingBehavior$2$snapLayoutInfoProvider$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final Float m6653b(float f4, float f5, float f6) {
                    return Float.valueOf(PagerSnapLayoutInfoProviderKt.m4917d(pagerState, layoutDirection, f3, f4, f5, f6));
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    return m6653b(((Number) obj2).floatValue(), ((Number) obj3).floatValue(), ((Number) obj4).floatValue());
                }
            }), decayAnimationSpec, animationSpec);
            composer.mo14902E(objMo14909L);
        }
        TargetedFlingBehavior targetedFlingBehavior = (TargetedFlingBehavior) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return targetedFlingBehavior;
    }

    /* JADX INFO: renamed from: b */
    public final NestedScrollConnection m6652b(PagerState pagerState, Orientation orientation, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(877583120, i3, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:350)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14935p(pagerState)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(orientation)) || (i3 & 48) == 32);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new DefaultPagerNestedScrollConnection(pagerState, orientation);
            composer.mo14902E(objMo14909L);
        }
        DefaultPagerNestedScrollConnection defaultPagerNestedScrollConnection = (DefaultPagerNestedScrollConnection) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultPagerNestedScrollConnection;
    }
}
