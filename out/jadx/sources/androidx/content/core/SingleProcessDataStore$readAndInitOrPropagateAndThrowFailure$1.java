package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {302}, m151443m = "readAndInitOrPropagateAndThrowFailure")
final class SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36466l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f36467m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SingleProcessDataStore f36468n;

    /* JADX INFO: renamed from: o */
    int f36469o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36468n = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36467m = obj;
        this.f36469o |= Integer.MIN_VALUE;
        return this.f36468n.m28993u(this);
    }
}
