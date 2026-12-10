package androidx.compose.p005ui.platform;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.NestedScrollingChildHelper;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ*\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/platform/NestedScrollInteropConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "a", "()V", "Landroidx/compose/ui/geometry/Offset;", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Q", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/core/view/NestedScrollingChildHelper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/core/view/NestedScrollingChildHelper;", "nestedScrollChildHelper", "", "c", "[I", "consumedScrollCache", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NestedScrollInteropConnection implements NestedScrollConnection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final NestedScrollingChildHelper nestedScrollChildHelper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int[] consumedScrollCache;

    /* JADX INFO: renamed from: a */
    private final void m21327a() {
        if (this.nestedScrollChildHelper.m27817l(0)) {
            this.nestedScrollChildHelper.m27823s(0);
        }
        if (this.nestedScrollChildHelper.m27817l(1)) {
            this.nestedScrollChildHelper.m27823s(1);
        }
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        if (!this.nestedScrollChildHelper.m27821q(NestedScrollInteropConnectionKt.m21334g(available), NestedScrollInteropConnectionKt.m21337j(source))) {
            return Offset.INSTANCE.m17474c();
        }
        ArraysKt.m150846A(this.consumedScrollCache, 0, 0, 0, 6, null);
        this.nestedScrollChildHelper.m27812d(NestedScrollInteropConnectionKt.m21333f(Offset.m17462m(available)), NestedScrollInteropConnectionKt.m21333f(Offset.m17463n(available)), this.consumedScrollCache, null, NestedScrollInteropConnectionKt.m21337j(source));
        return NestedScrollInteropConnectionKt.m21336i(this.consumedScrollCache, available);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        if (!this.nestedScrollChildHelper.m27810b(NestedScrollInteropConnectionKt.m21338k(Velocity.m23691h(j3)), NestedScrollInteropConnectionKt.m21338k(Velocity.m23692i(j3)))) {
            j3 = Velocity.INSTANCE.m23699a();
        }
        m21327a();
        return Velocity.m23685b(j3);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public Object mo4742Q(long j3, long j4, Continuation continuation) {
        if (!this.nestedScrollChildHelper.m27809a(NestedScrollInteropConnectionKt.m21338k(Velocity.m23691h(j4)), NestedScrollInteropConnectionKt.m21338k(Velocity.m23692i(j4)), true)) {
            j4 = Velocity.INSTANCE.m23699a();
        }
        m21327a();
        return Velocity.m23685b(j4);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        if (!this.nestedScrollChildHelper.m27821q(NestedScrollInteropConnectionKt.m21334g(available), NestedScrollInteropConnectionKt.m21337j(source))) {
            return Offset.INSTANCE.m17474c();
        }
        ArraysKt.m150846A(this.consumedScrollCache, 0, 0, 0, 6, null);
        this.nestedScrollChildHelper.m27813e(NestedScrollInteropConnectionKt.m21333f(Offset.m17462m(consumed)), NestedScrollInteropConnectionKt.m21333f(Offset.m17463n(consumed)), NestedScrollInteropConnectionKt.m21333f(Offset.m17462m(available)), NestedScrollInteropConnectionKt.m21333f(Offset.m17463n(available)), null, NestedScrollInteropConnectionKt.m21337j(source), this.consumedScrollCache);
        return NestedScrollInteropConnectionKt.m21336i(this.consumedScrollCache, available);
    }
}
