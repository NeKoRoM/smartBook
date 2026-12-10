package androidx.compose.material.pullrefresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.material.pullrefresh.PullRefreshNestedScrollConnection", m151441f = "PullRefresh.kt", m151442l = {107}, m151443m = "onPreFling-QWom1Mo")
final class PullRefreshNestedScrollConnection$onPreFling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    float f15565l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f15566m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PullRefreshNestedScrollConnection f15567n;

    /* JADX INFO: renamed from: o */
    int f15568o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PullRefreshNestedScrollConnection$onPreFling$1(PullRefreshNestedScrollConnection pullRefreshNestedScrollConnection, Continuation continuation) {
        super(continuation);
        this.f15567n = pullRefreshNestedScrollConnection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f15566m = obj;
        this.f15568o |= Integer.MIN_VALUE;
        return this.f15567n.mo4741D0(0L, this);
    }
}
