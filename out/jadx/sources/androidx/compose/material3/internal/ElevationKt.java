package androidx.compose.material3.internal;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.p005ui.unit.C1840Dp;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aA\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/unit/Dp;", "target", "Landroidx/compose/foundation/interaction/Interaction;", "from", "to", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/Animatable;FLandroidx/compose/foundation/interaction/Interaction;Landroidx/compose/foundation/interaction/Interaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/Easing;", "a", "Landroidx/compose/animation/core/Easing;", "OutgoingSpecEasing", "Landroidx/compose/animation/core/TweenSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/TweenSpec;", "DefaultIncomingSpec", "c", "DefaultOutgoingSpec", "HoveredOutgoingSpec", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ElevationKt {

    /* JADX INFO: renamed from: a */
    private static final Easing f22408a;

    /* JADX INFO: renamed from: b */
    private static final TweenSpec f22409b;

    /* JADX INFO: renamed from: c */
    private static final TweenSpec f22410c;

    /* JADX INFO: renamed from: d */
    private static final TweenSpec f22411d;

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        f22408a = cubicBezierEasing;
        f22409b = new TweenSpec(120, 0, EasingKt.m3362d(), 2, null);
        int i3 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i4 = 0;
        f22410c = new TweenSpec(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED, i4, cubicBezierEasing, i3, defaultConstructorMarker);
        f22411d = new TweenSpec(120, i4, cubicBezierEasing, i3, defaultConstructorMarker);
    }

    /* JADX INFO: renamed from: d */
    public static final Object m13796d(Animatable animatable, float f3, Interaction interaction, Interaction interaction2, Continuation continuation) {
        AnimationSpec animationSpecM13792b;
        if (interaction2 != null) {
            animationSpecM13792b = ElevationDefaults.f22407a.m13791a(interaction2);
        } else {
            animationSpecM13792b = interaction != null ? ElevationDefaults.f22407a.m13792b(interaction) : null;
        }
        AnimationSpec animationSpec = animationSpecM13792b;
        if (animationSpec != null) {
            Object objM3181f = Animatable.m3181f(animatable, C1840Dp.m23551d(f3), animationSpec, null, null, continuation, 12, null);
            return objM3181f == IntrinsicsKt.m151432f() ? objM3181f : Unit.f175455a;
        }
        Object objM3196t = animatable.m3196t(C1840Dp.m23551d(f3), continuation);
        return objM3196t == IntrinsicsKt.m151432f() ? objM3196t : Unit.f175455a;
    }
}
