package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "kotlinx.coroutines.AwaitKt", m151441f = "Await.kt", m151442l = {58}, m151443m = "joinAll")
final class AwaitKt$joinAll$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f180680l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f180681m;

    /* JADX INFO: renamed from: n */
    int f180682n;

    AwaitKt$joinAll$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f180681m = obj;
        this.f180682n |= Integer.MIN_VALUE;
        return AwaitKt.m158276c(null, this);
    }
}
