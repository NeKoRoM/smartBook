package androidx.content.core;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.core.SingleProcessDataStore", m151441f = "SingleProcessDataStore.kt", m151442l = {426}, m151443m = "writeData$datastore_core")
final class SingleProcessDataStore$writeData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f36494l;

    /* JADX INFO: renamed from: m */
    Object f36495m;

    /* JADX INFO: renamed from: n */
    Object f36496n;

    /* JADX INFO: renamed from: o */
    Object f36497o;

    /* JADX INFO: renamed from: p */
    Object f36498p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f36499q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ SingleProcessDataStore f36500r;

    /* JADX INFO: renamed from: s */
    int f36501s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$writeData$1(SingleProcessDataStore singleProcessDataStore, Continuation continuation) {
        super(continuation);
        this.f36500r = singleProcessDataStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f36499q = obj;
        this.f36501s |= Integer.MIN_VALUE;
        return this.f36500r.m28998z(null, this);
    }
}
