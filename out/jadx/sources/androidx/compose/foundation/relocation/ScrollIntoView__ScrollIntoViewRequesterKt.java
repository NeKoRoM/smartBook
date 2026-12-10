package androidx.compose.foundation.relocation;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.node.DelegatableNode;
import androidx.compose.p005ui.node.DelegatableNodeKt;
import androidx.compose.p005ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a \u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/ui/node/DelegatableNode;", "Landroidx/compose/ui/geometry/Rect;", "rect", "", "a", "(Landroidx/compose/ui/node/DelegatableNode;Landroidx/compose/ui/geometry/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, m150672k = 5, m150673mv = {1, 8, 0}, m150675xi = 48, m150676xs = "androidx/compose/foundation/relocation/ScrollIntoView")
public final /* synthetic */ class ScrollIntoView__ScrollIntoViewRequesterKt {
    /* JADX INFO: renamed from: a */
    public static final Object m6828a(DelegatableNode delegatableNode, final Rect rect, Continuation continuation) {
        Object objMo6800U0;
        if (!delegatableNode.getNode().getIsAttached()) {
            return Unit.f175455a;
        }
        final LayoutCoordinates layoutCoordinatesM19994k = DelegatableNodeKt.m19994k(delegatableNode);
        BringIntoViewParent bringIntoViewParentM6807c = BringIntoViewRequesterKt.m6807c(delegatableNode);
        return (bringIntoViewParentM6807c != null && (objMo6800U0 = bringIntoViewParentM6807c.mo6800U0(layoutCoordinatesM19994k, new Function0<Rect>() { // from class: androidx.compose.foundation.relocation.ScrollIntoView__ScrollIntoViewRequesterKt$scrollIntoView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Rect invoke() {
                Rect rect2 = rect;
                if (rect2 != null) {
                    return rect2;
                }
                LayoutCoordinates layoutCoordinates = layoutCoordinatesM19994k;
                if (!layoutCoordinates.mo19647P()) {
                    layoutCoordinates = null;
                }
                if (layoutCoordinates != null) {
                    return SizeKt.m17546c(IntSizeKt.m23646e(layoutCoordinates.mo19651a()));
                }
                return null;
            }
        }, continuation)) == IntrinsicsKt.m151432f()) ? objMo6800U0 : Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m6829b(DelegatableNode delegatableNode, Rect rect, Continuation continuation, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            rect = null;
        }
        return ScrollIntoView.m6826a(delegatableNode, rect, continuation);
    }
}
