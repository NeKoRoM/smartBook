package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {276, 281, 284}, m151443m = "handleUpdate")
final class SingleProcessDataStore$handleUpdate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36439l;

    /* JADX INFO: renamed from: m */
    Object f36440m;

    /* JADX INFO: renamed from: n */
    Object f36441n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f36442o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SingleProcessDataStore f36443p;

    /* JADX INFO: renamed from: q */
    int f36444q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$handleUpdate$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36443p = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36442o = obj;
        this.f36444q |= Integer.MIN_VALUE;
        return this.f36443p.m28991s(null, this);
    }
}
