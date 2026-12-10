package androidx.compose.material.pullrefresh;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.input.nestedscroll.AbstractC1604a;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.p005ui.unit.Velocity;
import androidx.compose.p005ui.unit.VelocityKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001J\"\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR/\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R?\u0010\u001c\u001a-\b\u0001\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006!"}, m150671d2 = {"Landroidx/compose/material/pullrefresh/PullRefreshNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroidx/compose/ui/geometry/Offset;", "available", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "source", "B1", "(JI)J", "consumed", "f0", "(JJI)J", "Landroidx/compose/ui/unit/Velocity;", "D0", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pullDelta", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "onPull", "Lkotlin/Function2;", "flingVelocity", "Lkotlin/coroutines/Continuation;", "", "c", "Lkotlin/jvm/functions/Function2;", "onRelease", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "enabled", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class PullRefreshNestedScrollConnection implements NestedScrollConnection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 onPull;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function2 onRelease;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean enabled;

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: B1 */
    public long mo4740B1(long available, int source) {
        if (this.enabled) {
            return (!NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) || Offset.m17463n(available) >= 0.0f) ? Offset.INSTANCE.m17474c() : OffsetKt.m17475a(0.0f, ((Number) this.onPull.invoke(Float.valueOf(Offset.m17463n(available)))).floatValue());
        }
        return Offset.INSTANCE.m17474c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: D0 */
    public Object mo4741D0(long j3, Continuation continuation) {
        PullRefreshNestedScrollConnection$onPreFling$1 pullRefreshNestedScrollConnection$onPreFling$1;
        float f3;
        if (continuation instanceof PullRefreshNestedScrollConnection$onPreFling$1) {
            pullRefreshNestedScrollConnection$onPreFling$1 = (PullRefreshNestedScrollConnection$onPreFling$1) continuation;
            int i3 = pullRefreshNestedScrollConnection$onPreFling$1.f15568o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pullRefreshNestedScrollConnection$onPreFling$1.f15568o = i3 - Integer.MIN_VALUE;
            } else {
                pullRefreshNestedScrollConnection$onPreFling$1 = new PullRefreshNestedScrollConnection$onPreFling$1(this, continuation);
            }
        } else {
            pullRefreshNestedScrollConnection$onPreFling$1 = new PullRefreshNestedScrollConnection$onPreFling$1(this, continuation);
        }
        Object objInvoke = pullRefreshNestedScrollConnection$onPreFling$1.f15566m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = pullRefreshNestedScrollConnection$onPreFling$1.f15568o;
        if (i4 == 0) {
            ResultKt.m150695b(objInvoke);
            Function2 function2 = this.onRelease;
            Float fM151436d = Boxing.m151436d(Velocity.m23692i(j3));
            pullRefreshNestedScrollConnection$onPreFling$1.f15565l = 0.0f;
            pullRefreshNestedScrollConnection$onPreFling$1.f15568o = 1;
            objInvoke = function2.invoke(fM151436d, pullRefreshNestedScrollConnection$onPreFling$1);
            if (objInvoke == objF) {
                return objF;
            }
            f3 = 0.0f;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f3 = pullRefreshNestedScrollConnection$onPreFling$1.f15565l;
            ResultKt.m150695b(objInvoke);
        }
        return Velocity.m23685b(VelocityKt.m23700a(f3, ((Number) objInvoke).floatValue()));
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object mo4742Q(long j3, long j4, Continuation continuation) {
        return AbstractC1604a.m19255a(this, j3, j4, continuation);
    }

    @Override // androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection
    /* JADX INFO: renamed from: f0 */
    public long mo4744f0(long consumed, long available, int source) {
        if (this.enabled) {
            return (!NestedScrollSource.m19249e(source, NestedScrollSource.INSTANCE.m19254b()) || Offset.m17463n(available) <= 0.0f) ? Offset.INSTANCE.m17474c() : OffsetKt.m17475a(0.0f, ((Number) this.onPull.invoke(Float.valueOf(Offset.m17463n(available)))).floatValue());
        }
        return Offset.INSTANCE.m17474c();
    }
}
