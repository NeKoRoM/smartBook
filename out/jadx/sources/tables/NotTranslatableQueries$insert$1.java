package tables;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.NotTranslatableQueries", m151441f = "NotTranslatableQueries.kt", m151442l = {IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "insert")
final class NotTranslatableQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194882l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194883m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NotTranslatableQueries f194884n;

    /* JADX INFO: renamed from: o */
    int f194885o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotTranslatableQueries$insert$1(NotTranslatableQueries notTranslatableQueries, Continuation continuation) {
        super(continuation);
        this.f194884n = notTranslatableQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194883m = obj;
        this.f194885o |= Integer.MIN_VALUE;
        return this.f194884n.m167702J(null, null, null, this);
    }
}
