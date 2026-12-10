package kotlinx.coroutines.sync;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
@DebugMetadata(m151440c = "kotlinx.coroutines.sync.MutexKt", m151441f = "Mutex.kt", m151442l = {121}, m151443m = "withLock")
final class MutexKt$withLock$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f182450l;

    /* JADX INFO: renamed from: m */
    Object f182451m;

    /* JADX INFO: renamed from: n */
    Object f182452n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f182453o;

    /* JADX INFO: renamed from: p */
    int f182454p;

    MutexKt$withLock$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f182453o = obj;
        this.f182454p |= Integer.MIN_VALUE;
        return MutexKt.m159737e(null, null, null, this);
    }
}
