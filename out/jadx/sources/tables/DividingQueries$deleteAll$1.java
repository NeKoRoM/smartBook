package tables;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "tables.DividingQueries", m151441f = "DividingQueries.kt", m151442l = {95}, m151443m = "deleteAll")
final class DividingQueries$deleteAll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194804l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f194805m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ DividingQueries f194806n;

    /* JADX INFO: renamed from: o */
    int f194807o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DividingQueries$deleteAll$1(DividingQueries dividingQueries, Continuation continuation) {
        super(continuation);
        this.f194806n = dividingQueries;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194805m = obj;
        this.f194807o |= Integer.MIN_VALUE;
        return this.f194806n.m167590F(this);
    }
}
