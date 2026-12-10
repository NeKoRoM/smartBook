package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import androidx.compose.p005ui.layout.AbstractC1626d;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.unit.AbstractC1841a;
import androidx.compose.p005ui.unit.AbstractC1842b;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000c\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0005*\u0001-\u001a1\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\n\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\u000e\u001a\u00020\r*\u00020\u0006H\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\r*\u00020\u0006H\u0080@¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u0012*\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aQ\u0010!\u001a\u00020\r*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00022\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u001d\u0010 \u001a\u0019\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\u001d¢\u0006\u0002\b\u001fH\u0082@¢\u0006\u0004\b!\u0010\"\"\u001a\u0010'\u001a\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&\"\u001a\u0010,\u001a\u00020\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, m150671d2 = {"", "initialPage", "", "initialPageOffsetFraction", "Lkotlin/Function0;", "pageCount", "Landroidx/compose/foundation/pager/PagerState;", "l", "(IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/pager/PagerState;", "currentPage", "currentPageOffsetFraction", "a", "(IFLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/PagerState;", "", "f", "(Landroidx/compose/foundation/pager/PagerState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "Landroidx/compose/foundation/pager/PagerLayoutInfo;", "", "h", "(Landroidx/compose/foundation/pager/PagerLayoutInfo;I)J", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "i", "(Landroidx/compose/foundation/pager/PagerMeasureResult;I)J", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "targetPage", "targetPageOffsetToSnappedPosition", "Landroidx/compose/animation/core/AnimationSpec;", "animationSpec", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/ExtensionFunctionType;", "updateTargetPage", "e", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;IFLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/Dp;", "F", "j", "()F", "DefaultPositionThreshold", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/pager/PagerMeasureResult;", CampaignEx.JSON_KEY_AD_K, "()Landroidx/compose/foundation/pager/PagerMeasureResult;", "EmptyLayoutInfo", "androidx/compose/foundation/pager/PagerStateKt$UnitDensity$1", "c", "Landroidx/compose/foundation/pager/PagerStateKt$UnitDensity$1;", "UnitDensity", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagerStateKt {

    /* JADX INFO: renamed from: a */
    private static final float f9368a = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: b */
    private static final PagerMeasureResult f9369b = new PagerMeasureResult(CollectionsKt.m151042n(), 0, 0, 0, Orientation.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, SnapPosition.Start.f7162a, new MeasureResult() { // from class: androidx.compose.foundation.pager.PagerStateKt$EmptyLayoutInfo$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Map alignmentLines = MapsKt.m151206k();

        @Override // androidx.compose.p005ui.layout.MeasureResult
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        public int getWidth() {
            return this.width;
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        /* JADX INFO: renamed from: n, reason: from getter */
        public Map getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        /* JADX INFO: renamed from: o */
        public /* synthetic */ Function1 getRulers() {
            return AbstractC1626d.m19870a(this);
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        /* JADX INFO: renamed from: p */
        public void mo5798p() {
        }
    }, false, null, null, CoroutineScopeKt.m158407a(EmptyCoroutineContext.f175698b), 393216, null);

    /* JADX INFO: renamed from: c */
    private static final PagerStateKt$UnitDensity$1 f9370c = new Density() { // from class: androidx.compose.foundation.pager.PagerStateKt$UnitDensity$1

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float density = 1.0f;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float fontScale = 1.0f;

        @Override // androidx.compose.p005ui.unit.FontScaling
        /* JADX INFO: renamed from: C1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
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
            return this.density;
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

    /* JADX INFO: renamed from: a */
    public static final PagerState m6783a(int i3, float f3, Function0 function0) {
        return new DefaultPagerState(i3, f3, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Object m6787e(LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i3, float f3, AnimationSpec animationSpec, Function2 function2, Continuation continuation) {
        Object objMo5740e = lazyLayoutAnimateScrollScope.mo5740e(new PagerStateKt$animateScrollToPage$2(function2, i3, lazyLayoutAnimateScrollScope, f3, animationSpec, null), continuation);
        return objMo5740e == IntrinsicsKt.m151432f() ? objMo5740e : Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m6788f(PagerState pagerState, Continuation continuation) {
        Object objM6741m;
        return (pagerState.m6772u() + 1 >= pagerState.mo6622E() || (objM6741m = PagerState.m6741m(pagerState, pagerState.m6772u() + 1, 0.0f, null, continuation, 6, null)) != IntrinsicsKt.m151432f()) ? Unit.f175455a : objM6741m;
    }

    /* JADX INFO: renamed from: g */
    public static final Object m6789g(PagerState pagerState, Continuation continuation) {
        Object objM6741m;
        return (pagerState.m6772u() + (-1) < 0 || (objM6741m = PagerState.m6741m(pagerState, pagerState.m6772u() + (-1), 0.0f, null, continuation, 6, null)) != IntrinsicsKt.m151432f()) ? Unit.f175455a : objM6741m;
    }

    /* JADX INFO: renamed from: h */
    public static final long m6790h(PagerLayoutInfo pagerLayoutInfo, int i3) {
        long jMo6670M = (((long) i3) * ((long) (pagerLayoutInfo.getPageSpacing() + pagerLayoutInfo.getPageSize()))) + ((long) pagerLayoutInfo.mo6674c()) + ((long) pagerLayoutInfo.getAfterContentPadding());
        int iM23637g = pagerLayoutInfo.getOrientation() == Orientation.Horizontal ? IntSize.m23637g(pagerLayoutInfo.mo6672a()) : IntSize.m23636f(pagerLayoutInfo.mo6672a());
        return RangesKt.m151904e(jMo6670M - ((long) (iM23637g - RangesKt.m151912m(pagerLayoutInfo.getSnapPosition().mo4952a(iM23637g, pagerLayoutInfo.getPageSize(), pagerLayoutInfo.mo6674c(), pagerLayoutInfo.getAfterContentPadding(), i3 - 1, i3), 0, iM23637g))), 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final long m6791i(PagerMeasureResult pagerMeasureResult, int i3) {
        int iM23637g = pagerMeasureResult.getOrientation() == Orientation.Horizontal ? IntSize.m23637g(pagerMeasureResult.mo6672a()) : IntSize.m23636f(pagerMeasureResult.mo6672a());
        return RangesKt.m151912m(pagerMeasureResult.getSnapPosition().mo4952a(iM23637g, pagerMeasureResult.getPageSize(), pagerMeasureResult.mo6674c(), pagerMeasureResult.getAfterContentPadding(), 0, i3), 0, iM23637g);
    }

    /* JADX INFO: renamed from: j */
    public static final float m6792j() {
        return f9368a;
    }

    /* JADX INFO: renamed from: k */
    public static final PagerMeasureResult m6793k() {
        return f9369b;
    }

    /* JADX INFO: renamed from: l */
    public static final PagerState m6794l(final int i3, final float f3, final Function0 function0, Composer composer, int i4, int i5) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            f3 = 0.0f;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1210768637, i4, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:86)");
        }
        Object[] objArr = new Object[0];
        Saver saverM6624a = DefaultPagerState.INSTANCE.m6624a();
        boolean z2 = ((((i4 & 14) ^ 6) > 4 && composer.mo14940u(i3)) || (i4 & 6) == 4) | ((((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14939t(f3)) || (i4 & 48) == 32) | ((((i4 & 896) ^ 384) > 256 && composer.mo14935p(function0)) || (i4 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<DefaultPagerState>() { // from class: androidx.compose.foundation.pager.PagerStateKt$rememberPagerState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DefaultPagerState invoke() {
                    return new DefaultPagerState(i3, f3, function0);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        DefaultPagerState defaultPagerState = (DefaultPagerState) RememberSaveableKt.m16555e(objArr, saverM6624a, null, (Function0) objMo14909L, composer, 0, 4);
        defaultPagerState.getPageCountState().setValue(function0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultPagerState;
    }
}
