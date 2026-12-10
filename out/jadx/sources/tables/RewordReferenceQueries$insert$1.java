package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.RewordReferenceQueries", m151441f = "RewordReferenceQueries.kt", m151442l = {23}, m151443m = "insert")
final class RewordReferenceQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195062l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195063m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RewordReferenceQueries f195064n;

    /* JADX INFO: renamed from: o */
    int f195065o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RewordReferenceQueries$insert$1(RewordReferenceQueries rewordReferenceQueries, Continuation continuation) {
        super(continuation);
        this.f195064n = rewordReferenceQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195063m = obj;
        this.f195065o |= Integer.MIN_VALUE;
        return this.f195064n.m167993t(null, 0L, this);
    }
}
