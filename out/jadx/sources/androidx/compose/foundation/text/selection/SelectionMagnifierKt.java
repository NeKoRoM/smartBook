package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aJ\u0010\t\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$²\u0006\f\u0010\u0007\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "Landroidx/compose/ui/geometry/Offset;", "magnifierCenter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animatedCenter", "platformMagnifier", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "targetCalculation", "Landroidx/compose/runtime/State;", "h", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "Landroidx/compose/animation/core/AnimationVector2D;", "a", "Landroidx/compose/animation/core/AnimationVector2D;", "UnspecifiedAnimationVector2D", "Landroidx/compose/animation/core/TwoWayConverter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/TwoWayConverter;", "g", "()Landroidx/compose/animation/core/TwoWayConverter;", "UnspecifiedSafeOffsetVectorConverter", "c", "J", "f", "()J", "OffsetDisplacementThreshold", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/animation/core/SpringSpec;", "e", "()Landroidx/compose/animation/core/SpringSpec;", "MagnifierSpringSpec", "targetValue", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SelectionMagnifierKt {

    /* JADX INFO: renamed from: a */
    private static final AnimationVector2D f11724a = new AnimationVector2D(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b */
    private static final TwoWayConverter f11725b = VectorConvertersKt.m3688a(new Function1<Offset, AnimationVector2D>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$1
        /* JADX INFO: renamed from: b */
        public final AnimationVector2D m8777b(long j3) {
            return OffsetKt.m17477c(j3) ? new AnimationVector2D(Offset.m17462m(j3), Offset.m17463n(j3)) : SelectionMagnifierKt.f11724a;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m8777b(((Offset) obj).getPackedValue());
        }
    }, new Function1<AnimationVector2D, Offset>() { // from class: androidx.compose.foundation.text.selection.SelectionMagnifierKt$UnspecifiedSafeOffsetVectorConverter$2
        /* JADX INFO: renamed from: b */
        public final long m8778b(AnimationVector2D animationVector2D) {
            return OffsetKt.m17475a(animationVector2D.getV1(), animationVector2D.getV2());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Offset.m17453d(m8778b((AnimationVector2D) obj));
        }
    });

    /* JADX INFO: renamed from: c */
    private static final long f11726c;

    /* JADX INFO: renamed from: d */
    private static final SpringSpec f11727d;

    static {
        long jM17475a = OffsetKt.m17475a(0.01f, 0.01f);
        f11726c = jM17475a;
        f11727d = new SpringSpec(0.0f, 0.0f, Offset.m17453d(jM17475a), 3, null);
    }

    /* JADX INFO: renamed from: d */
    public static final Modifier m8771d(Modifier modifier, Function0 function0, Function1 function1) {
        return ComposedModifierKt.m16932c(modifier, null, new SelectionMagnifierKt$animatedSelectionMagnifier$1(function0, function1), 1, null);
    }

    /* JADX INFO: renamed from: e */
    public static final SpringSpec m8772e() {
        return f11727d;
    }

    /* JADX INFO: renamed from: f */
    public static final long m8773f() {
        return f11726c;
    }

    /* JADX INFO: renamed from: g */
    public static final TwoWayConverter m8774g() {
        return f11725b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final State m8775h(Function0 function0, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1589795249, i3, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:76)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = SnapshotStateKt.m15822e(function0);
            composer.mo14902E(objMo14909L);
        }
        State state = (State) objMo14909L;
        Object objMo14909L2 = composer.mo14909L();
        if (objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new Animatable(Offset.m17453d(m8776i(state)), f11725b, Offset.m17453d(f11726c), null, 8, null);
            composer.mo14902E(objMo14909L2);
        }
        Animatable animatable = (Animatable) objMo14909L2;
        Unit unit = Unit.f175455a;
        boolean zMo14911N = composer.mo14911N(animatable);
        Object objMo14909L3 = composer.mo14909L();
        if (zMo14911N || objMo14909L3 == companion.m14946a()) {
            objMo14909L3 = new SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1(state, animatable, null);
            composer.mo14902E(objMo14909L3);
        }
        EffectsKt.m15220e(unit, (Function2) objMo14909L3, composer, 6);
        State stateM3188g = animatable.m3188g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3188g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final long m8776i(State state) {
        return ((Offset) state.getValue()).getPackedValue();
    }
}
