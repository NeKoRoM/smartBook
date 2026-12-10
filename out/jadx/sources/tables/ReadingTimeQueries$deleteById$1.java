package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeQueries", m151441f = "ReadingTimeQueries.kt", m151442l = {222}, m151443m = "deleteById")
final class ReadingTimeQueries$deleteById$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194961l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194962m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeQueries f194963n;

    /* JADX INFO: renamed from: o */
    int f194964o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeQueries$deleteById$1(ReadingTimeQueries readingTimeQueries, Continuation continuation) {
        super(continuation);
        this.f194963n = readingTimeQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194962m = obj;
        this.f194964o |= Integer.MIN_VALUE;
        return this.f194963n.m167805J(0L, this);
    }
}
