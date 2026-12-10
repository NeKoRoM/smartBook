package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.KnownWordsQueries", m151441f = "KnownWordsQueries.kt", m151442l = {64}, m151443m = "deleteAll")
final class KnownWordsQueries$deleteAll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194851l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194852m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KnownWordsQueries f194853n;

    /* JADX INFO: renamed from: o */
    int f194854o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsQueries$deleteAll$1(KnownWordsQueries knownWordsQueries, Continuation continuation) {
        super(continuation);
        this.f194853n = knownWordsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194852m = obj;
        this.f194854o |= Integer.MIN_VALUE;
        return this.f194853n.m167670M(null, this);
    }
}
