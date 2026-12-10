package tables;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.NotTranslatableQueries", m151441f = "NotTranslatableQueries.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "delete")
final class NotTranslatableQueries$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194878l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194879m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NotTranslatableQueries f194880n;

    /* JADX INFO: renamed from: o */
    int f194881o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NotTranslatableQueries$delete$1(NotTranslatableQueries notTranslatableQueries, Continuation continuation) {
        super(continuation);
        this.f194880n = notTranslatableQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194879m = obj;
        this.f194881o |= Integer.MIN_VALUE;
        return this.f194880n.m167700E(null, null, this);
    }
}
