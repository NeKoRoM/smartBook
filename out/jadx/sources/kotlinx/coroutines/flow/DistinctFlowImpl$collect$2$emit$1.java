package kotlinx.coroutines.flow;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", m151441f = "Distinct.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY}, m151443m = "emit")
final class DistinctFlowImpl$collect$2$emit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f181287l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DistinctFlowImpl.C251452 f181288m;

    /* JADX INFO: renamed from: n */
    int f181289n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DistinctFlowImpl$collect$2$emit$1(DistinctFlowImpl.C251452 c251452, Continuation continuation) {
        super(continuation);
        this.f181288m = c251452;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f181287l = obj;
        this.f181289n |= Integer.MIN_VALUE;
        return this.f181288m.emit(null, this);
    }
}
