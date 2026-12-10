package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeV2Queries", m151441f = "ReadingTimeV2Queries.kt", m151442l = {294}, m151443m = "insertOrAbort")
final class ReadingTimeV2Queries$insertOrAbort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195004l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195005m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeV2Queries f195006n;

    /* JADX INFO: renamed from: o */
    int f195007o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeV2Queries$insertOrAbort$1(ReadingTimeV2Queries readingTimeV2Queries, Continuation continuation) {
        super(continuation);
        this.f195006n = readingTimeV2Queries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195005m = obj;
        this.f195007o |= Integer.MIN_VALUE;
        return this.f195006n.m167887N0(null, null, 0L, 0L, null, 0L, this);
    }
}
