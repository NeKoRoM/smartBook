package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.nestedscroll.AbstractC1604a;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.unit.Velocity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\t*\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\r\u001a\u00020\f*\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J*\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m150671d2 = {"Landroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "<init>", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/Orientation;)V", "Landroidx/compose/ui/geometry/Offset;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)F", "Landroidx/compose/ui/unit/Velocity;", "a", "(JLandroidx/compose/foundation/gestures/Orientation;)J", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/pager/PagerState;", "getState", "()Landroidx/compose/foundation/pager/PagerState;", "c", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class DefaultPagerNestedScrollConnection implements NestedScrollConnection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PagerState state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Orientation orientation;

    public DefaultPagerNestedScrollConnection(PagerState pagerState, Orientation orientation) {
        this.state = pagerState;
        this.orientation = orientation;
    }

    /* JADX INFO: renamed from: b */
    private final float m6619b(long j3) {
        return this.orientation == Orientation.Horizontal ? Offset.m17462m(j3) : Offset.m17463n(j3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        if (!NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) || Math.abs(this.state.m6773v()) <= 1.0E-6d) {
            return Offset.INSTANCE.m17474c();
        }
        float fM6773v = this.state.m6773v() * this.state.m6750F();
        float pageSize = ((this.state.m6747B().getPageSize() + this.state.m6747B().getPageSpacing()) * (-Math.signum(this.state.m6773v()))) + fM6773v;
        if (this.state.m6773v() > 0.0f) {
            pageSize = fM6773v;
            fM6773v = pageSize;
        }
        Orientation orientation = this.orientation;
        Orientation orientation2 = Orientation.Horizontal;
        float fM17463n = -this.state.mo4231a(-RangesKt.m151911l(orientation == orientation2 ? Offset.m17462m(available) : Offset.m17463n(available), fM6773v, pageSize));
        float fM17462m = this.orientation == orientation2 ? fM17463n : Offset.m17462m(available);
        if (this.orientation != Orientation.Vertical) {
            fM17463n = Offset.m17463n(available);
        }
        return Offset.m17455f(available, fM17462m, fM17463n);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public /* synthetic */ Object mo4741D0(long j3, Continuation continuation) {
        return AbstractC1604a.m19257c(this, j3, continuation);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        return Velocity.m23685b(m6620a(j4, this.orientation));
    }

    /* JADX INFO: renamed from: a */
    public final long m6620a(long j3, Orientation orientation) {
        return orientation == Orientation.Vertical ? Velocity.m23688e(j3, 0.0f, 0.0f, 2, null) : Velocity.m23688e(j3, 0.0f, 0.0f, 1, null);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        if (!NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19253a()) || m6619b(available) == 0.0f) {
            return Offset.INSTANCE.m17474c();
        }
        throw new CancellationException("Scroll cancelled");
    }
}
