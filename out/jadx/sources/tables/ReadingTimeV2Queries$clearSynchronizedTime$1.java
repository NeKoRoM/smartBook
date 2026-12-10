package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeV2Queries", m151441f = "ReadingTimeV2Queries.kt", m151442l = {271}, m151443m = "clearSynchronizedTime")
final class ReadingTimeV2Queries$clearSynchronizedTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194992l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194993m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeV2Queries f194994n;

    /* JADX INFO: renamed from: o */
    int f194995o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeV2Queries$clearSynchronizedTime$1(ReadingTimeV2Queries readingTimeV2Queries, Continuation continuation) {
        super(continuation);
        this.f194994n = readingTimeV2Queries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194993m = obj;
        this.f194995o |= Integer.MIN_VALUE;
        return this.f194994n.m167893a0(this);
    }
}
