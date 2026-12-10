package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.VisibilityThresholdsKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.IntSizeKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a]\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/ui/unit/IntSize;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "finishedListener", "a", "(Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "J", "c", "()J", "InvalidSize", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)Z", "isValid", "animation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class AnimationModifierKt {

    /* JADX INFO: renamed from: a */
    private static final long f4421a = IntSizeKt.m23642a(Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: a */
    public static final Modifier m2788a(Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Function2 function2) {
        return ClipKt.m17132b(modifier).mo2732j0(new SizeAnimationModifierElement(finiteAnimationSpec, Alignment.INSTANCE.m16923o(), function2));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m2789b(Modifier modifier, FiniteAnimationSpec finiteAnimationSpec, Function2 function2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            finiteAnimationSpec = AnimationSpecKt.m3256l(0.0f, 400.0f, IntSize.m23632b(VisibilityThresholdsKt.m3750f(IntSize.INSTANCE)), 1, null);
        }
        if ((i3 & 2) != 0) {
            function2 = null;
        }
        return m2788a(modifier, finiteAnimationSpec, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final long m2790c() {
        return f4421a;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m2791d(long j3) {
        return !IntSize.m23635e(j3, f4421a);
    }
}
