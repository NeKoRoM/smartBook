package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.node.DelegatableNode_androidKt;
import androidx.compose.p005ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14207w8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u0016H&¢\u0006\u0004\b\u001a\u0010\u001bR0\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\bR\u0018\u0010#\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Landroidx/compose/foundation/RectListNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Rect;", "rect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Rect;", "newRect", "", "v2", "(Landroid/graphics/Rect;)V", "layoutCoordinates", "r2", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/geometry/Rect;)Landroid/graphics/Rect;", C14207w8.COORDINATES, "K", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "c2", "()V", "Landroidx/compose/runtime/collection/MutableVector;", "s2", "()Landroidx/compose/runtime/collection/MutableVector;", "rects", "x2", "(Landroidx/compose/runtime/collection/MutableVector;)V", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function1;", "t2", "()Lkotlin/jvm/functions/Function1;", "w2", CampaignEx.JSON_KEY_AD_Q, "Landroid/graphics/Rect;", "androidRect", "Landroid/view/View;", "u2", "()Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class RectListNode extends Modifier.Node implements GlobalPositionAwareModifierNode {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private Function1 rect;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private Rect androidRect;

    public RectListNode(Function1 function1) {
        this.rect = function1;
    }

    /* JADX INFO: renamed from: r2 */
    private final Rect m4202r2(LayoutCoordinates layoutCoordinates, androidx.compose.p005ui.geometry.Rect rect) {
        LayoutCoordinates layoutCoordinatesM19659d = LayoutCoordinatesKt.m19659d(layoutCoordinates);
        long jMo19645K = layoutCoordinatesM19659d.mo19645K(layoutCoordinates, rect.m17501t());
        long jMo19645K2 = layoutCoordinatesM19659d.mo19645K(layoutCoordinates, rect.m17502u());
        long jMo19645K3 = layoutCoordinatesM19659d.mo19645K(layoutCoordinates, rect.m17492k());
        long jMo19645K4 = layoutCoordinatesM19659d.mo19645K(layoutCoordinates, rect.m17493l());
        return new Rect(MathKt.m151831d(ComparisonsKt.m151401k(Offset.m17462m(jMo19645K), Offset.m17462m(jMo19645K2), Offset.m17462m(jMo19645K3), Offset.m17462m(jMo19645K4))), MathKt.m151831d(ComparisonsKt.m151401k(Offset.m17463n(jMo19645K), Offset.m17463n(jMo19645K2), Offset.m17463n(jMo19645K3), Offset.m17463n(jMo19645K4))), MathKt.m151831d(ComparisonsKt.m151398h(Offset.m17462m(jMo19645K), Offset.m17462m(jMo19645K2), Offset.m17462m(jMo19645K3), Offset.m17462m(jMo19645K4))), MathKt.m151831d(ComparisonsKt.m151398h(Offset.m17463n(jMo19645K), Offset.m17463n(jMo19645K2), Offset.m17463n(jMo19645K3), Offset.m17463n(jMo19645K4))));
    }

    /* JADX INFO: renamed from: v2 */
    private final void m4203v2(Rect newRect) {
        MutableVector mutableVectorMo4051s2 = mo4051s2();
        Rect rect = this.androidRect;
        if (rect != null) {
            mutableVectorMo4051s2.m16077t(rect);
        }
        if (newRect != null && !newRect.isEmpty()) {
            mutableVectorMo4051s2.m16059b(newRect);
        }
        mo4052x2(mutableVectorMo4051s2);
        this.androidRect = newRect;
    }

    @Override // androidx.compose.p005ui.node.GlobalPositionAwareModifierNode
    /* JADX INFO: renamed from: K */
    public void mo4068K(LayoutCoordinates coordinates) {
        Rect rectM4202r2;
        if (getRect() == null) {
            androidx.compose.p005ui.geometry.Rect rectM19657b = LayoutCoordinatesKt.m19657b(coordinates);
            rectM4202r2 = new Rect(MathKt.m151831d(rectM19657b.m17496o()), MathKt.m151831d(rectM19657b.m17499r()), MathKt.m151831d(rectM19657b.m17497p()), MathKt.m151831d(rectM19657b.m17490i()));
        } else {
            Function1 rect = getRect();
            Intrinsics.m151741g(rect);
            rectM4202r2 = m4202r2(coordinates, (androidx.compose.p005ui.geometry.Rect) rect.invoke(coordinates));
        }
        m4203v2(rectM4202r2);
    }

    @Override // androidx.compose.ui.Modifier.Node
    /* JADX INFO: renamed from: c2 */
    public void mo2965c2() {
        super.mo2965c2();
        m4203v2(null);
    }

    /* JADX INFO: renamed from: s2 */
    public abstract MutableVector mo4051s2();

    /* JADX INFO: renamed from: t2, reason: from getter */
    public Function1 getRect() {
        return this.rect;
    }

    /* JADX INFO: renamed from: u2 */
    protected final View m4205u2() {
        return DelegatableNode_androidKt.m19998a(this);
    }

    /* JADX INFO: renamed from: w2 */
    public void m4206w2(Function1 function1) {
        this.rect = function1;
    }

    /* JADX INFO: renamed from: x2 */
    public abstract void mo4052x2(MutableVector rects);
}
