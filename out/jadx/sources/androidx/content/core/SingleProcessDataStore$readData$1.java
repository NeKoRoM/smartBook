package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {381}, m151443m = "readData")
final class SingleProcessDataStore$readData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36474l;

    /* JADX INFO: renamed from: m */
    Object f36475m;

    /* JADX INFO: renamed from: n */
    Object f36476n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f36477o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SingleProcessDataStore f36478p;

    /* JADX INFO: renamed from: q */
    int f36479q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readData$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36478p = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36477o = obj;
        this.f36479q |= Integer.MIN_VALUE;
        return this.f36478p.m28995w(this);
    }
}
