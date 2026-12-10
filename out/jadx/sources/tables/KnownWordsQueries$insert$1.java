package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.KnownWordsQueries", m151441f = "KnownWordsQueries.kt", m151442l = {75}, m151443m = "insert")
final class KnownWordsQueries$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194855l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194856m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KnownWordsQueries f194857n;

    /* JADX INFO: renamed from: o */
    int f194858o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsQueries$insert$1(KnownWordsQueries knownWordsQueries, Continuation continuation) {
        super(continuation);
        this.f194857n = knownWordsQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194856m = obj;
        this.f194858o |= Integer.MIN_VALUE;
        return this.f194857n.m167671P(null, null, this);
    }
}
