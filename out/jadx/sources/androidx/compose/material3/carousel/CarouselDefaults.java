package androidx.compose.material3.carousel;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.AbstractC0655a;
import androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt;
import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider;
import androidx.compose.foundation.pager.PagerDefaults;
import androidx.compose.foundation.pager.PagerSnapDistance;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rR \u0010\u0013\u001a\u00020\u000e8\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u00020\u000e8\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R \u0010\u0016\u001a\u00020\u000e8\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/material3/carousel/CarouselDefaults;", "", "<init>", "()V", "Landroidx/compose/material3/carousel/CarouselState;", "state", "Landroidx/compose/animation/core/AnimationSpec;", "", "snapAnimationSpec", "Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "e", "(Landroidx/compose/material3/carousel/CarouselState;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/gestures/TargetedFlingBehavior;", "Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "()F", "MinSmallItemSize", "MaxSmallItemSize", "a", "AnchorSize", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CarouselDefaults {

    /* JADX INFO: renamed from: a */
    public static final CarouselDefaults f21983a = new CarouselDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float MinSmallItemSize = C1840Dp.m23553h(40);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float MaxSmallItemSize = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float AnchorSize = C1840Dp.m23553h(10);

    private CarouselDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final float m13489a() {
        return AnchorSize;
    }

    /* JADX INFO: renamed from: b */
    public final float m13490b() {
        return MaxSmallItemSize;
    }

    /* JADX INFO: renamed from: c */
    public final float m13491c() {
        return MinSmallItemSize;
    }

    /* JADX INFO: renamed from: d */
    public final TargetedFlingBehavior m13492d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-418415756, i3, -1, "androidx.compose.material3.carousel.CarouselDefaults.noSnapFlingBehavior (Carousel.kt:673)");
        }
        Object objMo14909L = composer.mo14909L();
        if (objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new SnapLayoutInfoProvider() { // from class: androidx.compose.material3.carousel.CarouselDefaults$noSnapFlingBehavior$decayLayoutInfoProvider$1$1
                @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
                /* JADX INFO: renamed from: a */
                public float mo4906a(float velocity) {
                    return 0.0f;
                }

                @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
                /* JADX INFO: renamed from: b */
                public /* synthetic */ float mo4907b(float f3, float f4) {
                    return AbstractC0655a.m4955a(this, f3, f4);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        TargetedFlingBehavior targetedFlingBehaviorM4948n = SnapFlingBehaviorKt.m4948n((CarouselDefaults$noSnapFlingBehavior$decayLayoutInfoProvider$1$1) objMo14909L, composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return targetedFlingBehaviorM4948n;
    }

    /* JADX INFO: renamed from: e */
    public final TargetedFlingBehavior m13493e(CarouselState carouselState, AnimationSpec animationSpec, Composer composer, int i3, int i4) {
        if ((i4 & 2) != 0) {
            animationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, null, 5, null);
        }
        AnimationSpec animationSpec2 = animationSpec;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1701587199, i3, -1, "androidx.compose.material3.carousel.CarouselDefaults.singleAdvanceFlingBehavior (Carousel.kt:611)");
        }
        TargetedFlingBehavior targetedFlingBehaviorM6651a = PagerDefaults.f9169a.m6651a(carouselState.getPagerState(), PagerSnapDistance.INSTANCE.m6720a(1), null, animationSpec2, 0.0f, composer, ((i3 << 6) & 7168) | (PagerDefaults.f9170b << 15), 20);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return targetedFlingBehaviorM6651a;
    }
}
