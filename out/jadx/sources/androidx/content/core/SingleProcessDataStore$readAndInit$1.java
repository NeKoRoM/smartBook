package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {322, 348, 505}, m151443m = "readAndInit")
final class SingleProcessDataStore$readAndInit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36445l;

    /* JADX INFO: renamed from: m */
    Object f36446m;

    /* JADX INFO: renamed from: n */
    Object f36447n;

    /* JADX INFO: renamed from: o */
    Object f36448o;

    /* JADX INFO: renamed from: p */
    Object f36449p;

    /* JADX INFO: renamed from: q */
    Object f36450q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f36451r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ SingleProcessDataStore f36452s;

    /* JADX INFO: renamed from: t */
    int f36453t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$readAndInit$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36452s = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36451r = obj;
        this.f36453t |= Integer.MIN_VALUE;
        return this.f36452s.m28992t(this);
    }
}
