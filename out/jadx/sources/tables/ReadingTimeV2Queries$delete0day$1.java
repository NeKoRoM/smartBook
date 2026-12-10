package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeV2Queries", m151441f = "ReadingTimeV2Queries.kt", m151442l = {213}, m151443m = "delete0day")
final class ReadingTimeV2Queries$delete0day$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194996l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194997m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeV2Queries f194998n;

    /* JADX INFO: renamed from: o */
    int f194999o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeV2Queries$delete0day$1(ReadingTimeV2Queries readingTimeV2Queries, Continuation continuation) {
        super(continuation);
        this.f194998n = readingTimeV2Queries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194997m = obj;
        this.f194999o |= Integer.MIN_VALUE;
        return this.f194998n.m167896g0(this);
    }
}
