package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeV2Queries", m151441f = "ReadingTimeV2Queries.kt", m151442l = {264}, m151443m = "updateTime")
final class ReadingTimeV2Queries$updateTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f195008l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f195009m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeV2Queries f195010n;

    /* JADX INFO: renamed from: o */
    int f195011o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeV2Queries$updateTime$1(ReadingTimeV2Queries readingTimeV2Queries, Continuation continuation) {
        super(continuation);
        this.f195010n = readingTimeV2Queries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f195009m = obj;
        this.f195011o |= Integer.MIN_VALUE;
        return this.f195010n.m167888Q0(0L, 0L, null, null, null, this);
    }
}
