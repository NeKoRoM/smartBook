package androidx.p504lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.lifecycle.CoroutineLiveData", m151441f = "CoroutineLiveData.kt", m151442l = {228, 229}, m151443m = "emitSource$lifecycle_livedata_release")
final class CoroutineLiveData$emitSource$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f38125l;

    /* JADX INFO: renamed from: m */
    Object f38126m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f38127n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ CoroutineLiveData f38128o;

    /* JADX INFO: renamed from: p */
    int f38129p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutineLiveData$emitSource$1(CoroutineLiveData coroutineLiveData, Continuation continuation) {
        super(continuation);
        this.f38128o = coroutineLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f38127n = obj;
        this.f38129p |= Integer.MIN_VALUE;
        return this.f38128o.m31304t(null, this);
    }
}
