package androidx.compose.p005ui.viewinterop;

import android.view.View;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.nestedscroll.AbstractC1604a;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.layout.LayoutCoordinatesKt;
import androidx.compose.p005ui.node.LayoutNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u0010\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroid/view/View;", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "", "f", "(Landroid/view/View;Landroidx/compose/ui/node/LayoutNode;)V", "", "", "g", "(I)F", "h", "(F)F", "type", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "i", "(I)I", "androidx/compose/ui/viewinterop/AndroidViewHolder_androidKt$NoOpScrollConnection$1", "a", "Landroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt$NoOpScrollConnection$1;", "NoOpScrollConnection", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidViewHolder_androidKt {

    /* JADX INFO: renamed from: a */
    private static final AndroidViewHolder_androidKt$NoOpScrollConnection$1 f30741a = new NestedScrollConnection() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1
        @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
        /* JADX INFO: renamed from: B1 */
        public /* synthetic */ long mo4740B1(long j3, int i3) {
            return AbstractC1604a.m19258d(this, j3, i3);
        }

        @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
        /* JADX INFO: renamed from: D0 */
        public /* synthetic */ Object mo4741D0(long j3, Continuation continuation) {
            return AbstractC1604a.m19257c(this, j3, continuation);
        }

        @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
        /* JADX INFO: renamed from: Q */
        public /* synthetic */ Object mo4742Q(long j3, long j4, Continuation continuation) {
            return AbstractC1604a.m19255a(this, j3, j4, continuation);
        }

        @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
        /* JADX INFO: renamed from: f0 */
        public /* synthetic */ long mo4744f0(long j3, long j4, int i3) {
            return AbstractC1604a.m19256b(this, j3, j4, i3);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m23765f(View view, LayoutNode layoutNode) {
        long jM19660e = LayoutCoordinatesKt.m19660e(layoutNode.mo19671q());
        int iRound = Math.round(Offset.m17462m(jM19660e));
        int iRound2 = Math.round(Offset.m17463n(jM19660e));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m23766g(int i3) {
        return i3 * (-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final float m23767h(float f3) {
        return f3 * (-1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final int m23768i(int i3) {
        return i3 == 0 ? NestedScrollSource.INSTANCE.m19254b() : NestedScrollSource.INSTANCE.m19253a();
    }
}
