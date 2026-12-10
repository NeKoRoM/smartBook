package androidx.compose.foundation.layout;

import androidx.compose.p005ui.input.nestedscroll.AbstractC1604a;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Landroidx/compose/foundation/layout/DoNothingNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "()V", "foundation-layout_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DoNothingNestedScrollConnection implements NestedScrollConnection {

    /* JADX INFO: renamed from: b */
    public static final DoNothingNestedScrollConnection f7414b = new DoNothingNestedScrollConnection();

    private DoNothingNestedScrollConnection() {
    }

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
}
