package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeV2Queries", m151441f = "ReadingTimeV2Queries.kt", m151442l = {243}, m151443m = "appendTime")
final class ReadingTimeV2Queries$appendTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194988l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194989m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeV2Queries f194990n;

    /* JADX INFO: renamed from: o */
    int f194991o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeV2Queries$appendTime$1(ReadingTimeV2Queries readingTimeV2Queries, Continuation continuation) {
        super(continuation);
        this.f194990n = readingTimeV2Queries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194989m = obj;
        this.f194991o |= Integer.MIN_VALUE;
        return this.f194990n.m167891V(0L, 0L, null, null, null, this);
    }
}
