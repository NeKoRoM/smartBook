package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeQueries", m151441f = "ReadingTimeQueries.kt", m151442l = {213}, m151443m = "delete0date")
final class ReadingTimeQueries$delete0date$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194957l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194958m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeQueries f194959n;

    /* JADX INFO: renamed from: o */
    int f194960o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeQueries$delete0date$1(ReadingTimeQueries readingTimeQueries, Continuation continuation) {
        super(continuation);
        this.f194959n = readingTimeQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194958m = obj;
        this.f194960o |= Integer.MIN_VALUE;
        return this.f194959n.m167804H(this);
    }
}
