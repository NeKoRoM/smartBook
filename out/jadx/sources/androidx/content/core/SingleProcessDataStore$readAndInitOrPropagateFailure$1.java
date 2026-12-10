package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {311}, m151443m = "readAndInitOrPropagateFailure")
final class SingleProcessDataStore$readAndInitOrPropagateFailure$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36470l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f36471m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SingleProcessDataStore f36472n;

    /* JADX INFO: renamed from: o */
    int f36473o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readAndInitOrPropagateFailure$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36472n = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36471m = obj;
        this.f36473o |= Integer.MIN_VALUE;
        return this.f36472n.m28994v(this);
    }
}
