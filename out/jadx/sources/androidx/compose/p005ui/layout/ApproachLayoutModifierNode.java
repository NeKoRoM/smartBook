package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.node.LayoutModifierNode;
import androidx.compose.p005ui.node.NodeMeasuringIntrinsics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J#\u0010\u001c\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J#\u0010\u001d\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0019ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, m150671d2 = {"Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/unit/IntSize;", "lookaheadSize", "", "j1", "(J)Z", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "lookaheadCoordinates", "N1", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;Landroidx/compose/ui/layout/LayoutCoordinates;)Z", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "g0", "(Landroidx/compose/ui/layout/ApproachMeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/ApproachIntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "height", "e1", "(Landroidx/compose/ui/layout/ApproachIntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "width", "y0", "p0", "q0", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface ApproachLayoutModifierNode extends LayoutModifierNode {

    /* JADX INFO: renamed from: androidx.compose.ui.layout.ApproachLayoutModifierNode$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    public abstract /* synthetic */ class CC {
        /* JADX INFO: renamed from: a */
        public static boolean m19579a(ApproachLayoutModifierNode approachLayoutModifierNode, Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates) {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public static int m19580b(final ApproachLayoutModifierNode approachLayoutModifierNode, ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
            return NodeMeasuringIntrinsics.f28616a.m20647a(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode$maxApproachIntrinsicHeight$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo19585a(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j3) {
                    return approachLayoutModifierNode.mo3007g0(approachMeasureScope, measurable, j3);
                }
            }, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
        }

        /* JADX INFO: renamed from: c */
        public static int m19581c(final ApproachLayoutModifierNode approachLayoutModifierNode, ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
            return NodeMeasuringIntrinsics.f28616a.m20649c(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode$maxApproachIntrinsicWidth$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo19585a(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j3) {
                    return approachLayoutModifierNode.mo3007g0(approachMeasureScope, measurable, j3);
                }
            }, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
        }

        /* JADX INFO: renamed from: d */
        public static MeasureResult m19582d(ApproachLayoutModifierNode approachLayoutModifierNode, MeasureScope measureScope, Measurable measurable, long j3) {
            final Placeable placeableMo19637f0 = measurable.mo19637f0(j3);
            return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode$measure$1$1
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m19586b(Placeable.PlacementScope placementScope) {
                    Placeable.PlacementScope.m19798i(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m19586b((Placeable.PlacementScope) obj);
                    return Unit.f175455a;
                }
            }, 4, null);
        }

        /* JADX INFO: renamed from: e */
        public static int m19583e(final ApproachLayoutModifierNode approachLayoutModifierNode, ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
            return NodeMeasuringIntrinsics.f28616a.m20651e(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode$minApproachIntrinsicHeight$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo19585a(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j3) {
                    return approachLayoutModifierNode.mo3007g0(approachMeasureScope, measurable, j3);
                }
            }, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
        }

        /* JADX INFO: renamed from: f */
        public static int m19584f(final ApproachLayoutModifierNode approachLayoutModifierNode, ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3) {
            return NodeMeasuringIntrinsics.f28616a.m20653g(new NodeMeasuringIntrinsics.ApproachMeasureBlock() { // from class: androidx.compose.ui.layout.ApproachLayoutModifierNode$minApproachIntrinsicWidth$1
                @Override // androidx.compose.ui.node.NodeMeasuringIntrinsics.ApproachMeasureBlock
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo19585a(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j3) {
                    return approachLayoutModifierNode.mo3007g0(approachMeasureScope, measurable, j3);
                }
            }, approachIntrinsicMeasureScope, intrinsicMeasurable, i3);
        }
    }

    /* JADX INFO: renamed from: N1 */
    boolean mo3004N1(Placeable.PlacementScope placementScope, LayoutCoordinates layoutCoordinates);

    /* JADX INFO: renamed from: e1 */
    int mo3006e1(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3);

    /* JADX INFO: renamed from: g0 */
    MeasureResult mo3007g0(ApproachMeasureScope approachMeasureScope, Measurable measurable, long j3);

    /* JADX INFO: renamed from: j1 */
    boolean mo3008j1(long lookaheadSize);

    /* JADX INFO: renamed from: p0 */
    int mo3009p0(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3);

    /* JADX INFO: renamed from: q0 */
    int mo3010q0(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3);

    /* JADX INFO: renamed from: y0 */
    int mo3011y0(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i3);
}
