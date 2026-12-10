package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {359, 362, 365}, m151443m = "readDataOrHandleCorruption")
final class SingleProcessDataStore$readDataOrHandleCorruption$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36480l;

    /* JADX INFO: renamed from: m */
    Object f36481m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f36482n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SingleProcessDataStore f36483o;

    /* JADX INFO: renamed from: p */
    int f36484p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readDataOrHandleCorruption$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36483o = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36482n = obj;
        this.f36484p |= Integer.MIN_VALUE;
        return this.f36483o.m28996x(this);
    }
}
