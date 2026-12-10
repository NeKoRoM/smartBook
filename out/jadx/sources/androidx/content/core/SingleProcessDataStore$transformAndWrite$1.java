package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {402, 410}, m151443m = "transformAndWrite")
final class SingleProcessDataStore$transformAndWrite$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36485l;

    /* JADX INFO: renamed from: m */
    Object f36486m;

    /* JADX INFO: renamed from: n */
    Object f36487n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f36488o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SingleProcessDataStore f36489p;

    /* JADX INFO: renamed from: q */
    int f36490q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$transformAndWrite$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36489p = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36488o = obj;
        this.f36490q |= Integer.MIN_VALUE;
        return this.f36489p.m28997y(null, null, this);
    }
}
