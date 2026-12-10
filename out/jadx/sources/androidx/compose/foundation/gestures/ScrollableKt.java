package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.p005ui.AbstractC1437c;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.MotionDurationScale;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.pointer.PointerInputChange;
import androidx.compose.p005ui.input.pointer.PointerType;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001(\u001aO\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0017\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\" \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\"\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 \"\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/ScrollableState;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/OverscrollEffect;", "overscrollEffect", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "bringIntoViewSpec", "f", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/gestures/Orientation;Landroidx/compose/foundation/OverscrollEffect;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "Landroidx/compose/ui/geometry/Offset;", "offset", "j", "(Landroidx/compose/foundation/gestures/ScrollingLogic;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "a", "Lkotlin/jvm/functions/Function1;", "CanDragCalculation", "Landroidx/compose/foundation/gestures/ScrollScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/gestures/ScrollScope;", "NoOpScrollScope", "Landroidx/compose/ui/MotionDurationScale;", "c", "Landroidx/compose/ui/MotionDurationScale;", "e", "()Landroidx/compose/ui/MotionDurationScale;", "DefaultScrollMotionDurationScale", "androidx/compose/foundation/gestures/ScrollableKt$UnityDensity$1", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/foundation/gestures/ScrollableKt$UnityDensity$1;", "UnityDensity", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ScrollableKt {

    /* JADX INFO: renamed from: a */
    private static final Function1 f6789a = new Function1<PointerInputChange, Boolean>() { // from class: androidx.compose.foundation.gestures.ScrollableKt$CanDragCalculation$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(PointerInputChange pointerInputChange) {
            return Boolean.valueOf(!PointerType.m19475h(pointerInputChange.getType(), PointerType.INSTANCE.m19480b()));
        }
    };

    /* JADX INFO: renamed from: b */
    private static final ScrollScope f6790b = new ScrollScope() { // from class: androidx.compose.foundation.gestures.ScrollableKt$NoOpScrollScope$1
        @Override // androidx.compose.foundation.gestures.ScrollScope
        /* JADX INFO: renamed from: a */
        public float mo4568a(float pixels) {
            return pixels;
        }
    };

    /* JADX INFO: renamed from: c */
    private static final MotionDurationScale f6791c = new MotionDurationScale() { // from class: androidx.compose.foundation.gestures.ScrollableKt$DefaultScrollMotionDurationScale$1
        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public Object fold(Object obj, Function2 function2) {
            return MotionDurationScale.DefaultImpls.m16968a(this, obj, function2);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext.Element get(CoroutineContext.Key key) {
            return MotionDurationScale.DefaultImpls.m16969b(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element
        public /* synthetic */ CoroutineContext.Key getKey() {
            return AbstractC1437c.m17025a(this);
        }

        @Override // androidx.compose.p005ui.MotionDurationScale
        /* JADX INFO: renamed from: j0 */
        public float mo4053j0() {
            return 1.0f;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext minusKey(CoroutineContext.Key key) {
            return MotionDurationScale.DefaultImpls.m16970c(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public CoroutineContext plus(CoroutineContext coroutineContext) {
            return MotionDurationScale.DefaultImpls.m16971d(this, coroutineContext);
        }
    };

    /* JADX INFO: renamed from: d */
    private static final ScrollableKt$UnityDensity$1 f6792d = new Density() { // from class: androidx.compose.foundation.gestures.ScrollableKt$UnityDensity$1
        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: C1 */
        public float getFontScale() {
            return 1.0f;
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: D1 */
        public /* synthetic */ float mo4383D1(float f3) {
            return AbstractC1841a.m23707g(this, f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: G0 */
        public /* synthetic */ long mo4384G0(long j3) {
            return AbstractC1841a.m23708h(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: H1 */
        public /* synthetic */ int mo4385H1(long j3) {
            return AbstractC1841a.m23701a(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: O0 */
        public /* synthetic */ long mo4386O0(float f3) {
            return AbstractC1842b.m23711b(this, f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: R */
        public /* synthetic */ long mo4388R(long j3) {
            return AbstractC1841a.m23705e(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: S */
        public /* synthetic */ float mo4389S(long j3) {
            return AbstractC1842b.m23710a(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: U */
        public /* synthetic */ long mo4390U(float f3) {
            return AbstractC1841a.m23709i(this, f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: b1 */
        public /* synthetic */ int mo4391b1(float f3) {
            return AbstractC1841a.m23702b(this, f3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: f1 */
        public /* synthetic */ float mo4392f1(long j3) {
            return AbstractC1841a.m23706f(this, j3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        public float getDensity() {
            return 1.0f;
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: w */
        public /* synthetic */ float mo4394w(int i3) {
            return AbstractC1841a.m23704d(this, i3);
        }

        @Override // androidx.compose.p005ui.unit.Density
        /* JADX INFO: renamed from: z0 */
        public /* synthetic */ float mo4395z0(float f3) {
            return AbstractC1841a.m23703c(this, f3);
        }
    };

    /* JADX INFO: renamed from: e */
    public static final MotionDurationScale m4731e() {
        return f6791c;
    }

    /* JADX INFO: renamed from: f */
    public static final Modifier m4732f(Modifier modifier, ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z2, boolean z3, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        return modifier.mo2732j0(new ScrollableElement(scrollableState, orientation, overscrollEffect, z2, z3, flingBehavior, mutableInteractionSource, bringIntoViewSpec));
    }

    /* JADX INFO: renamed from: g */
    public static final Modifier m4733g(Modifier modifier, ScrollableState scrollableState, Orientation orientation, boolean z2, boolean z3, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource) {
        return m4734h(modifier, scrollableState, orientation, null, z2, z3, flingBehavior, mutableInteractionSource, null, 128, null);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Modifier m4734h(Modifier modifier, ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z2, boolean z3, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec, int i3, Object obj) {
        return m4732f(modifier, scrollableState, orientation, overscrollEffect, (i3 & 8) != 0 ? true : z2, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? null : flingBehavior, (i3 & 64) != 0 ? null : mutableInteractionSource, (i3 & 128) != 0 ? null : bringIntoViewSpec);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public static final Object m4736j(ScrollingLogic scrollingLogic, long j3, Continuation continuation) {
        ScrollableKt$semanticsScrollBy$1 scrollableKt$semanticsScrollBy$1;
        Ref.FloatRef floatRef;
        if (continuation instanceof ScrollableKt$semanticsScrollBy$1) {
            scrollableKt$semanticsScrollBy$1 = (ScrollableKt$semanticsScrollBy$1) continuation;
            int i3 = scrollableKt$semanticsScrollBy$1.f6797o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                scrollableKt$semanticsScrollBy$1.f6797o = i3 - Integer.MIN_VALUE;
            } else {
                scrollableKt$semanticsScrollBy$1 = new ScrollableKt$semanticsScrollBy$1(continuation);
            }
        } else {
            scrollableKt$semanticsScrollBy$1 = new ScrollableKt$semanticsScrollBy$1(continuation);
        }
        Object obj = scrollableKt$semanticsScrollBy$1.f6796n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = scrollableKt$semanticsScrollBy$1.f6797o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            floatRef = new Ref.FloatRef();
            MutatePriority mutatePriority = MutatePriority.Default;
            ScrollableKt$semanticsScrollBy$2 scrollableKt$semanticsScrollBy$2 = new ScrollableKt$semanticsScrollBy$2(scrollingLogic, j3, floatRef, null);
            scrollableKt$semanticsScrollBy$1.f6794l = scrollingLogic;
            scrollableKt$semanticsScrollBy$1.f6795m = floatRef;
            scrollableKt$semanticsScrollBy$1.f6797o = 1;
            if (scrollingLogic.m4790v(mutatePriority, scrollableKt$semanticsScrollBy$2, scrollableKt$semanticsScrollBy$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) scrollableKt$semanticsScrollBy$1.f6795m;
            ScrollingLogic scrollingLogic2 = (ScrollingLogic) scrollableKt$semanticsScrollBy$1.f6794l;
            ResultKt.m150695b(obj);
            floatRef = floatRef2;
            scrollingLogic = scrollingLogic2;
        }
        return Offset.m17453d(scrollingLogic.m4782B(floatRef.f175966b));
    }
}
