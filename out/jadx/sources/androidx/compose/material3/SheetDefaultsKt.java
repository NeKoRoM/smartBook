package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aB\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m150671d2 = {"Landroidx/compose/material3/SheetState;", "sheetState", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "velocity", "", "onFling", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "a", "(Landroidx/compose/material3/SheetState;Landroidx/compose/foundation/gestures/Orientation;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "skipPartiallyExpanded", "Landroidx/compose/material3/SheetValue;", "confirmValueChange", "initialValue", "skipHiddenState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/material3/SheetValue;ZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SheetState;", "Landroidx/compose/ui/unit/Dp;", "F", "DragHandleVerticalPadding", "Landroidx/compose/animation/core/AnimationSpec;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/AnimationSpec;", "BottomSheetAnimationSpec", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SheetDefaultsKt {

    /* JADX INFO: renamed from: a */
    private static final float f20171a = C1840Dp.m23553h(22);

    /* JADX INFO: renamed from: b */
    private static final AnimationSpec f20172b = AnimationSpecKt.m3258n(300, 0, EasingKt.m3362d(), 2, null);

    /* JADX INFO: renamed from: a */
    public static final NestedScrollConnection m12691a(final SheetState sheetState, final Orientation orientation, final Function1 function1) {
        return new NestedScrollConnection() { // from class: androidx.compose.material3.SheetDefaultsKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1
            /* JADX INFO: renamed from: a */
            private final float m12695a(long j3) {
                return orientation == Orientation.Horizontal ? Offset.m17462m(j3) : Offset.m17463n(j3);
            }

            /* JADX INFO: renamed from: b */
            private final long m12696b(float f3) {
                Orientation orientation2 = orientation;
                float f4 = orientation2 == Orientation.Horizontal ? f3 : 0.0f;
                if (orientation2 != Orientation.Vertical) {
                    f3 = 0.0f;
                }
                return OffsetKt.m17475a(f4, f3);
            }

            /* JADX INFO: renamed from: c */
            private final float m12697c(long j3) {
                return orientation == Orientation.Horizontal ? Velocity.m23691h(j3) : Velocity.m23692i(j3);
            }

            @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: B1 */
            public long mo4740B1(long available, int source) {
                float fM12695a = m12695a(available);
                return (fM12695a >= 0.0f || !NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b())) ? Offset.INSTANCE.m17474c() : m12696b(sheetState.getAnchoredDraggableState().m13684n(fM12695a));
            }

            @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: D0 */
            public Object mo4741D0(long j3, Continuation continuation) {
                float fM12697c = m12697c(j3);
                float fM12713n = sheetState.m12713n();
                float fMo13773d = sheetState.getAnchoredDraggableState().m13685o().mo13773d();
                if (fM12697c >= 0.0f || fM12713n <= fMo13773d) {
                    j3 = Velocity.INSTANCE.m23699a();
                } else {
                    function1.invoke(Boxing.m151436d(fM12697c));
                }
                return Velocity.m23685b(j3);
            }

            @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: Q */
            public Object mo4742Q(long j3, long j4, Continuation continuation) {
                function1.invoke(Boxing.m151436d(m12697c(j4)));
                return Velocity.m23685b(j4);
            }

            @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
            /* JADX INFO: renamed from: f0 */
            public long mo4744f0(long consumed, long available, int source) {
                return NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) ? m12696b(sheetState.getAnchoredDraggableState().m13684n(m12695a(available))) : Offset.INSTANCE.m17474c();
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static final SheetState m12694d(boolean z2, Function1 function1, SheetValue sheetValue, boolean z3, Composer composer, int i3, int i4) {
        boolean z4 = true;
        final boolean z5 = (i4 & 1) != 0 ? false : z2;
        final Function1 function2 = (i4 & 2) != 0 ? new Function1<SheetValue, Boolean>() { // from class: androidx.compose.material3.SheetDefaultsKt$rememberSheetState$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(SheetValue sheetValue2) {
                return Boolean.TRUE;
            }
        } : function1;
        final SheetValue sheetValue2 = (i4 & 4) != 0 ? SheetValue.Hidden : sheetValue;
        final boolean z6 = (i4 & 8) != 0 ? false : z3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1032784200, i3, -1, "androidx.compose.material3.rememberSheetState (SheetDefaults.kt:407)");
        }
        final Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        Object[] objArr = {Boolean.valueOf(z5), function2, Boolean.valueOf(z6)};
        Saver saverM12717a = SheetState.INSTANCE.m12717a(z5, function2, density, z6);
        boolean zMo14935p = ((((i3 & 14) ^ 6) > 4 && composer.mo14938s(z5)) || (i3 & 6) == 4) | composer.mo14935p(density) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(sheetValue2)) || (i3 & 384) == 256) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14935p(function2)) || (i3 & 48) == 32);
        if ((((i3 & 7168) ^ 3072) <= 2048 || !composer.mo14938s(z6)) && (i3 & 3072) != 2048) {
            z4 = false;
        }
        boolean z7 = zMo14935p | z4;
        Object objMo14909L = composer.mo14909L();
        if (z7 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<SheetState>() { // from class: androidx.compose.material3.SheetDefaultsKt$rememberSheetState$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final SheetState invoke() {
                    return new SheetState(z5, density, sheetValue2, function2, z6);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        SheetState sheetState = (SheetState) RememberSaveableKt.m16555e(objArr, saverM12717a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return sheetState;
    }
}
