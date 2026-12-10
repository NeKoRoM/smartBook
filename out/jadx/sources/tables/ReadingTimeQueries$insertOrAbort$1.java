package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeQueries", m151441f = "ReadingTimeQueries.kt", m151442l = {294}, m151443m = "insertOrAbort")
final class ReadingTimeQueries$insertOrAbort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194965l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194966m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeQueries f194967n;

    /* JADX INFO: renamed from: o */
    int f194968o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeQueries$insertOrAbort$1(ReadingTimeQueries readingTimeQueries, Continuation continuation) {
        super(continuation);
        this.f194967n = readingTimeQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194966m = obj;
        this.f194968o |= Integer.MIN_VALUE;
        return this.f194967n.m167806M(null, null, 0L, 0L, null, 0L, this);
    }
}
