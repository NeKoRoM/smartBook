package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.ReadingTimeQueries", m151441f = "ReadingTimeQueries.kt", m151442l = {264}, m151443m = "updateTime")
final class ReadingTimeQueries$updateTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194969l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194970m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeQueries f194971n;

    /* JADX INFO: renamed from: o */
    int f194972o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeQueries$updateTime$1(ReadingTimeQueries readingTimeQueries, Continuation continuation) {
        super(continuation);
        this.f194971n = readingTimeQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194970m = obj;
        this.f194972o |= Integer.MIN_VALUE;
        return this.f194971n.m167807P(0L, 0L, null, null, null, this);
    }
}
